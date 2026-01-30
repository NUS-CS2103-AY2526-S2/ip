package blue.command;

import blue.BlueException;
import blue.Storage;
import blue.TaskList;
import blue.Ui;
import blue.task.Deadline;

public class DeadlineCommand extends Command {
    private String description;
    private String by;

    public DeadlineCommand(String description, String by) {
        this.description = description;
        this.by = by;
    }

    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) throws BlueException {
        Deadline deadline = new Deadline(description, by);
        tasks.add(deadline);
        ui.showTaskAdded(deadline, tasks.size());
        storage.save(tasks.getTasks());
    }
}
