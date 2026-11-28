
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BatchLogger {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // Varargs method
    public void log(String category, String... messages) {

        System.out.println("\n===== " + category + " LOG =====");

        for (String message : messages) {

            String timestamp =
                    LocalDateTime.now().format(FORMATTER);

            System.out.println(
                    "[" + timestamp + "] " + message
            );
        }

        System.out.println("==========================");
    }

    // Convenience method
    public void notify(String message) {

        log("INFO", message);
    }
}
