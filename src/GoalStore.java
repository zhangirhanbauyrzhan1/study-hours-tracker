import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * Saves and loads weekly study goals from data/goals.csv (one row per class: class,minutes).
 *
 * @author Zhanggirkhan Bauyrzhan
 * @version November 2026
 */
public class GoalStore {
    private static final Path FILE = Path.of("data", "goals.csv");

    /**
     * Sets the weekly goal for one class, replacing any old goal for it.
     * Unlike sessions, goals are rewritten as a whole file because each class
     * has at most one goal and changing a goal must replace the old value.
     *
     * @param className the class
     * @param minutes   the weekly goal in minutes
     * @throws IOException if the file cannot be read or written
     */
    public static void setGoal(String className, long minutes) throws IOException {
        Map<String, Long> goals = loadAll();
        goals.put(className, minutes);

        List<String> lines = new ArrayList<>();
        for (Map.Entry<String, Long> entry : goals.entrySet()) {
            lines.add(entry.getKey() + "," + entry.getValue());
        }
        Files.createDirectories(FILE.getParent());
        Files.write(FILE, lines);
    }

    /**
     * Reads every goal. A missing file means no goals have been set yet.
     * Unreadable rows are skipped so one bad line does not hide the other goals.
     *
     * @return goal minutes for each class, in alphabetical order
     * @throws IOException if the file exists but cannot be read
     */
    public static Map<String, Long> loadAll() throws IOException {
        Map<String, Long> goals = new TreeMap<>();
        if (!Files.exists(FILE)) {
            return goals;
        }
        for (String line : Files.readAllLines(FILE)) {
            String[] parts = line.split(",");
            if (parts.length != 2) {
                continue;
            }
            try {
                goals.put(parts[0], Long.parseLong(parts[1].trim()));
            } catch (NumberFormatException e) {
                // skip this row and keep the rest
            }
        }
        return goals;
    }
}
