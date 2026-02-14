package jarvis.command;

import java.io.IOException;
import java.util.ArrayList;

import jarvis.storage.TaskStorage;
import jarvis.task.Event;
import jarvis.task.Task;
import jarvis.ui.Ui;

/**
 * Command to add an event task.
 */
public class EventCommand extends Command {
    private static final String FROM_TOKEN = " /from ";
    private static final String TO_TOKEN = " /to ";
    private static final int FROM_TOKEN_LENGTH = FROM_TOKEN.length();
    private static final int TO_TOKEN_LENGTH = TO_TOKEN.length();
    private final String arguments;

    public EventCommand(String arguments) {
        this.arguments = arguments;
    }

    @Override
    public String execute(ArrayList<Task> tasks, Ui ui, TaskStorage storage) throws JarvisException {
        if (arguments.isEmpty()) {
            throw new JarvisException("The description of an event cannot be empty.");
        }

        int fromIndex = arguments.indexOf(FROM_TOKEN);
        int toIndex = arguments.indexOf(TO_TOKEN);
        if (fromIndex < 0 || toIndex < 0 || toIndex <= fromIndex) {
            throw new JarvisException("Please specify an event using '/from' and '/to'.");
        }

        String description = arguments.substring(0, fromIndex).trim();
        String from = arguments.substring(fromIndex + FROM_TOKEN_LENGTH, toIndex).trim();
        String to = arguments.substring(toIndex + TO_TOKEN_LENGTH).trim();

        if (description.isEmpty() || from.isEmpty() || to.isEmpty()) {
            throw new JarvisException("Please specify an event using '/from' and '/to'.");
        }

        Event event = new Event(description, from, to);
        tasks.add(event);
        save(tasks, storage);
        return ui.showMessage("Added Event: " + description
            + " (from: " + event.getFromDisplay() + " to: " + event.getToDisplay() + ")");
    }

    private void save(ArrayList<Task> tasks, TaskStorage storage) throws JarvisException {
        try {
            storage.saveTasks(tasks);
        } catch (IOException e) {
            throw new JarvisException("Error saving tasks: " + e.getMessage());
        }
    }
}
