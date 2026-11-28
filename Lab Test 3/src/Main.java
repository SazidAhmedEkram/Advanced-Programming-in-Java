
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        try {

            // STEP 1: Create media items

            Book book1 = new Book(
                    1,
                    "Java Programming",
                    "James Gosling",
                    "ISBN-111"
            );

            Magazine magazine1 = new Magazine(
                    2,
                    "Technology Today",
                    "Tech Publisher",
                    10
            );

            DVD dvd1 = new DVD(
                    3,
                    "Java Tutorial",
                    "John Smith",
                    120
            );


            // STEP 2: Create Catalog

            Catalog<MediaItem> catalog =
                    new Catalog<>();

            catalog.addItem(book1);
            catalog.addItem(magazine1);
            catalog.addItem(dvd1);


            // Display catalog

            System.out.println("===== LIBRARY CATALOG =====");

            catalog.allItems()
                    .stream()
                    .sorted()
                    .forEach(System.out::println);

            System.out.println("\n===== CATALOG SORTED BY TITLE =====");
            catalog.allItems()
                    .stream()
                    .sorted(MediaItemComparator.byTitle())
                    .forEach(System.out::println);


            // STEP 3: Read loan records from file

            LoanFileReader reader =
                    new LoanFileReader();

            String loanFile = args.length > 0
                    ? args[0]
                    : findBorrowingsFile();

            List<Loan> loadedLoans =
                    reader.readLoans(
                            loanFile,
                            catalog
                    );


            // STEP 4: Add records to LoanManager

            LoanManager manager =
                    new LoanManager();

            loadedLoans.forEach(manager::addLoan);


            // Display all loans

            System.out.println("\n===== ALL LOAN RECORDS =====");

            manager.getAllLoans()
                    .forEach(System.out::println);


            // STEP 5: Generate analytics

            LibraryAnalytics analytics =
                    new LibraryAnalytics(manager);

            analytics.printReport();


        } catch (IOException e) {

            System.out.println(
                    "File Error: " + e.getMessage()
            );

        } catch (RuntimeException e) {

            System.out.println(
                    "Application Error: " + e.getMessage()
            );
        }
    }

    private static String findBorrowingsFile() throws IOException {
        Path rootFile = Path.of("borrowings.txt");
        Path sourceFile = Path.of("src", "borrowings.txt");
        Path projectFile = Path.of("Lab Test 3", "src", "borrowings.txt");

        if (Files.isRegularFile(rootFile)) {
            return rootFile.toString();
        }
        if (Files.isRegularFile(sourceFile)) {
            return sourceFile.toString();
        }
        if (Files.isRegularFile(projectFile)) {
            return projectFile.toString();
        }
        throw new IOException("Could not find borrowings.txt in the working directory or src/");
    }
}
