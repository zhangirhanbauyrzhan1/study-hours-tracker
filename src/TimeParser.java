import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Turns text like "2h", "90m" or "1h30m" into a number of minutes.
 *
 * @author Zhanggirkhan Bauyrzhan
 * @version November 2026
 */
public class TimeParser {
    // Optional hours part followed by an optional minutes part, e.g. 2h, 45m, 1h30m.
    private static final Pattern TIME = Pattern.compile("(?:(\\d{1,4})h)?(?:(\\d{1,5})m)?");
    // No single study session is longer than a day, so anything bigger is a typo.
    public static final long MAX_SESSION_MINUTES = 24 * 60;

    /**
     * Converts a time like "1h30m" into minutes, allowing at most one day.
     *
     * @param text the time the user typed
     * @return the total minutes
     * @throws IllegalArgumentException if the text is not a valid time, is zero or is over 24 hours
     */
    public static long toMinutes(String text) {
        return toMinutes(text, MAX_SESSION_MINUTES);
    }

    /**
     * Converts a time like "1h30m" into minutes with a custom upper limit.
     *
     * @param text       the time the user typed
     * @param maxMinutes the largest value accepted
     * @return the total minutes
     * @throws IllegalArgumentException if the text is not a valid time, is zero or is over the limit
     */
    public static long toMinutes(String text, long maxMinutes) {
        Matcher match = TIME.matcher(text.toLowerCase());
        // The pattern also matches an empty string, so that case is rejected here.
        if (text.isEmpty() || !match.matches()) {
            throw new IllegalArgumentException("Invalid time \"" + text + "\". Use something like 2h, 90m or 1h30m.");
        }
        long hours = match.group(1) == null ? 0 : Long.parseLong(match.group(1));
        long minutes = match.group(2) == null ? 0 : Long.parseLong(match.group(2));
        long total = hours * 60 + minutes;
        if (total == 0) {
            throw new IllegalArgumentException("Time must be more than 0 minutes.");
        }
        if (total > maxMinutes) {
            throw new IllegalArgumentException("Time can be at most " + (maxMinutes / 60) + "h here.");
        }
        return total;
    }
}
