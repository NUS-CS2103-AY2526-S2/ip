import java.util.ArrayList;
import java.util.Scanner;

/**
 * Project Blue
 */
public class Blue {
    private ArrayList<Task> tasks;
    private Storage storage;

    /**
     * Blue constructor
     */
    public Blue(String filePath) {
        storage = new Storage(filePath);
        try {
            tasks = storage.load();
        } catch (BlueException e) {
            System.out.println("[Blue]: " + e.getMessage());
            tasks = new ArrayList<>();
        }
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

    private void saveTasks() {
        try {
            storage.save(tasks);
        } catch (BlueException e) {
            print(e.getMessage());
        }
    }

    private void run() {
        Scanner sc = new Scanner(System.in);
        print("Hello! I'm Blue");
        print("What can I do for u?");
        String cmd = prompt(sc);

        while (!cmd.equalsIgnoreCase("bye")) {
            try {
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
                    saveTasks();
                    break;
                case "unmark":
                    Task t2 = tasks.get(Integer.parseInt(rest) - 1);
                    t2.unmark();
                    print("OK, I've marked this task as not done yet:");
                    System.out.println("         " + t2);
                    saveTasks();
                    break;
                case "delete":
                    Task removed = tasks.remove(Integer.parseInt(rest) - 1);
                    print("Noted. I've removed this task:");
                    System.out.println("         " + removed);
                    print("Now you have " + tasks.size() + " tasks in the list.");
                    saveTasks();
                    break;
                case "todo":
                    if (rest.isEmpty()) {
                        throw new BlueException("[INVALID] The description of a todo cannot be empty.");
                    }
                    Todo td = new Todo(rest);
                    tasks.add(td);
                    printAdded(td);
                    saveTasks();
                    break;
                case "deadline":
                    String[] descBy = rest.split(" /by ", 2);
                    if (descBy.length < 2 || descBy[0].isEmpty()) {
                        throw new BlueException("[INVALID] The description of a deadline cannot be empty.");
                    }
                    if (descBy[1].isEmpty()) {
                        throw new BlueException("[INVALID] The deadline time cannot be empty.");
                    }
                    Deadline dl = new Deadline(descBy[0], descBy[1]);
                    tasks.add(dl);
                    printAdded(dl);
                    saveTasks();
                    break;
                case "event":
                    String[] descFromTo = rest.split(" /from | /to ", 3);
                    if (descFromTo.length < 3 || descFromTo[0].isEmpty()) {
                        throw new BlueException("[INVALID] The description of an event cannot be empty.");
                    }
                    if (descFromTo[1].isEmpty()) {
                        throw new BlueException("[INVALID] The event start time cannot be empty.");
                    }
                    if (descFromTo[2].isEmpty()) {
                        throw new BlueException("[INVALID] The event end time cannot be empty.");
                    }
                    Event ev = new Event(descFromTo[0], descFromTo[1], descFromTo[2]);
                    tasks.add(ev);
                    printAdded(ev);
                    saveTasks();
                    break;
                default:
                    throw new BlueException("[INVALID] Invalid command.");
                }
            } catch (BlueException e) {
                print(e.getMessage());
            } catch (Exception e) {
                print("[ERROR] Something went wrong.");
            }

            cmd = prompt(sc);
        }

        print("Bye. Hope to see u again soon!");
        sc.close();
    }

    public static void main(String[] args) {
        new Blue("./data/blue.txt").run();
    }
}
