package dave.commands;

import java.util.List;

import dave.data.Task;
import dave.data.Tasklist;
import dave.storage.DiskStore;
import dave.ui.Ui;

/**
 * Represents a command that lists tasks.
 *
 * @author JustATin555
 * @version 1.0
 */
public class ListCommand extends Command {
    @Override
    public void execute(Ui ui, DiskStore ds, Tasklist tl) {
        List<Task> tasks = tl.getTasks();

        if (tasks.isEmpty()) {
            ui.display("I don't remember any tasks");
            return;
        }

        ui.display("I can only remember these tasks:", tasks);
    }
}
