
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class LibraryAnalytics {

    private LoanManager manager;

    public LibraryAnalytics(LoanManager manager) {
        this.manager = manager;
    }

    // 1. Total number of loans
    public int getTotalLoans() {

        return manager.getAllLoans().size();
    }

    // 2. Total active loans
    public long getActiveLoanCount() {

        return manager.getAllLoans()
                .stream()
                .filter(Loan::isActive)
                .count();
    }

    // 3. Total overdue loans
    public long getOverdueLoanCount() {

        return manager.getAllLoans()
                .stream()
                .filter(Loan::isOverdue)
                .count();
    }

    // 4. Count how many times each media item was borrowed
    public Map<MediaItem, Long> getBorrowingCountByMedia() {

        return manager.getAllLoans()
                .stream()
                .collect(
                        Collectors.groupingBy(
                                Loan::getItem,
                                Collectors.counting()
                        )
                );
    }

    // 5. Find the most frequently borrowed media
    public Optional<Map.Entry<MediaItem, Long>>
    getMostFrequentlyBorrowedMedia() {

        return getBorrowingCountByMedia()
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue());
    }

    public List<Map.Entry<MediaItem, Long>> getMediaSortedByBorrowingCount() {
        Map<MediaItem, Long> counts = getBorrowingCountByMedia();
        return counts.entrySet().stream()
                .sorted((left, right) ->
                        MediaItemComparator.byBorrowingCount(counts)
                                .compare(left.getKey(), right.getKey()))
                .toList();
    }

    // 6. Group loans by media type
    public Map<String, Long> getLoansByMediaType() {

        return manager.getAllLoans()
                .stream()
                .collect(
                        Collectors.groupingBy(
                                loan -> loan.getItem()
                                        .getClass()
                                        .getSimpleName(),
                                Collectors.counting()
                        )
                );
    }

    // 7. Print complete analytics report
    public void printReport() {

        System.out.println("\n===== LIBRARY ANALYTICS =====");

        System.out.println(
                "Total Loans: " + getTotalLoans()
        );

        System.out.println(
                "Active Loans: " + getActiveLoanCount()
        );

        System.out.println(
                "Overdue Loans: " + getOverdueLoanCount()
        );

        System.out.println("\nBorrowing Count by Media:");

        getMediaSortedByBorrowingCount()
                .forEach(entry ->
                        System.out.println(
                                entry.getKey().getTitle() + " : " + entry.getValue()
                        )
                );

        System.out.println("\nMost Frequently Borrowed Media:");

        getMostFrequentlyBorrowedMedia()
                .ifPresentOrElse(
                        entry -> System.out.println(
                                entry.getKey().getTitle()
                                        + " (" + entry.getValue()
                                        + " loans)"
                        ),
                        () -> System.out.println("No loan records.")
                );

        System.out.println("\nLoans by Media Type:");

        getLoansByMediaType()
                .forEach((type, count) ->
                        System.out.println(
                                type + " : " + count
                        )
                );
    }
}
