package jarvis.command;

import java.io.IOException;
import java.util.ArrayList;

import jarvis.storage.TaskStorage;
import jarvis.task.Deadline;
import jarvis.task.Task;
import jarvis.ui.Ui;

/**
 * Command to add a deadline task.
 */
public class DeadlineCommand extends Command {
    private static final String BY_SEPARATOR = " /by ";
    private static final int SPLIT_LIMIT = 2;
    private final String arguments;

    public DeadlineCommand(String arguments) {
        this.arguments = arguments;
    }

    @Override
    public String execute(ArrayList<Task> tasks, Ui ui, TaskStorage storage) throws JarvisException {
        if (arguments.isEmpty()) {
            throw new JarvisException("The description of a deadline cannot be empty.");
        }
        String[] parts = arguments.split(BY_SEPARATOR, SPLIT_LIMIT);
        if (parts.length < 2 || parts[0].trim().isEmpty() || parts[1].trim().isEmpty()) {
            throw new JarvisException("Please specify a deadline using '/by'.");
        }
        String description = parts[0].trim();
        String by = parts[1].trim();
        Deadline deadline = new Deadline(description, by);
        tasks.add(deadline);
        save(tasks, storage);
        return ui.showMessage("Added Deadline: " + description + " (by: " + deadline.getByDisplay() + ")");
    }

    private void save(ArrayList<Task> tasks, TaskStorage storage) throws JarvisException {
        try {
            storage.saveTasks(tasks);
        } catch (IOException e) {
            throw new JarvisException("Error saving tasks: " + e.getMessage());
        }
    }
}
