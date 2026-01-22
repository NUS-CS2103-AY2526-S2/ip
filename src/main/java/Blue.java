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

    private String prompt(Scanner sc) {
        System.out.print("[You]: ");
        return sc.nextLine();
    }

    private void print(String text) {
        System.out.println("[Blue]: " + text);
    }

    private void printAdded(Task task) {
        print("Got it. I've added this task:");
        System.out.println("         " + task.toString());
        System.out.println("        " + "Now you have " + tasks.size() + " tasks in the list.");
    }

    private void run() {
        Scanner sc = new Scanner(System.in);
        print("Hello! I'm Blue");
        print("What can I do for u?");
        String cmd = prompt(sc);

        while (!cmd.equalsIgnoreCase("bye")) {
            String[] cmdb = cmd.split(" ", 2);
            String action = cmdb[0];
            String rest = cmdb.length > 1 ? cmdb[1] : "";

            switch (action) {
            case "list":
                print("Here are the tasks in your list:");
                int c = 1;
                for (Task task : tasks) {
                    System.out.println("          " + c++ + "." + task.toString());
                }
                break;
            case "mark":
                Task t1 = tasks.get(Integer.parseInt(rest) - 1);
                t1.mark();
                print("Nice! I've marked this task as done:");
                System.out.println("         " + t1);
                break;
            case "unmark":
                Task t2 = tasks.get(Integer.parseInt(rest) - 1);
                t2.unmark();
                print("OK, I've marked this task as not done yet:");
                System.out.println("         " + t2);
                break;
            case "todo":
                Todo td = new Todo(rest);
                tasks.add(td);
                printAdded(td);
                break;
            case "deadline":
                String[] descBy = rest.split(" /by ", 2);
                Deadline dl = new Deadline(descBy[0], descBy[1]);
                tasks.add(dl);
                printAdded(dl);
                break;
            case "event":
                String[] descFromTo = rest.split(" /from | /to ", 3);
                Event ev = new Event(descFromTo[0], descFromTo[1], descFromTo[2]);
                tasks.add(ev);
                printAdded(ev);
                break;
            default:
                print("Invalid command!");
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
