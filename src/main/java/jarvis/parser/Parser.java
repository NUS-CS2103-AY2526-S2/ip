package jarvis.parser;

import jarvis.command.Command;
import jarvis.command.DeadlineCommand;
import jarvis.command.DeleteCommand;
import jarvis.command.EventCommand;
import jarvis.command.ExitCommand;
import jarvis.command.JarvisException;
import jarvis.command.ListCommand;
import jarvis.command.MarkCommand;
import jarvis.command.TodoCommand;
import jarvis.command.UnmarkCommand;

public class Parser {
    private static final int COMMAND_SPLIT_LIMIT = 2;
    /**
     * Parses the user input and returns the corresponding Command object.
     *
     * @param fullCommand The full user input command as a String.
     * @return The Command object corresponding to the user input.
     * @throws JarvisException If the command is invalid or cannot be parsed.
     */
    public static Command parse(String fullCommand) throws JarvisException {
        if (fullCommand == null || fullCommand.trim().isEmpty()) {
            throw new JarvisException("Empty command.");
        }

        String trimmed = fullCommand.trim();
        String[] parts = trimmed.split(" ", COMMAND_SPLIT_LIMIT);
        String commandWord = parts[0];
        String arguments = parts.length > 1 ? parts[1].trim() : "";

        return switch (commandWord) {
            case "todo" -> new TodoCommand(arguments);
            case "deadline" -> new DeadlineCommand(arguments);
            case "event" -> new EventCommand(arguments);
            case "list" -> new ListCommand();
            case "mark" -> new MarkCommand(arguments);
            case "unmark" -> new UnmarkCommand(arguments);
            case "delete" -> new DeleteCommand(arguments);
            case "bye" -> new ExitCommand();
            default -> throw new JarvisException("Invalid command");
        };
    }
}
