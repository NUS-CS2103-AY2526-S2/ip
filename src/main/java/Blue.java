import java.util.ArrayList;
import java.util.Scanner;

/**
 * Project Blue
 */
public class Blue {
    private ArrayList<Task> tasks;

    public Blue() {
        tasks = new ArrayList<>();
    }

    private void print(String text) {
        System.out.println("[Blue]: " + text);
    }

    private String prompt(Scanner sc) {
        System.out.print("[You]: ");
        return sc.nextLine();
    }

    private void run() {
        Scanner sc = new Scanner(System.in);
        print("Hello! I'm Blue");
        print("What can I do for u?");
        String cmd = prompt(sc);

        while (!cmd.equalsIgnoreCase("bye")) {
            if (cmd.equalsIgnoreCase("list")) {
                print("");
                int c = 1;
                for (Task task : tasks) {
                    System.out.println("     " + c++ + ". " + task.getDesc());
                }
            } else {
                tasks.add(new Task(cmd));
                print("added task: " + cmd);
            }
            cmd = prompt(sc);
        }

        print("Bye. Hope to see u again soon!");
        sc.close();
    }

    public static void main(String[] args) {
        new Blue().run();
    }
}
