package jarvis.command;
import java.io.IOException;
import java.util.ArrayList;

import jarvis.storage.TaskStorage;
import jarvis.task.Task;
import jarvis.ui.Ui;

/**
 * Command to add a deadline task.
 */
public class DeleteCommand extends Command {
    private static final int USER_INDEX_OFFSET = 1;
    private static final int MIN_INDEX = 0;
    private final String arguments;

    public DeleteCommand(String arguments) {
        this.arguments = arguments;
    }

    @Override
    public String execute(ArrayList<Task> tasks, Ui ui, TaskStorage storage) throws JarvisException {
        int index = parseIndex(arguments, "Please specify the task number to delete.");
        if (index >= tasks.size()) {
            throw new JarvisException("Invalid task number.");
        }
        Task removedTask = tasks.remove(index);
        save(tasks, storage);
        return ui.showMessage("Deleted task: " + removedTask);
    }

    private int parseIndex(String arg, String emptyMessage) throws JarvisException {
        if (arg.isEmpty()) {
            throw new JarvisException(emptyMessage);
        }
        try {
            int index = Integer.parseInt(arg) - USER_INDEX_OFFSET;
            if (index < MIN_INDEX) {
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
