package blue.command;

import blue.BlueException;
import blue.Storage;
import blue.TaskList;
import blue.task.Task;

/**
 * Represents a command to mark a task as done.
 */
public class MarkCommand extends Command {
    private final int index;

    /**
     * Creates a new MarkCommand to mark the task at the specified index as done.
     *
     * @param index The index of the task to mark (0-based).
     */
    public MarkCommand(int index) {
        assert index >= 0 : "index should be non-negative";
        this.index = index;
    }

    @Override
    public String execute(TaskList tasks, Storage storage) throws BlueException {
        Task task = tasks.get(index);
        task.mark();
        storage.save(tasks.getTasks());
        return "Nice! I've marked this task as done:\n  " + task;
    }
}
