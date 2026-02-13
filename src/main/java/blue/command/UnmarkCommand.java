package blue.command;

import blue.BlueException;
import blue.Storage;
import blue.TaskList;
import blue.task.Task;

/**
 * Represents a command to mark a task as not done.
 */
public class UnmarkCommand extends Command {
    private final int index;

    /**
     * Creates a new UnmarkCommand to mark the task at the specified index as not done.
     *
     * @param index The index of the task to unmark (0-based).
     */
    public UnmarkCommand(int index) {
        assert index >= 0 : "index should be non-negative";
        this.index = index;
    }

    @Override
    public String execute(TaskList tasks, Storage storage) throws BlueException {
        Task task = tasks.get(index);
        task.unmark();
        storage.save(tasks.getTasks());
        return "OK, I've marked this task as not done yet:\n  " + task;
    }
}
