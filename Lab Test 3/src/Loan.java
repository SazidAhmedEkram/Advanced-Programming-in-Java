
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public class Loan implements Serializable {

    private static final long serialVersionUID = 1L;

    private int loanId;
    private String borrowerName;
    private MediaItem item;

    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    public Loan(
            int loanId,
            String borrowerName,
            MediaItem item,
            LocalDate borrowDate,
            LocalDate dueDate) {

        if (loanId <= 0) {
            throw new IllegalArgumentException("Loan ID must be positive.");
        }
        if (borrowerName == null || borrowerName.isBlank()) {
            throw new IllegalArgumentException("Borrower name cannot be empty.");
        }
        if (item == null) {
            throw new IllegalArgumentException("Loan item cannot be null.");
        }
        if (borrowDate == null || dueDate == null || dueDate.isBefore(borrowDate)) {
            throw new IllegalArgumentException("Due date must be on or after the borrow date.");
        }

        this.loanId = loanId;
        this.borrowerName = borrowerName.trim();
        this.item = item;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returnDate = null;
    }

    // Getters

    public int getLoanId() {
        return loanId;
    }

    public String getBorrowerName() {
        return borrowerName;
    }

    public MediaItem getItem() {
        return item;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    // Return the borrowed item.
    public void returnLoan(LocalDate returnDate) {

        if (!isActive()) {
            throw new IllegalStateException(
                    "This loan has already been returned."
            );
        }

        if (returnDate == null || returnDate.isBefore(borrowDate)) {
            throw new IllegalArgumentException(
                    "Return date cannot be before borrowing date."
            );
        }

        this.returnDate = returnDate;
    }

    // Check whether the loan is currently active.
    public boolean isActive() {
        return returnDate == null;
    }

    // Check whether the loan is overdue.
    public boolean isOverdue() {

        return isActive()
                && dueDate.isBefore(LocalDate.now());
    }

    // Object equality based on loan ID.
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Loan)) {
            return false;
        }

        Loan other = (Loan) obj;

        return loanId == other.loanId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(loanId);
    }

    @Override
    public String toString() {

        return "Loan ID: " + loanId
                + " | Borrower: " + borrowerName
                + " | Item: " + item.getTitle()
                + " | Borrow Date: " + borrowDate
                + " | Due Date: " + dueDate
                + " | Return Date: " + returnDate;
    }
}
