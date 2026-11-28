
import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;

import java.util.List;
import java.util.Set;
import java.util.Map;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import java.time.LocalDate;

public class LoanManager {

    // Stores all borrowing records.
    private ArrayList<Loan> loans = new ArrayList<>();

    // Prevents duplicate loan records.
    private HashSet<Loan> uniqueLoans = new HashSet<>();

    // Finds loans using loan ID.
    private HashMap<Integer, Loan> loanMap = new HashMap<>();

    // Add a new loan.
    public void addLoan(Loan loan) {

        if (loan == null) {
            throw new IllegalArgumentException(
                    "Loan cannot be null."
            );
        }

        if (loanMap.containsKey(loan.getLoanId())) {
            System.out.println("Duplicate loan ID!");
            return;
        }

        loans.add(loan);
        uniqueLoans.add(loan);

        // Autoboxing: int becomes Integer.
        loanMap.put(loan.getLoanId(), loan);

        System.out.println("Loan added successfully.");
    }

    // Find a loan using its ID.
    public Loan findLoan(int loanId) {
        return loanMap.get(loanId);
    }

    // Return all loans.
    public List<Loan> getAllLoans() {
        return new ArrayList<>(loans);
    }

    // Return the number of loans.
    public int getTotalLoans() {
        return loans.size();
    }

    // Find active loans.
    public List<Loan> getActiveLoans() {

        return loans.stream()
                .filter(Loan::isActive)
                .toList();
    }

    // Find overdue loans.
    public List<Loan> getOverdueLoans() {

        return loans.stream()
                .filter(Loan::isOverdue)
                .toList();
    }

    // Search loans by borrower name.
    public List<Loan> searchByBorrower(String name) {

        return loans.stream()
                .filter(loan ->
                        loan.getBorrowerName()
                                .equalsIgnoreCase(name))
                .toList();
    }

    // Search loans by media item ID.
    public List<Loan> searchByItemId(int itemId) {

        return loans.stream()
                .filter(loan ->
                        loan.getItem().getId() == itemId)
                .toList();
    }

    // Return the unique loan count.
    public int getUniqueLoanCount() {
        return uniqueLoans.size();
    }

    // 1. FILTER: Find loans by borrower.
    public List<Loan> filterByBorrower(String name) {

        return loans.stream()
                .filter(loan ->
                        loan.getBorrowerName()
                                .equalsIgnoreCase(name))
                .collect(Collectors.toList());
    }

    // 2. MAP: Extract borrower names.
    public List<String> getBorrowerNames() {

        return loans.stream()
                .map(Loan::getBorrowerName)
                .collect(Collectors.toList());
    }

    // MAP: Extract media titles.
    public List<String> getMediaTitles() {

        return loans.stream()
                .map(loan -> loan.getItem().getTitle())
                .collect(Collectors.toList());
    }

    // 3. SORTED: Sort loans by borrower name.
    public List<Loan> sortByBorrowerName() {

        return loans.stream()
                .sorted(
                        Comparator.comparing(
                                Loan::getBorrowerName
                        )
                )
                .collect(Collectors.toList());
    }

    // SORTED: Sort loans by due date.
    public List<Loan> sortByDueDate() {

        return loans.stream()
                .sorted(
                        Comparator.comparing(
                                Loan::getDueDate
                        )
                )
                .collect(Collectors.toList());
    }

    // 4. COLLECT: Collect unique borrower names.
    public Set<String> getUniqueBorrowers() {

        return loans.stream()
                .map(Loan::getBorrowerName)
                .collect(Collectors.toSet());
    }

    // COLLECT: Group loans by media title.
    public Map<String, List<Loan>> groupByMediaTitle() {

        return loans.stream()
                .collect(
                        Collectors.groupingBy(
                                loan -> loan.getItem().getTitle()
                        )
                );
    }

    // COLLECT: Group loans by borrower.
    public Map<String, List<Loan>> groupByBorrower() {

        return loans.stream()
                .collect(
                        Collectors.groupingBy(
                                Loan::getBorrowerName
                        )
                );
    }

}

