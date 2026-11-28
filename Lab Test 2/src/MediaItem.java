
import java.time.LocalDate;
import java.time.LocalDateTime;

public abstract class MediaItem implements Borrowable {

    private int id;
    private String title;

    private volatile ItemStatus status;

    private LocalDate borrowedDate;
    private LocalDate dueDate;
    private LocalDateTime borrowedAt;

    // Constructor
    public MediaItem(int id, String title) {
        this.id = id;
        this.title = title;
        this.status = ItemStatus.AVAILABLE;
    }

    // Getters
    @Override
    public int getId() {
        return id;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public ItemStatus getStatus() {
        return status;
    }

    @Override
    public LocalDate getBorrowedDate() {
        return borrowedDate;
    }

    @Override
    public LocalDate getDueDate() {
        return dueDate;
    }

    @Override
    public LocalDateTime getBorrowedAt() {
        return borrowedAt;
    }

    // Borrow an item
    @Override
    public void borrow(int loanDays) {

        if (status == ItemStatus.ON_LOAN) {
            throw new IllegalStateException(
                    "This item is already borrowed."
            );
        }

        if (loanDays <= 0) {
            throw new IllegalArgumentException(
                    "Loan days must be greater than zero."
            );
        }

        borrowedDate = LocalDate.now();

        dueDate = borrowedDate.plusDays(loanDays);

        borrowedAt = LocalDateTime.now();

        status = ItemStatus.ON_LOAN;
    }

    // Return an item
    @Override
    public void returnItem() {

        if (status == ItemStatus.AVAILABLE) {
            throw new IllegalStateException(
                    "This item is not currently borrowed."
            );
        }

        status = ItemStatus.AVAILABLE;

        borrowedDate = null;
        dueDate = null;
        borrowedAt = null;
    }
}
