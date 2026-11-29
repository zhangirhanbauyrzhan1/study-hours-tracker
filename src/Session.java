import java.time.LocalDateTime;

/**
 * One block of study time for a single class.
 *
 * @author Zhanggirkhan Bauyrzhan
 * @version November 2026
 */
public class Session {
    private final String className;
    private final LocalDateTime start;
    private final LocalDateTime end;
    private final long minutes;

    public Session(String className, LocalDateTime start, LocalDateTime end, long minutes) {
        this.className = className;
        this.start = start;
        this.end = end;
        this.minutes = minutes;
    }

    public String getClassName() {
        return className;
    }

    public LocalDateTime getStart() {
        return start;
    }

    public long getMinutes() {
        return minutes;
    }

    /**
     * Turns this session into one CSV row: class,start,end,minutes.
     * Times use the ISO format (2026-11-29T17:40) so they can be parsed back exactly.
     *
     * @return the CSV row
     */
    public String toCsv() {
        return className + "," + start + "," + end + "," + minutes;
    }

    /**
     * Builds a session from one CSV row written by toCsv().
     *
     * @param line the CSV row
     * @return the session stored in that row
     * @throws IllegalArgumentException if the row does not have exactly four values
     */
    public static Session fromCsv(String line) {
        String[] parts = line.split(",");
        if (parts.length != 4) {
            throw new IllegalArgumentException("Expected 4 values but found " + parts.length);
        }
        return new Session(parts[0],
                LocalDateTime.parse(parts[1]),
                LocalDateTime.parse(parts[2]),
                Long.parseLong(parts[3]));
    }
}
