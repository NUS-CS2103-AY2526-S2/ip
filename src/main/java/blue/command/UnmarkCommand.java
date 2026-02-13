package blue.command;

import blue.BlueException;
import blue.Storage;
import blue.TaskList;
import blue.task.Task;

/**
 * Represents a command to mark a task as not done.
 */
public class UnmarkCommand extends Command {
    private final int[] indexes;

    /**
     * Creates a new UnmarkCommand to mark one or more tasks as not done.
     *
     * @param indexes The indexes of the tasks to unmark (0-based).
     */
    public UnmarkCommand(int[] indexes) {
        assert indexes != null && indexes.length > 0 : "indexes should not be null or empty";
        this.indexes = indexes;
    }

    @Override
    public String execute(TaskList tasks, Storage storage) throws BlueException {
        StringBuilder sb = new StringBuilder();
        sb.append(indexes.length == 1 ? "OK, I've marked this task as not done yet:"
                : "OK, I've marked these tasks as not done yet:");
        for (int index : indexes) {
            Task task = tasks.get(index);
            task.unmark();
            sb.append("\n  ").append(task);
        }
        storage.save(tasks.getTasks());
        return sb.toString();
    }
}
