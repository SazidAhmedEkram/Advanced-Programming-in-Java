
public class DVD extends MediaItem {

    private String director;
    private int durationMinutes;

    // Constructor
    public DVD(
            int id,
            String title,
            String director,
            int durationMinutes) {

        super(id, title);

        this.director = director;
        this.durationMinutes = durationMinutes;
    }

    // Getter for director
    public String getDirector() {
        return director;
    }

    // Getter for duration
    public int getDurationMinutes() {
        return durationMinutes;
    }

    // Display DVD information
    @Override
    public String toString() {

        return "DVD {" +
                "ID=" + getId() +
                ", Title='" + getTitle() + '\'' +
                ", Director='" + director + '\'' +
                ", Duration=" + durationMinutes + " minutes" +
                ", Status=" + getStatus() +
                '}';
    }
}
