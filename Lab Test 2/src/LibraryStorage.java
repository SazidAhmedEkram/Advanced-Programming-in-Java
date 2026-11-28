import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

public class LibraryStorage {

    private static final String FILE_NAME = "library.dat";

    // Save the catalog to a file.
    public static void save(Catalog<MediaItem> catalog) {

        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             new FileOutputStream(FILE_NAME))) {

            output.writeObject(catalog);

            System.out.println("Library data saved successfully.");

        } catch (IOException e) {

            System.out.println("Error saving library: "
                    + e.getMessage());
        }
    }

    // Load the catalog from a file.
    @SuppressWarnings("unchecked")
    public static Catalog<MediaItem> load() {

        try (ObjectInputStream input =
                     new ObjectInputStream(
                             new FileInputStream(FILE_NAME))) {

            Catalog<MediaItem> catalog =
                    (Catalog<MediaItem>) input.readObject();

            System.out.println("Library data loaded successfully.");

            return catalog;

        } catch (IOException | ClassNotFoundException e) {

            System.out.println("Could not load library: "
                    + e.getMessage());

            return new Catalog<>();
        }
    }
}