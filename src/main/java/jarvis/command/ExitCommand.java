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
    public void execute(ArrayList<Task> tasks, Ui ui, TaskStorage storage) {
        ui.showFarewell();
        ui.close();
    }

    @Override
    public boolean isExit() {
        return true;
    }
}
