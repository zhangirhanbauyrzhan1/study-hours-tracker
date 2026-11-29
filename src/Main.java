import java.io.IOException;

/**
 * Entry point for the Study Hours Tracker command-line tool.
 * Reads the command the user typed and hands it to the right part of the program.
 *
 * @author Zhanggirkhan Bauyrzhan
 * @version November 2026
 */
public class Main {

    public static void main(String[] args) {
        if (args.length == 0) {
            printUsage();
            return;
        }
        // All errors are caught here in one place, so every command reports
        // problems the same way and the program never ends with a stack trace.
        try {
            run(args);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error: could not read or write the data files (" + e.getMessage() + ").");
        }
    }

    /**
     * Sends the command to the matching Tracker method.
     *
     * @param args the full command line, e.g. [add, MA1610, 2h]
     * @throws IOException if a data file cannot be used
     */
    private static void run(String[] args) throws IOException {
        // Commands are case-insensitive so "Report" and "report" both work.
        String command = args[0].toLowerCase();
        switch (command) {
            case "start":
                requireArgs(args, 2, "start <class>, e.g. start CS180");
                Tracker.start(args[1]);
                break;
            case "stop":
                Tracker.stop();
                break;
            case "add":
                requireArgs(args, 3, "add <class> <time>, e.g. add MA1610 2h");
                Tracker.add(args[1], args[2]);
                break;
            case "goal":
                requireArgs(args, 3, "goal <class> <time>, e.g. goal CS180 6h");
                Tracker.setGoal(args[1], args[2]);
                break;
            case "report":
                Report.printWeek();
                break;
            case "classes":
                Report.printClasses();
                break;
            default:
                System.out.println("Unknown command: " + args[0]);
                System.out.println();
                printUsage();
        }
    }

    /**
     * Stops a command early if the wrong number of arguments was given.
     *
     * @param args     the full command line
     * @param expected how many words the command needs, including the command itself
     * @param usage    the correct form of the command
     */
    private static void requireArgs(String[] args, int expected, String usage) {
        if (args.length != expected) {
            throw new IllegalArgumentException("Usage: " + usage);
        }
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
        System.out.println("  goal <class> <time>  set a weekly goal, e.g. goal CS180 6h");
        System.out.println("  report               show this week's hours per class");
        System.out.println("  classes              list every class with logged time");
    }
}
