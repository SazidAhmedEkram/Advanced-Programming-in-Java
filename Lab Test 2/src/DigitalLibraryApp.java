import java.util.List;
import java.util.Scanner;

public class DigitalLibraryApp {

    public static void main(String[] args) {

        // Load previously saved library data.
        Catalog<MediaItem> catalog = LibraryStorage.load();

        BatchLogger logger = new BatchLogger();

        // Add sample items only if the catalog is empty.
        if (catalog.isEmpty()) {

            Book book = new Book.Builder()
                    .id(1)
                    .title("Java Programming")
                    .author("James Gosling")
                    .isbn("111-111")
                    .build();

            Magazine magazine = new Magazine(
                    2,
                    "Technology Today",
                    "Tech Publications",
                    15
            );

            DVD dvd = new DVD(
                    3,
                    "Java Tutorial",
                    "John Smith",
                    120
            );

            catalog.addItem(book);
            catalog.addItem(magazine);
            catalog.addItem(dvd);

            logger.notify("Sample items added.");
        }

        // Autoboxing: int becomes Integer.
        Integer totalItems = catalog.size();

        // Unboxing: Integer becomes int.
        int itemCount = totalItems;

        System.out.println("Total library items: " + itemCount);

        CatalogMonitor monitor =
                new CatalogMonitor(catalog, logger);

        monitor.start();

        try {
            runMenu(catalog, logger);
        } finally {

            // Stop the background thread.
            monitor.stop();

            // Save data before exiting.
            LibraryStorage.save(catalog);
        }
    }
    private static void runMenu(
            Catalog<MediaItem> catalog,
            BatchLogger logger) {

        Scanner scanner = new Scanner(System.in);

        boolean running = true;

        while (running) {

            System.out.println("\n===== DIGITAL LIBRARY =====");
            System.out.println("1. Display all items");
            System.out.println("2. Borrow an item");
            System.out.println("3. Return an item");
            System.out.println("4. Display available items");
            System.out.println("5. Display borrowed items");
            System.out.println("6. Display overdue items");
            System.out.println("7. Exit");

            System.out.print("Choose an option: ");

            int choice;

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {

                case 1:
                    displayItems((List<MediaItem>) catalog.allItems());
                    break;

                case 2:
                    borrowItem(catalog, scanner, logger);
                    break;

                case 3:
                    returnItem(catalog, scanner, logger);
                    break;

                case 4:
                    displayItems(catalog.availableItems());
                    break;

                case 5:
                    displayItems(catalog.borrowedItems());
                    break;

                case 6:
                    displayItems(
                            catalog.overdueItems(java.time.LocalDate.now())
                    );
                    break;

                case 7:
                    running = false;
                    System.out.println("Exiting library...");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }

        scanner.close();
    }

    private static void displayItems(List<MediaItem> items) {

        if (items.isEmpty()) {
            System.out.println("No items found.");
            return;
        }

        Catalog<MediaItem> temporaryCatalog =
                new Catalog<>();

        Catalog<MediaItem>.CatalogFormatter formatter =
                temporaryCatalog.new CatalogFormatter();

        System.out.println("\n===== MEDIA ITEMS =====");

        for (MediaItem item : items) {
            System.out.println(
                    formatter.format(item, java.time.LocalDate.now())
            );
        }
    }

    private static void borrowItem(
            Catalog<MediaItem> catalog,
            Scanner scanner,
            BatchLogger logger) {

        try {
            System.out.print("Enter item ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            MediaItem item = catalog.findById(id);

            if (item == null) {
                System.out.println("Item not found.");
                return;
            }

            System.out.print("Enter loan duration in days: ");
            int days = Integer.parseInt(scanner.nextLine());

            item.borrow(days);

            logger.notify(
                    "Borrowed: " + item.getTitle()
            );

            System.out.println("Item borrowed successfully.");

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numbers.");
        } catch (IllegalArgumentException |
                 IllegalStateException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void returnItem(
            Catalog<MediaItem> catalog,
            Scanner scanner,
            BatchLogger logger) {

        try {
            System.out.print("Enter item ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            MediaItem item = catalog.findById(id);

            if (item == null) {
                System.out.println("Item not found.");
                return;
            }

            item.returnItem();

            logger.notify(
                    "Returned: " + item.getTitle()
            );

            System.out.println("Item returned successfully.");

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid ID.");
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}