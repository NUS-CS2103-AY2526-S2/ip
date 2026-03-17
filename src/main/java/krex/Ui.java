package krex;

/**
 * Handles all user interaction for the text-based (CLI) interface.
 * Provides methods for reading input and displaying formatted messages.
 */

import java.util.Scanner;

public class Ui {
    private static final String LINE = "____________________________________________________________";
    private final Scanner sc;

    /**
     * Constructs a new Ui that reads from standard input.
     */
    public Ui() {
        sc = new Scanner(System.in);
    }

    /**
     * Displays the welcome message when the application starts.
     */
    public void showWelcome() {
        System.out.println(LINE);
        System.out.println("Hello! I'm Krex");
        System.out.println("What can I do for you?");
        System.out.println(LINE);
    }

    /**
     * Displays the farewell message when the application exits.
     */
    public void showBye() {
        System.out.println(LINE);
        System.out.println("Bye. Hope to see you again soon!");
        System.out.println(LINE);
    }

    /**
     * Displays an informational message, wrapped in horizontal lines.
     *
     * @param message The message to display.
     */
    public void showMessage(String message) {
        System.out.println(LINE);
        System.out.println(message);
        System.out.println(LINE);
    }

    /**
     * Displays an error message, wrapped in horizontal lines.
     *
     * @param message The error message to display.
     */
    public void showError(String message) {
        System.out.println(LINE);
        System.out.println(message);
        System.out.println(LINE);
    }

    /**
     * Reads and returns the next line of user input, trimmed of leading and trailing whitespace.
     *
     * @return The trimmed user input string.
     */
    public String readCommand() {
        return sc.nextLine().trim();
    }

    /**
     * Closes the underlying input scanner.
     */
    public void close() {
        sc.close();
    }
}