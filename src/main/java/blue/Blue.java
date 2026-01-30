package blue;

import blue.command.Command;

/**
 * Project Blue
 */
public class Blue {
    private TaskList tasks;
    private Storage storage;
    private Ui ui;

    /**
     * Blue constructor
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
}