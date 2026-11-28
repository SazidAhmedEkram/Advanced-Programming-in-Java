
import java.util.Comparator;
import java.util.Map;

public class MediaItemComparator {

    // Sort by title alphabetically
    public static Comparator<MediaItem> byTitle() {

        return Comparator.comparing(
                MediaItem::getTitle
        );
    }

    // Sort by ID in descending order
    public static Comparator<MediaItem> byIdDescending() {

        return Comparator.comparingInt(
                MediaItem::getId
        ).reversed();
    }

    // Sort by circulation count, most borrowed first. Items without a loan
    // record are treated as having a count of zero.
    public static Comparator<MediaItem> byBorrowingCount(
            Map<MediaItem, Long> borrowingCounts) {

        return Comparator
                .comparingLong((MediaItem item) ->
                        borrowingCounts.getOrDefault(item, 0L))
                .reversed()
                .thenComparing(MediaItem::getTitle, String.CASE_INSENSITIVE_ORDER)
                .thenComparingInt(MediaItem::getId);
    }
}
