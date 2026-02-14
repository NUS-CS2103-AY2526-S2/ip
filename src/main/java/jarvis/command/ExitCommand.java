package jarvis.command;
import java.util.ArrayList;

import jarvis.storage.TaskStorage;
import jarvis.task.Task;
import jarvis.ui.Ui;

/**
 * Command to exit the application.
 */
public class ExitCommand extends Command {
    @Override
    public String execute(ArrayList<Task> tasks, Ui ui, TaskStorage storage) {
        return ui.showFarewell();
    }

    @Override
    public boolean isExit() {
        return true;
    }
}
