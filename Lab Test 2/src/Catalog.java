
import java.io.Serializable;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static java.time.temporal.ChronoUnit.DAYS;

public class Catalog<T extends Borrowable> implements Serializable {

    private static final long serialVersionUID = 1L;

    private Map<Integer, T> items = new LinkedHashMap<>();

    // Runtime-only fields: these are not serialized.
    private transient BatchLogger runtimeLogger;
    private transient volatile boolean monitorRunning;
    private transient Thread monitorThread;

    public Catalog() {
        initializeRuntimeFields();
    }

    private void initializeRuntimeFields() {
        runtimeLogger = new BatchLogger();
        monitorRunning = false;
        monitorThread = null;
    }

    public void addItem(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }

        if (items.containsKey(item.getId())) {
            throw new IllegalArgumentException("Duplicate item ID.");
        }

        items.put(item.getId(), item);
    }

    public T findById(int id) {
        return items.get(id);
    }

    public boolean removeItem(int id) {
        return items.remove(id) != null;
    }

    public List<T> allItems() {
        return new ArrayList<>(items.values());
    }

    public List<T> availableItems() {
        return items.values()
                .stream()
                .filter(item ->
                        item.getStatus() == ItemStatus.AVAILABLE)
                .toList();
    }

    public List<T> borrowedItems() {
        return items.values()
                .stream()
                .filter(item ->
                        item.getStatus() == ItemStatus.ON_LOAN)
                .toList();
    }

    public List<T> overdueItems(LocalDate today) {
        return items.values()
                .stream()
                .filter(item ->
                        item.getStatus() == ItemStatus.ON_LOAN)
                .filter(item ->
                        item.getDueDate() != null
                                && item.getDueDate().isBefore(today))
                .toList();
    }

    public int size() {
        return items.size();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    // Non-static inner class.
    public class CatalogFormatter {

        public String format(Borrowable item, LocalDate today) {

            String type = "Unknown";

            // instanceof identifies the actual media type.
            if (item instanceof Book) {
                type = "Book";
            } else if (item instanceof Magazine) {
                type = "Magazine";
            } else if (item instanceof DVD) {
                type = "DVD";
            }

            String result = type + ": " + item.getTitle()
                    + " | ID: " + item.getId()
                    + " | Status: " + item.getStatus();

            if (item.getDueDate() != null
                    && item.getDueDate().isBefore(today)) {

                long overdueDays =
                        DAYS.between(item.getDueDate(), today);

                Period overduePeriod =
                        Period.between(item.getDueDate(), today);

                result += " | Overdue by " + overdueDays
                        + " days (" + overduePeriod + ")";
            }

            return result;
        }
    }

    // Reinitialize transient fields after loading the catalog.
    private void readObject(ObjectInputStream input)
            throws IOException, ClassNotFoundException {

        input.defaultReadObject();
        initializeRuntimeFields();
    }
}
