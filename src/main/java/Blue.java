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
            String[] cmdb = cmd.split(" ");
            switch (cmdb[0]) {
            case "list":
                print("Here are the tasks in your list:");
                int c = 1;
                for (Task task : tasks) {
                    System.out.println("     " + c++ + "." + task.getDesc());
                }
                break;
            case "mark":
                Task t1 = tasks.get(Integer.parseInt(cmdb[1]) - 1);
                t1.mark();
                print("Nice! I've marked this task as done:");
                System.out.println("         " + t1.getDesc());
                break;
            case "unmark":
                Task t2 = tasks.get(Integer.parseInt(cmdb[1]) - 1);
                t2.unmark();
                print("OK, I've marked this task as not done yet:");
                System.out.println("         " + t2.getDesc());
                break;
            default:
                tasks.add(new Task(cmd));
                print("added task: " + cmd);
                break;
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
