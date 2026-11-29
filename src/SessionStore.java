import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

/**
 * Saves and loads study sessions from data/sessions.csv.
 *
 * @author Zhanggirkhan Bauyrzhan
 * @version November 2026
 */
public class SessionStore {
    private static final Path FILE = Path.of("data", "sessions.csv");

    /**
     * Adds one session to the end of the CSV file.
     * Appending instead of rewriting the whole file means an older session
     * can never be lost if the program stops halfway through a save.
     *
     * @param session the session to save
     * @throws IOException if the file cannot be written
     */
    public static void save(Session session) throws IOException {
        Files.createDirectories(FILE.getParent());
        Files.writeString(FILE, session.toCsv() + System.lineSeparator(),
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    /**
     * Reads every saved session.
     * A missing file just means nothing has been logged yet, so it returns an empty list.
     * Rows that cannot be parsed (for example after editing the CSV by hand) are skipped
     * with a warning, so one bad line does not make all the other data unreadable.
     *
     * @return all valid sessions in the order they were saved
     * @throws IOException if the file exists but cannot be read
     */
    public static List<Session> loadAll() throws IOException {
        List<Session> sessions = new ArrayList<>();
        if (!Files.exists(FILE)) {
            return sessions;
        }
        int skipped = 0;
        for (String line : Files.readAllLines(FILE)) {
            if (line.isBlank()) {
                continue;
            }
            try {
                sessions.add(Session.fromCsv(line));
            } catch (RuntimeException e) {
                skipped++;
            }
        }
        if (skipped > 0) {
            System.out.println("Warning: skipped " + skipped + " unreadable line(s) in " + FILE + ".");
        }
        return sessions;
    }
}
