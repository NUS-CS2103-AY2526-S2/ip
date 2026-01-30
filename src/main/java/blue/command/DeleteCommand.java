package blue.command;

import blue.BlueException;
import blue.Storage;
import blue.TaskList;
import blue.Ui;
import blue.task.Task;

/**
 * Represents a command to delete a task from the task list.
 */
public class DeleteCommand extends Command {
    private int index;

    /**
     * Creates a new DeleteCommand to delete the task at the specified index.
     *
     * @param index The index of the task to delete (0-based).
     */
    public DeleteCommand(int index) {
        this.index = index;
    }

    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) throws BlueException {
        Task removed = tasks.remove(index);
        ui.showTaskDeleted(removed, tasks.size());
        storage.save(tasks.getTasks());
    }
}
