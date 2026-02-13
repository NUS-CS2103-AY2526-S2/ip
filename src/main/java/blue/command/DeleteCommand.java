package blue.command;

import java.util.Arrays;

import blue.BlueException;
import blue.Storage;
import blue.TaskList;
import blue.task.Task;

/**
 * Represents a command to delete a task from the task list.
 */
public class DeleteCommand extends Command {
    private final int[] indexes;

    /**
     * Creates a new DeleteCommand to delete one or more tasks.
     *
     * @param indexes The indexes of the tasks to delete (0-based).
     */
    public DeleteCommand(int[] indexes) {
        assert indexes != null && indexes.length > 0 : "indexes should not be null or empty";
        this.indexes = indexes;
    }

    @Override
    public String execute(TaskList tasks, Storage storage) throws BlueException {
        StringBuilder sb = new StringBuilder();
        sb.append(indexes.length == 1 ? "Noted. I've removed this task:"
                : "Noted. I've removed these tasks:");
        Arrays.sort(indexes);
        for (int i = indexes.length - 1; i >= 0; i--) {
            Task removed = tasks.remove(indexes[i]);
            sb.insert(sb.indexOf(":") + 1, "\n  " + removed);
        }
        storage.save(tasks.getTasks());
        sb.append("\nNow you have ").append(tasks.size()).append(" tasks in the list.");
        return sb.toString();
    }
}
