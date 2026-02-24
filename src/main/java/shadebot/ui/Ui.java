package shadebot.ui;

import java.util.Scanner;

import shadebot.parsers.DefaultParser;
import shadebot.tasks.TaskList;

/**
 * Handles user interaction for ShadeBot.
 * <p>
 * Responsible for displaying messages, reading input from the console,
 * and executing commands using {@link DefaultParser}.
 * Implements a singleton pattern to ensure only one instance exists.
 */
public class Ui {
    /** Singleton instance of {@link Ui}. */
    private static Ui ui;

    /** ASCII logo displayed when ShadeBot starts. */
    private static final String logo = "   _____ _               _      \n"
            + "  / ____| |             | |     \n"
            + " | (___ | |__   __ _  __| | ___ \n"
            + "  \\___ \\| '_ \\ / _` |/ _` |/ _ \\\n"
            + "  ____) | | | | (_| | (_| |  __/\n"
            + " |_____/|_| |_|\\__,_|\\__,_|\\___|\n";

    /**
     * Runs the main user interface loop, reading input from the console
     * and executing commands on the provided {@link TaskList}.
     *
     * @param tasks the {@link TaskList} on which commands operate
     */
    public void run(TaskList tasks) {
        System.out.println("Hello! I'm \n" + logo);
        System.out.println("What can I do for you?\n");

        Scanner s = new Scanner(System.in);
        for (String inp = s.nextLine().strip(); !inp.equals("bye"); inp = s.nextLine().strip()) {
            try {
                System.out.println(new DefaultParser().parse(inp).execute(tasks));
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
        }
        System.out.println("Bye. Hope to see you again soon!\n");

    }

    /**
     * Returns the singleton instance of {@link Ui}.
     *
     * @return the singleton {@link Ui} instance
     */
    public static Ui getInstance() {
        if (Ui.ui == null) {
            Ui.ui = new Ui();
        }
        return Ui.ui;
    }
}
