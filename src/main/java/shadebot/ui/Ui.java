package shadebot.ui;

import shadebot.parsers.DefaultParser;
import shadebot.tasks.TaskList;

import java.util.Scanner;

public class Ui {
    private static Ui UI;
    private final static String logo = "   _____ _               _      \n" +
            "  / ____| |             | |     \n" +
            " | (___ | |__   __ _  __| | ___ \n" +
            "  \\___ \\| '_ \\ / _` |/ _` |/ _ \\\n" +
            "  ____) | | | | (_| | (_| |  __/\n" +
            " |_____/|_| |_|\\__,_|\\__,_|\\___|\n";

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

    public static Ui getInstance() {
        if (Ui.UI == null) {
            Ui.UI = new Ui();
        }
        return Ui.UI;
    }
}
