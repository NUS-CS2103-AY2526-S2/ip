package blue.command;

import blue.BlueException;
import blue.Storage;
import blue.TaskList;
import blue.task.Task;

/**
 * Represents a command to delete a task from the task list.
 */
public class DeleteCommand extends Command {
    private final int index;

    /**
     * Creates a new DeleteCommand to delete the task at the specified index.
     *
     * @param index The index of the task to delete (0-based).
     */
    public DeleteCommand(int index) {
        assert index >= 0 : "index should be non-negative";
        this.index = index;
    }

    @Override
    public String execute(TaskList tasks, Storage storage) throws BlueException {
        Task removed = tasks.remove(index);
        storage.save(tasks.getTasks());
        return "Noted. I've removed this task:\n  " + removed
                + "\nNow you have " + tasks.size() + " tasks in the list.";
    }
}
