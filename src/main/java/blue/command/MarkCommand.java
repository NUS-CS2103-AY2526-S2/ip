package blue.command;

import blue.BlueException;
import blue.Storage;
import blue.TaskList;
import blue.Ui;
import blue.task.Task;

public class MarkCommand extends Command {
    private int index;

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
