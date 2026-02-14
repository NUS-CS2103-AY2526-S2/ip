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
    private boolean shouldExit;

    /** Initializes the Jarvis application by setting up UI, storage, and loading tasks.
     * @throws IOException if there is an error loading tasks from storage.
     */
    public Jarvis() throws IOException {
        this(TaskStorage.FILE_PATH);
    }

    /** Initializes Jarvis with a specific data file path. */
    public Jarvis(String filePath) throws IOException {
        this.ui = new Ui();
        this.storage = new TaskStorage(filePath);
        this.tasks = storage.loadTasks();
        this.shouldExit = false;
    }

    /** Returns the welcome message for first render in the GUI. */
    public String getWelcomeMessage() {
        return ui.showWelcome();
    }

    /** Processes user input and returns Jarvis's response for the GUI. */
    public String getResponse(String input) {
        try {
            Command command = Parser.parse(input);
            String response = command.execute(tasks, ui, storage);
            shouldExit = command.isExit();
            return response;
        } catch (JarvisException e) {
            return ui.showError(e.getMessage());
        }
    }

    public boolean shouldExit() {
        return shouldExit;
    }
}
