import java.time.LocalDate;
import java.util.List;

public class CatalogMonitor implements Runnable {

    private final Catalog<MediaItem> catalog;
    private final BatchLogger logger;

    // Controls whether the monitoring thread should continue.
    private volatile boolean running = false;

    private Thread monitorThread;

    public CatalogMonitor(
            Catalog<MediaItem> catalog,
            BatchLogger logger) {

        this.catalog = catalog;
        this.logger = logger;
    }

    // Starts the background monitoring thread.
    public void start() {

        if (running) {
            return;
        }

        running = true;

        monitorThread = new Thread(this);
        monitorThread.setName("Catalog-Monitor");

        monitorThread.start();
    }

    // Stops the background monitoring thread.
    public void stop() {

        running = false;

        if (monitorThread != null) {
            monitorThread.interrupt();
        }
    }

    // This method runs in the background.
    @Override
    public void run() {

        logger.notify("Catalog monitoring started.");

        while (running) {

            checkOverdueItems();

            try {
                // Wait 10 seconds before checking again.
                Thread.sleep(10000);

            } catch (InterruptedException e) {

                // Restore the interrupted status and exit.
                Thread.currentThread().interrupt();
                break;
            }
        }

        logger.notify("Catalog monitoring stopped.");
    }

    // Finds and reports overdue items.
    private void checkOverdueItems() {

        LocalDate today = LocalDate.now();

        List<MediaItem> overdueItems =
                catalog.overdueItems(today);

        if (overdueItems.isEmpty()) {
            logger.notify("No overdue items found.");
            return;
        }

        String[] messages = overdueItems.stream()
                .map(this::formatOverdueMessage)
                .toArray(String[]::new);

        logger.log("OVERDUE", messages);
    }

    private String formatOverdueMessage(MediaItem item) {
        return "Overdue: " + item.getTitle()
                + " | Due date: " + item.getDueDate();
    }
}
