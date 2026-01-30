import java.util.ArrayList;

/**
 * Project Blue
 */
public class Blue {
    private TaskList tasks;
    private Storage storage;
    private Ui ui;

    /**
     * Blue constructor
     */
    public Blue(String filePath) {
        ui = new Ui();
        storage = new Storage(filePath);
        try {
            tasks = new TaskList(storage.load());
        } catch (BlueException e) {
            ui.showMessage(e.getMessage());
            tasks = new TaskList();
        }
    }

    private void saveTasks() {
        try {
            storage.save(tasks.getTasks());
        } catch (BlueException e) {
            ui.showMessage(e.getMessage());
        }
    }

    private void run() {
        ui.showWelcome();
        String cmd = ui.readCommand();

        while (!cmd.equalsIgnoreCase("bye")) {
            try {
                String[] cmdb = Parser.parseCommand(cmd);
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
                    String[] descBy = Parser.parseDeadline(rest);
                    Deadline dl = new Deadline(descBy[0], descBy[1]);
                    tasks.add(dl);
                    ui.showTaskAdded(dl, tasks.size());
                    saveTasks();
                    break;
                case "event":
                    String[] descFromTo = Parser.parseEvent(rest);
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