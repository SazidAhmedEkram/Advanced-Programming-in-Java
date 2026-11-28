
import java.util.Comparator;

public class LoanComparator {

    // Sort loans by due date
    public static Comparator<Loan> byDueDate() {

        return Comparator.comparing(
                Loan::getDueDate
        );
    }

    // Sort loans by borrower name
    public static Comparator<Loan> byBorrowerName() {

        return Comparator.comparing(
                Loan::getBorrowerName
        );
    }

    // Sort loans by loan ID
    public static Comparator<Loan> byLoanId() {

        return Comparator.comparingInt(
                Loan::getLoanId
        );
    }
}
