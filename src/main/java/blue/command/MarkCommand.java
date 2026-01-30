package blue.command;

import blue.BlueException;
import blue.Storage;
import blue.TaskList;
import blue.Ui;
import blue.task.Task;

/**
 * Represents a command to mark a task as done.
 */
public class MarkCommand extends Command {
    private int index;

    /**
     * Creates a new MarkCommand to mark the task at the specified index as done.
     *
     * @param index The index of the task to mark (0-based).
     */
    public MarkCommand(int index) {
        this.index = index;
    }

    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) throws BlueException {
        Task task = tasks.get(index);
        task.mark();
        ui.showTaskMarked(task);
        storage.save(tasks.getTasks());
    }
}
