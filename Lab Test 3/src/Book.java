
public class Book extends MediaItem {

    private String author;
    private String isbn;

    // Constructor
    public Book(int id, String title, String author, String isbn) {

        super(id, title);

        this.author = author;
        this.isbn = isbn;
    }

    // Getters
    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    // Display book information
    @Override
    public String toString() {
        return "Book {" +
                "ID=" + getId() +
                ", Title='" + getTitle() + '\'' +
                ", Author='" + author + '\'' +
                ", ISBN='" + isbn + '\'' +
                ", Status=" + getStatus() +
                '}';
    }

    // Static nested Builder class
    public static class Builder {

        private int id;
        private String title;
        private String author;
        private String isbn;

        public Builder id(int id) {
            this.id = id;
            return this;
        }

        public Builder title(String title) {
            this.title = title;
            return this;
        }

        public Builder author(String author) {
            this.author = author;
            return this;
        }

        public Builder isbn(String isbn) {
            this.isbn = isbn;
            return this;
        }

        public Book build() {

            if (title == null || title.isBlank()) {
                throw new IllegalArgumentException(
                        "Book title cannot be empty."
                );
            }

            if (author == null || author.isBlank()) {
                throw new IllegalArgumentException(
                        "Author cannot be empty."
                );
            }

            return new Book(id, title, author, isbn);
        }
    }
}
