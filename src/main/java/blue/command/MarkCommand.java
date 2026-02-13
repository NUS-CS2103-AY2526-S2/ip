package blue.command;

import blue.BlueException;
import blue.Storage;
import blue.TaskList;
import blue.task.Task;

/**
 * Represents a command to mark a task as done.
 */
public class MarkCommand extends Command {
    private final int[] indexes;

    /**
     * Creates a new MarkCommand to mark one or more tasks as done.
     *
     * @param indexes The indexes of the tasks to mark (0-based).
     */
    public MarkCommand(int[] indexes) {
        assert indexes != null && indexes.length > 0 : "indexes should not be null or empty";
        this.indexes = indexes;
    }

    @Override
    public String execute(TaskList tasks, Storage storage) throws BlueException {
        StringBuilder sb = new StringBuilder();
        sb.append(indexes.length == 1 ? "Nice! I've marked this task as done:"
                : "Nice! I've marked these tasks as done:");
        for (int index : indexes) {
            Task task = tasks.get(index);
            task.mark();
            sb.append("\n  ").append(task);
        }
        storage.save(tasks.getTasks());
        return sb.toString();
    }
}
