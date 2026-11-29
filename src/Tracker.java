import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Carries out each command the user can type.
 * Problems the user can fix (bad input, no timer running) are thrown as
 * IllegalArgumentException or IllegalStateException so Main can print one clear message.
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
        LocalDateTime end = now();
        LocalDateTime start = end.minusMinutes(minutes);
        SessionStore.save(new Session(className, start, end, minutes));
        System.out.println("Saved " + minutes + " min for " + className + ".");
    }

    /**
     * Starts a live timer, e.g. "start CS180".
     *
     * @param className the class about to be studied
     * @throws IOException if the timer cannot be saved
     */
    public static void start(String className) throws IOException {
        if (ActiveTimer.isRunning()) {
            Session running = ActiveTimer.read();
            throw new IllegalStateException("A timer is already running for " + running.getClassName()
                    + " (started " + running.getStart() + "). Run \"stop\" first.");
        }
        ActiveTimer.begin(className, now());
        System.out.println("Timer started for " + className + ".");
    }

    /**
     * Stops the live timer and saves the finished session.
     *
     * @throws IOException if the timer or session file cannot be used
     */
    public static void stop() throws IOException {
        if (!ActiveTimer.isRunning()) {
            throw new IllegalStateException("No timer is running. Start one with \"start <class>\".");
        }
        Session running = ActiveTimer.read();
        LocalDateTime end = now();
        long minutes = Duration.between(running.getStart(), end).toMinutes();
        ActiveTimer.clear();

        // A session under a minute is almost always a mistaken start, so it is not saved.
        if (minutes < 1) {
            System.out.println("Timer stopped after less than a minute, so nothing was saved.");
            return;
        }
        SessionStore.save(new Session(running.getClassName(), running.getStart(), end, minutes));
        System.out.println("Session saved: " + running.getClassName() + ", " + minutes + " min.");
    }

    /**
     * Current time rounded down to the minute, since the tracker only counts whole minutes.
     */
    private static LocalDateTime now() {
        return LocalDateTime.now().withSecond(0).withNano(0);
    }
}
