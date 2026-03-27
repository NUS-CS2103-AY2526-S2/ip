package blue.command;

import blue.Storage;
import blue.TaskList;

/**
 * Represents a command to display help information about available commands.
 */
public class HelpCommand extends Command {
    @Override
    public String execute(TaskList tasks, Storage storage) {
        return "Available Commands\n\n"
                + "- todo <desc>\n"
                + "- deadline <desc> /by <date>\n"
                + "- event <desc> /from <date> /to <date>\n"
                + "- list\n"
                + "- mark / unmark <numbers>\n"
                + "- delete <numbers>\n"
                + "- find <keyword>\n"
                + "- help\n"
                + "- bye\n\n"
                + "Date: yyyy-MM-dd HHmm\n"
                + "e.g.  2026-12-31 2359";
    }
}
