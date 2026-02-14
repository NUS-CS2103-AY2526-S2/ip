package jarvis.command;
import java.util.ArrayList;

import jarvis.storage.TaskStorage;
import jarvis.task.Task;
import jarvis.ui.Ui;

/**
 * Command to list all tasks.
 */
public class ListCommand extends Command {
    @Override
    public String execute(ArrayList<Task> tasks, Ui ui, TaskStorage storage) {
        return ui.showTaskList(tasks);
    }
}
