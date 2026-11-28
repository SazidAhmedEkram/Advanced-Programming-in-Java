
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

public interface Borrowable extends Serializable {

    int getId();

    String getTitle();

    ItemStatus getStatus();

    LocalDate getBorrowedDate();

    LocalDate getDueDate();

    LocalDateTime getBorrowedAt();

    void borrow(int loanDays);

    void returnItem();
}
