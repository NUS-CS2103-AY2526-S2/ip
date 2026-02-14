package jarvis.command;
import java.io.IOException;
import java.util.ArrayList;

import jarvis.storage.TaskStorage;
import jarvis.task.Task;
import jarvis.ui.Ui;

/**
 * Command to unmark a task as done.
 */
public class UnmarkCommand extends Command {
    private final String arguments;

    public UnmarkCommand(String arguments) {
        this.arguments = arguments;
    }

    @Override
    public String execute(ArrayList<Task> tasks, Ui ui, TaskStorage storage) throws JarvisException {
        int index = parseIndex(arguments, "Please specify the task number to unmark.");
        if (index >= tasks.size()) {
            throw new JarvisException("Invalid task number.");
        }
        tasks.get(index).markAsNotDone();
        save(tasks, storage);
        return ui.showMessage("Task marked as not done.");
    }

    private int parseIndex(String arg, String emptyMessage) throws JarvisException {
        if (arg.isEmpty()) {
            throw new JarvisException(emptyMessage);
        }
        try {
            int index = Integer.parseInt(arg) - 1;
            if (index < 0) {
                throw new JarvisException("Invalid task number.");
            }
            return index;
        } catch (NumberFormatException e) {
            throw new JarvisException("Invalid task number.");
        }
    }

    private void save(ArrayList<Task> tasks, TaskStorage storage) throws JarvisException {
        try {
            storage.saveTasks(tasks);
        } catch (IOException e) {
            throw new JarvisException("Error saving tasks: " + e.getMessage());
        }
    }
}
