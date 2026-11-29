import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;

/**
 * Remembers a running timer between commands.
 * Each command is a separate run of the program, so "start" and "stop" cannot share
 * a variable. Instead, "start" writes the class and start time to data/active.txt
 * and "stop" reads it back. If the file exists, a timer is running.
 *
 * @author Zhanggirkhan Bauyrzhan
 * @version November 2026
 */
public class ActiveTimer {
    private static final Path FILE = Path.of("data", "active.txt");

    public static boolean isRunning() {
        return Files.exists(FILE);
    }

    /**
     * Records that a timer started now for the given class.
     *
     * @param className the class being studied
     * @param start     when the timer started
     * @throws IOException if the file cannot be written
     */
    public static void begin(String className, LocalDateTime start) throws IOException {
        Files.createDirectories(FILE.getParent());
        Files.writeString(FILE, className + "," + start);
    }

    /**
     * Reads the running timer as a session that has not ended yet.
     * The end time and minutes are filled in by the caller when it stops.
     *
     * @return the class name and start time of the running timer
     * @throws IOException if the file cannot be read
     * @throws IllegalStateException if the file is damaged; it is deleted so the user can start fresh
     */
    public static Session read() throws IOException {
        try {
            String[] parts = Files.readString(FILE).trim().split(",");
            LocalDateTime start = LocalDateTime.parse(parts[1]);
            return new Session(parts[0], start, start, 0);
        } catch (RuntimeException e) {
            clear();
            throw new IllegalStateException("The running timer was unreadable and has been reset. "
                    + "Start it again with \"start <class>\".");
        }
    }

    public static void clear() throws IOException {
        Files.deleteIfExists(FILE);
    }
}
