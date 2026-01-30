package blue.command;

import blue.BlueException;
import blue.Storage;
import blue.TaskList;
import blue.Ui;
import blue.task.Task;

/**
 * Represents a command to mark a task as not done.
 */
public class UnmarkCommand extends Command {
    private int index;

    /**
     * Creates a new UnmarkCommand to mark the task at the specified index as not done.
     *
     * @param index The index of the task to unmark (0-based).
     */
    public UnmarkCommand(int index) {
        this.index = index;
    }

    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) throws BlueException {
        Task task = tasks.get(index);
        task.unmark();
        ui.showTaskUnmarked(task);
        storage.save(tasks.getTasks());
    }
}
