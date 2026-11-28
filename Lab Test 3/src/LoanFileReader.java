
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import java.util.ArrayList;
import java.util.List;

public class LoanFileReader {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public List<Loan> readLoans(
            String filename,
            Catalog<MediaItem> catalog) throws IOException {

        List<Loan> loans = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader(filename))) {

            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {

                lineNumber++;

                // Ignore empty lines and comments.
                if (line.isBlank() || line.startsWith("#")) {
                    continue;
                }

                try {
                    String[] data = line.split("\\|", -1);

                    if (data.length != 6) {
                        throw new IllegalArgumentException(
                                "Invalid number of fields."
                        );
                    }

                    int loanId = Integer.parseInt(data[0].trim());
                    String borrowerName = data[1].trim();

                    int itemId = Integer.parseInt(data[2].trim());

                    LocalDate borrowDate =
                            LocalDate.parse(data[3].trim(), FORMATTER);

                    LocalDate dueDate =
                            LocalDate.parse(data[4].trim(), FORMATTER);

                    LocalDate returnDate = null;

                    if (!data[5].trim().equals("-")) {
                        returnDate =
                                LocalDate.parse(data[5].trim(), FORMATTER);
                    }

                    // Find the corresponding media item.
                    MediaItem item = catalog.findById(itemId);

                    if (item == null) {
                        throw new IllegalArgumentException(
                                "Media item ID not found: " + itemId
                        );
                    }

                    // Create a Loan object.
                    Loan loan = new Loan(
                            loanId,
                            borrowerName,
                            item,
                            borrowDate,
                            dueDate
                    );

                    if (returnDate != null) {
                        loan.returnLoan(returnDate);
                    }

                    loans.add(loan);

                } catch (RuntimeException e) {

                    throw new IOException(
                            "Error in line " + lineNumber
                                    + ": " + e.getMessage(),
                            e
                    );
                }
            }
        }

        return loans;
    }
}
