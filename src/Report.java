import java.io.IOException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * Builds the weekly report and the class list from the saved sessions.
 *
 * @author Zhanggirkhan Bauyrzhan
 * @version November 2026
 */
public class Report {
    private static final DateTimeFormatter DAY = DateTimeFormatter.ofPattern("MMM d");

    /**
     * Prints hours per class for the current week, Monday through Sunday.
     *
     * @throws IOException if the session file cannot be read
     */
    public static void printWeek() throws IOException {
        LocalDate monday = LocalDate.now().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        LocalDate sunday = monday.plusDays(6);

        // TreeMap keeps the classes in alphabetical order in the table.
        Map<String, Long> minutesPerClass = new TreeMap<>();
        for (Session session : SessionStore.loadAll()) {
            // A session counts toward the week it started in, even if it ran past midnight.
            LocalDate day = session.getStart().toLocalDate();
            if (!day.isBefore(monday) && !day.isAfter(sunday)) {
                minutesPerClass.merge(session.getClassName(), session.getMinutes(), Long::sum);
            }
        }

        System.out.println("This week (" + monday.format(DAY) + " - " + sunday.format(DAY) + ")");
        if (minutesPerClass.isEmpty()) {
            System.out.println("No study time logged this week yet.");
            return;
        }
        long total = 0;
        System.out.printf("%-12s %8s%n", "Class", "Time");
        for (Map.Entry<String, Long> entry : minutesPerClass.entrySet()) {
            System.out.printf("%-12s %8s%n", entry.getKey(), formatMinutes(entry.getValue()));
            total += entry.getValue();
        }
        System.out.println("---------------------");
        System.out.printf("%-12s %8s%n", "Total", formatMinutes(total));
    }

    /**
     * Prints every class that has any logged time, in alphabetical order.
     *
     * @throws IOException if the session file cannot be read
     */
    public static void printClasses() throws IOException {
        TreeSet<String> classes = new TreeSet<>();
        for (Session session : SessionStore.loadAll()) {
            classes.add(session.getClassName());
        }
        if (classes.isEmpty()) {
            System.out.println("No classes yet. Log time with \"add\" or \"start\".");
            return;
        }
        System.out.println("Classes:");
        for (String name : classes) {
            System.out.println("  " + name);
        }
    }

    /**
     * Formats minutes as hours and minutes, e.g. 135 becomes "2h 15m".
     */
    private static String formatMinutes(long minutes) {
        return (minutes / 60) + "h " + (minutes % 60) + "m";
    }
}
