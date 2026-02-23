package shadebot;

import shadebot.parsers.DefaultParser;
import shadebot.storage.DefaultStorage;
import shadebot.tasks.TaskList;
import shadebot.ui.Ui;

/**
 * The main entry point for ShadeBot.
 * <p>
 * Initializes the {@link TaskList} from persistent storage and
 * starts the {@link Ui} for user interaction.
 */
public class Shade {
    private TaskList tasks;
    private boolean isExit;

    /**
     * Initialises ui and storage variables when chatbot starts.
     */
    public Shade() {
        this.tasks = new TaskList(DefaultStorage.getInstance().load());
        this.isExit = false;
    }

    public String getResponse(String inp) {
        assert inp != null;
        this.isExit = inp.equals("exit");
        try {
            return new DefaultParser().parse(inp.strip()).execute(tasks);
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public boolean isExit() {
        return this.isExit;
    }
}
