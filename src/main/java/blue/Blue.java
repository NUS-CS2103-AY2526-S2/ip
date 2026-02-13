package blue;

import blue.command.Command;

/**
 * Represents the main Blue task management application.
 * Blue manages tasks through a graphical user interface.
 */
public class Blue {
    private TaskList tasks;
    private Storage storage;

    /**
     * Creates a new Blue application with the specified file path for data storage.
     *
     * @param filePath The path to the file where tasks will be saved and loaded from.
     */
    public Blue(String filePath) {
        assert filePath != null && !filePath.isEmpty() : "filePath should not be null or empty";
        storage = new Storage(filePath);
        try {
            tasks = new TaskList(storage.load());
        } catch (BlueException e) {
            tasks = new TaskList();
        }
    }

    public Blue() {
        this("./data/blue.txt");
    }

    /**
     * Returns the menu/welcome message with available commands.
     *
     * @return The menu string with list of commands.
     */
    public String getMenu() {
        return "Hello! I'm Blue\nWhat can I do for u?\n\n"
                + "Available commands:\n"
                + "  - list\n"
                + "  - todo <description>\n"
                + "  - deadline <description> /by <yyyy-MM-dd HHmm>\n"
                + "  - event <description> /from <yyyy-MM-dd HHmm> /to <yyyy-MM-dd HHmm>\n"
                + "  - mark <task number>\n"
                + "  - unmark <task number>\n"
                + "  - delete <task number>\n"
                + "  - find <keyword>\n"
                + "  - bye";
    }

    /**
     * Generates a response for the user's chat message.
     *
     * @param fullCommand The full command string from the user.
     * @return The response string to display to the user.
     */
    public String getResponse(String fullCommand) {
        assert fullCommand != null : "fullCommand should not be null";
        try {
            Command c = Parser.parse(fullCommand);
            return c.execute(tasks, storage);
        } catch (BlueException e) {
            return e.getMessage();
        } catch (Exception e) {
            return "[ERROR] Something went wrong.";
        }
    }
}
