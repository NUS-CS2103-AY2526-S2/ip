package jarvis;

import java.io.IOException;
import java.util.ArrayList;

import jarvis.command.Command;
import jarvis.command.JarvisException;
import jarvis.parser.Parser;
import jarvis.storage.TaskStorage;
import jarvis.task.Task;
import jarvis.ui.Ui;

public class Jarvis {

    private final ArrayList<Task> tasks;
    private final Ui ui;
    private final TaskStorage storage;

    /** Initializes the Jarvis application by setting up UI, storage, and loading tasks.
     * @throws IOException if there is an error loading tasks from storage.
     */
    public Jarvis() throws IOException {
        this.ui = new Ui();
        this.storage = new TaskStorage(TaskStorage.FILE_PATH);
        this.tasks = storage.loadTasks();
    }

    /** Runs the main loop of the Jarvis application, 
     * processing user commands until exit. */
    public void run() {
        ui.showWelcome();
        boolean isExit = false;
        while (!isExit) {
            try {
                String fullCommand = ui.readCommand();
                ui.showLine();
                Command c = Parser.parse(fullCommand);
                c.execute(tasks, ui, storage);
                isExit = c.isExit();
            } catch (JarvisException e) {
                ui.showError(e.getMessage());
            } finally {
                ui.showLine();
            }
        }
    }

    /** The main entry point of the Jarvis application.
     * @param args Command-line arguments (not used).
     * @throws IOException if there is an error during initialization.
     */
    public static void main(String[] args) throws IOException {
        Jarvis jarvis = new Jarvis();
        jarvis.run();
    }
}
