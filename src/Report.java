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
     * Prints time per class for the current week, Monday through Sunday,
     * next to each class's weekly goal if one is set.
     *
     * @throws IOException if a data file cannot be read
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

        // A class with a goal but no time yet still appears, so a 0h week is visible.
        Map<String, Long> goals = GoalStore.loadAll();
        for (String className : goals.keySet()) {
            minutesPerClass.putIfAbsent(className, 0L);
        }

        System.out.println("This week (" + monday.format(DAY) + " - " + sunday.format(DAY) + ")");
        if (minutesPerClass.isEmpty()) {
            System.out.println("No study time logged this week yet.");
            return;
        }
        long total = 0;
        System.out.printf("%-12s %8s %8s %9s%n", "Class", "Time", "Goal", "Progress");
        for (Map.Entry<String, Long> entry : minutesPerClass.entrySet()) {
            long minutes = entry.getValue();
            Long goal = goals.get(entry.getKey());
            String goalText = goal == null ? "-" : formatMinutes(goal);
            String progress = goal == null ? "-" : (minutes * 100 / goal) + "%";
            System.out.printf("%-12s %8s %8s %9s%n", entry.getKey(), formatMinutes(minutes), goalText, progress);
            total += minutes;
        }
        System.out.println("---------------------------------------");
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
