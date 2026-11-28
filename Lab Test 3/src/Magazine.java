
public class Magazine extends MediaItem {

    private String publisher;
    private int issueNumber;

    // Constructor
    public Magazine(
            int id,
            String title,
            String publisher,
            int issueNumber) {

        super(id, title);

        this.publisher = publisher;
        this.issueNumber = issueNumber;
    }

    // Getter for publisher
    public String getPublisher() {
        return publisher;
    }

    // Getter for issue number
    public int getIssueNumber() {
        return issueNumber;
    }

    // Display magazine information
    @Override
    public String toString() {

        return "Magazine {" +
                "ID=" + getId() +
                ", Title='" + getTitle() + '\'' +
                ", Publisher='" + publisher + '\'' +
                ", Issue Number=" + issueNumber +
                ", Status=" + getStatus() +
                '}';
    }
}
