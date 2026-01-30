import java.util.ArrayList;

/**
 * Project Blue
 */
public class Blue {
    private ArrayList<Task> tasks;
    private Storage storage;
    private Ui ui;

    /**
     * Blue constructor
     */
    public Blue(String filePath) {
        ui = new Ui();
        storage = new Storage(filePath);
        try {
            tasks = storage.load();
        } catch (BlueException e) {
            ui.showMessage(e.getMessage());
            tasks = new ArrayList<>();
        }
    }

    private void saveTasks() {
        try {
            storage.save(tasks);
        } catch (BlueException e) {
            ui.showMessage(e.getMessage());
        }
    }

    private void run() {
        ui.showWelcome();
        String cmd = ui.readCommand();

        while (!cmd.equalsIgnoreCase("bye")) {
            try {
                String[] cmdb = cmd.split(" ", 2);
                String action = cmdb[0];
                String rest = cmdb.length > 1 ? cmdb[1] : "";

                switch (action) {
                case "list":
                    ui.showTaskList(tasks);
                    break;
                case "mark":
                    Task t1 = tasks.get(Integer.parseInt(rest) - 1);
                    t1.mark();
                    ui.showTaskMarked(t1);
                    saveTasks();
                    break;
                case "unmark":
                    Task t2 = tasks.get(Integer.parseInt(rest) - 1);
                    t2.unmark();
                    ui.showTaskUnmarked(t2);
                    saveTasks();
                    break;
                case "delete":
                    Task removed = tasks.remove(Integer.parseInt(rest) - 1);
                    ui.showTaskDeleted(removed, tasks.size());
                    saveTasks();
                    break;
                case "todo":
                    if (rest.isEmpty()) {
                        throw new BlueException("[INVALID] The description of a todo cannot be empty.");
                    }
                    Todo td = new Todo(rest);
                    tasks.add(td);
                    ui.showTaskAdded(td, tasks.size());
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
                    ui.showTaskAdded(dl, tasks.size());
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
                    ui.showTaskAdded(ev, tasks.size());
                    saveTasks();
                    break;
                default:
                    throw new BlueException("[INVALID] Invalid command.");
                }
            } catch (BlueException e) {
                ui.showMessage(e.getMessage());
            } catch (Exception e) {
                ui.showMessage("[ERROR] Something went wrong.");
            }

            cmd = ui.readCommand();
        }

        ui.showGoodbye();
        ui.close();
    }

    public static void main(String[] args) {
        new Blue("./data/blue.txt").run();
    }
}