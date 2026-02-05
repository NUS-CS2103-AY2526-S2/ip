package blue;

import blue.command.Command;

/**
 * Represents the main Blue task management application.
 * Blue manages tasks through a command-line interface.
 */
public class Blue {
    private TaskList tasks;
    private Storage storage;
    private Ui ui;

    /**
     * Creates a new Blue application with the specified file path for data storage.
     *
     * @param filePath The path to the file where tasks will be saved and loaded from.
     */
    public Blue(String filePath) {
        ui = new Ui();
        storage = new Storage(filePath);
        try {
            tasks = new TaskList(storage.load());
        } catch (BlueException e) {
            ui.showMessage(e.getMessage());
            tasks = new TaskList();
        }
    }

    public Blue() {
        this("./data/blue.txt");
    }

    /**
     * Runs the main loop of the Blue application.
     * Continuously reads and executes commands until an exit command is received.
     */
    private void run() {
        ui.showWelcome();
        boolean isExit = false;
        while (!isExit) {
            try {
                String fullCommand = ui.readCommand();
                Command c = Parser.parse(fullCommand);
                c.execute(tasks, ui, storage);
                isExit = c.isExit();
            } catch (BlueException e) {
                ui.showMessage(e.getMessage());
            } catch (Exception e) {
                ui.showMessage("[ERROR] Something went wrong.");
            }
        }
        ui.close();
    }

    public static void main(String[] args) {
        new Blue("./data/blue.txt").run();
    }

    /**
     * Generates a response for the user's chat message.
     */
    public String getResponse(String input) {
        return "Blue heard: " + input;
    }
}
