package krex;

/**
 * Main application logic for the Krex chatbot.
 * Manages the task list, storage, and command processing loop.
 * This class is used by both the GUI ({@link MainWindow}) and CLI ({@link KrexCli}) entry points.
 */

import java.util.ArrayList;

public class Krex {
    private static final String SAVE_PATH = "data/krex.txt";

    private final Storage storage;
    private final TaskList taskList;
    private boolean isExit = false;

    /**
     * Constructs a Krex instance using the default save file path.
     */
    public Krex() {
        this(SAVE_PATH);
    }

    /**
     * Constructs a Krex instance that loads and saves tasks from the given file path.
     *
     * @param filePath Relative path to the task data file.
     */
    public Krex(String filePath) {
        storage = new Storage(filePath);

        TaskList loadedTasks;
        try {
            ArrayList<Task> loaded = storage.load();
            loadedTasks = new TaskList(loaded);
        } catch (KrexException e) {
            loadedTasks = new TaskList();
        }
        taskList = loadedTasks;
    }

    /**
     * Returns whether the user has issued an exit command.
     *
     * @return {@code true} if the user has typed "bye"; {@code false} otherwise.
     */
    public boolean isExit() {
        return isExit;
    }

    /**
     * Processes a single line of user input and returns the chatbot's response.
     * The response may indicate success, an error message, or a formatted task list.
     *
     * @param input Raw user input string.
     * @return The response string to be displayed to the user.
     */
    public String getResponse(String input) {
        String trimmed = input == null ? "" : input.trim();

        try {
            Command cmd = Parser.parse(trimmed);

            switch (cmd.type) {
            case BYE:
                isExit = true;
                storage.save(taskList.getTasks());
                return "Bye. Hope to see you again soon!";

            case LIST:
                return taskList.formatList();

            case TODO:
            case DEADLINE:
            case EVENT:
                taskList.add(cmd.task);
                storage.save(taskList.getTasks());
                return "Got it. I've added this task:\n  " + cmd.task
                        + "\nNow you have " + taskList.size() + " tasks in the list.";

            case MARK: {
                Task t = taskList.get(cmd.index);
                t.markDone();
                storage.save(taskList.getTasks());
                return "Nice! I've marked this task as done:\n  " + t;
            }

            case UNMARK: {
                Task t = taskList.get(cmd.index);
                t.markUndone(); // was unmarkDone()
                storage.save(taskList.getTasks());
                return "OK, I've marked this task as not done yet:\n  " + t;
            }

            case DELETE: {
                Task removed = taskList.delete(cmd.index);
                storage.save(taskList.getTasks());
                return "Noted. I've removed this task:\n  " + removed
                        + "\nNow you have " + taskList.size() + " tasks in the list.";
            }

            case FIND:
                return taskList.formatFind(cmd.keyword);

            default:
                throw new KrexException("OOPS!!! I'm sorry, but I don't know what that means :-(");
            }

        } catch (KrexException e) {
            return e.getMessage();
        }
    }
}