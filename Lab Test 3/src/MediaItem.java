
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

public abstract class MediaItem
        implements Borrowable, Comparable<MediaItem> {

    private int id;
    private String title;
    private volatile ItemStatus status;

    private LocalDate borrowedDate;
    private LocalDate dueDate;
    private LocalDateTime borrowedAt;

    public MediaItem(int id, String title) {
        this.id = id;
        this.title = title;
        this.status = ItemStatus.AVAILABLE;
    }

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

    @Override
    public void borrow(int loanDays) {

        if (status == ItemStatus.ON_LOAN) {
            throw new IllegalStateException(
                    "Item is already borrowed."
            );
        }

        if (loanDays <= 0) {
            throw new IllegalArgumentException(
                    "Loan days must be positive."
            );
        }

        borrowedDate = LocalDate.now();
        dueDate = borrowedDate.plusDays(loanDays);
        borrowedAt = LocalDateTime.now();

        status = ItemStatus.ON_LOAN;
    }

    @Override
    public void returnItem() {

        if (status == ItemStatus.AVAILABLE) {
            throw new IllegalStateException(
                    "Item is not borrowed."
            );
        }

        status = ItemStatus.AVAILABLE;

        borrowedDate = null;
        dueDate = null;
        borrowedAt = null;
    }

    // Natural ordering: sort by ID.
    @Override
    public int compareTo(MediaItem other) {
        return Integer.compare(this.id, other.id);
    }

    // Two media objects are equal if they have
    // the same ID and the same concrete media class.
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        MediaItem other = (MediaItem) obj;

        return id == other.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), id);
    }
}
