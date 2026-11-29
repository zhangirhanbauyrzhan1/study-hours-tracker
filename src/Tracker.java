import java.io.IOException;
import java.time.LocalDateTime;

/**
 * Carries out each command the user can type.
 *
 * @author Zhanggirkhan Bauyrzhan
 * @version November 2026
 */
public class Tracker {

    /**
     * Logs a session after the fact, e.g. "add MA1610 2h".
     * The session is recorded as ending now, since the user is usually
     * logging time they just finished.
     *
     * @param className the class studied
     * @param time      how long, e.g. 2h, 90m or 1h30m
     * @throws IOException if the session cannot be saved
     */
    public static void add(String className, String time) throws IOException {
        long minutes = TimeParser.toMinutes(time);
        LocalDateTime end = LocalDateTime.now().withSecond(0).withNano(0);
        LocalDateTime start = end.minusMinutes(minutes);
        SessionStore.save(new Session(className, start, end, minutes));
        System.out.println("Saved " + minutes + " min for " + className + ".");
    }
}
