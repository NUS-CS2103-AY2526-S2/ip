package jarvis.command;

import java.util.List;

import jarvis.storage.TaskStorage;
import jarvis.task.Task;
import jarvis.ui.Ui;

/**
 * Abstract class representing a command.
 */
public abstract class Command {
    public abstract String execute(List<Task> tasks, Ui ui, TaskStorage storage) throws JarvisException;

    public boolean isExit() {
        return false;
    }
}
