package jarvis.command;

import java.io.IOException;
import java.util.ArrayList;

import jarvis.storage.TaskStorage;
import jarvis.task.Task;
import jarvis.task.ToDo;
import jarvis.ui.Ui;

/**
 * Command to add a todo task.
 */
public class TodoCommand extends Command {
    private final String description;

    public TodoCommand(String description) {
        this.description = description;
    }

    @Override
    public String execute(ArrayList<Task> tasks, Ui ui, TaskStorage storage) throws JarvisException {
        if (description.isEmpty()) {
            throw new JarvisException("The description of a todo cannot be empty.");
        }
        Task task = new ToDo(description);
        tasks.add(task);
        save(tasks, storage);
        return ui.showMessage("Added ToDo: " + description);
    }

    private void save(ArrayList<Task> tasks, TaskStorage storage) throws JarvisException {
        try {
            storage.saveTasks(tasks);
        } catch (IOException e) {
            throw new JarvisException("Error saving tasks: " + e.getMessage());
        }
    }
}
