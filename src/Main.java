/**
 * Entry point for the Study Hours Tracker command-line tool.
 *
 * @author Zhanggirkhan Bauyrzhan
 * @version November 2026
 */
public class Main {

    public static void main(String[] args) {
        printUsage();
    }

    /**
     * Prints every command the tool understands.
     */
    private static void printUsage() {
        System.out.println("Study Hours Tracker");
        System.out.println();
        System.out.println("Usage:");
        System.out.println("  start <class>        start a live timer, e.g. start CS180");
        System.out.println("  stop                 stop the timer and save the session");
        System.out.println("  add <class> <time>   log time after the fact, e.g. add MA1610 2h or 90m");
        System.out.println("  report               show this week's hours per class");
        System.out.println("  classes              list every class with logged time");
    }
}
