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
     *
     * @return all sessions in the order they were saved
     * @throws IOException if the file exists but cannot be read
     */
    public static List<Session> loadAll() throws IOException {
        List<Session> sessions = new ArrayList<>();
        for (String line : Files.readAllLines(FILE)) {
            sessions.add(Session.fromCsv(line));
        }
        return sessions;
    }
}
