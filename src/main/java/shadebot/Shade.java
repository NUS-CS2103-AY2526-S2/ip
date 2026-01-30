package shadebot;

import shadebot.exceptions.UnknownCommandException;
import shadebot.parsers.DefaultParser;
import shadebot.storage.DefaultStorage;
import shadebot.tasks.Task;
import shadebot.tasks.TaskList;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Main shadebot.Shade class
 */
public class Shade {
    private final TaskList tasks;

    public Shade(TaskList storage) {
        this.tasks = storage;
    }

    public void run() {
        String logo = "   _____ _               _      \n" +
                "  / ____| |             | |     \n" +
                " | (___ | |__   __ _  __| | ___ \n" +
                "  \\___ \\| '_ \\ / _` |/ _` |/ _ \\\n" +
                "  ____) | | | | (_| | (_| |  __/\n" +
                " |_____/|_| |_|\\__,_|\\__,_|\\___|\n";
        System.out.println("Hello! I'm \n" + logo);
        System.out.println("What can I do for you?\n");

        Scanner s = new Scanner(System.in);
        for (String inp = s.nextLine().strip(); !inp.equals("bye"); inp = s.nextLine().strip()) {
            try {
                System.out.println(new DefaultParser().parse(inp).execute(this.tasks));
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
        }
        System.out.println("Bye. Hope to see you again soon!\n");
    }

    public static void main(String[] args) throws IOException {
        new Shade(new TaskList(DefaultStorage.getInstance().load())).run();
    }

}
