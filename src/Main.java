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

        // Commands are case-insensitive so "Report" and "report" both work.
        String command = args[0].toLowerCase();
        switch (command) {
            case "start":
                System.out.println("start: not implemented yet");
                break;
            case "stop":
                System.out.println("stop: not implemented yet");
                break;
            case "add":
                runAdd(args);
                break;
            case "report":
                System.out.println("report: not implemented yet");
                break;
            case "classes":
                System.out.println("classes: not implemented yet");
                break;
            default:
                System.out.println("Unknown command: " + args[0]);
                System.out.println();
                printUsage();
        }
    }

    /**
     * Checks the arguments for "add" and runs it, turning any problem into a clear message.
     *
     * @param args the full command line, e.g. [add, MA1610, 2h]
     */
    private static void runAdd(String[] args) {
        if (args.length != 3) {
            System.out.println("Usage: add <class> <time>, e.g. add MA1610 2h");
            return;
        }
        try {
            Tracker.add(args[1], args[2]);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error: could not save the session (" + e.getMessage() + ").");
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
        System.out.println("  report               show this week's hours per class");
        System.out.println("  classes              list every class with logged time");
    }
}
