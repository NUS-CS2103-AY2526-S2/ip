package iris;

import iris.command.ClearCommand;
import iris.command.Command;
import iris.command.DeadlineCommand;
import iris.command.DeleteCommand;
import iris.command.EventCommand;
import iris.command.ExitCommand;
import iris.command.FindCommand;
import iris.command.ListCommand;
import iris.command.MarkCommand;
import iris.command.RemindCommand;
import iris.command.ToDoCommand;
import iris.command.UnknownCommand;
import iris.command.UnmarkCommand;
import iris.exception.InvalidInputException;

/**
 * Parses raw user input into executable {@link Command} objects.
 */
public class Parser {
    private static final int COMMAND_PARTS = 2;
    private static final int DEADLINE_PARTS = 2;
    private static final int EVENT_PARTS = 3;
    private static final String DEADLINE_PREFIX = "by";
    private static final String EVENT_FROM_PREFIX = "from";
    private static final String EVENT_TO_PREFIX = "to";
    private static final String ARGUMENT_DELIMITER = "/";

    /**
     * Parses command input by the user.
     *
     * @param fullCommand Full command string.
     * @return Command to execute.
     * @throws InvalidInputException If an invalid input was provided.
     */
    public static Command parse(String fullCommand) throws InvalidInputException {
        String[] inputs = fullCommand.split(" ", COMMAND_PARTS);
        String command = inputs[0].toLowerCase();
        String input = inputs.length > 1 ? inputs[1] : "";

        return switch (command) {
        case "bye" -> new ExitCommand();
        case "list" -> new ListCommand();
        case "mark" -> new MarkCommand(parseIndex(input));
        case "unmark" -> new UnmarkCommand(parseIndex(input));
        case "todo" -> new ToDoCommand(parseDescription(input));
        case "deadline" -> parseDeadline(input);
        case "event" -> parseEvent(input);
        case "delete" -> new DeleteCommand(parseIndex(input));
        case "find" -> new FindCommand(parseDescription(input));
        case "remind" -> new RemindCommand();
        case "clear" -> new ClearCommand();
        default -> new UnknownCommand();
        };
    }

    private static int parseIndex(String input) throws InvalidInputException {
        try {
            return Integer.parseInt(input.strip());
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Please provide a valid index.");
        }
    }

    private static String parseDescription(String input) {
        return input.strip();
    }

    private static String parseArgument(String input, String prefix) throws InvalidInputException {
        if (!input.startsWith(prefix)) {
            switch (prefix) {
            case DEADLINE_PREFIX -> throw new InvalidInputException("Please provide a deadline using '/by'.");
            case EVENT_FROM_PREFIX -> throw new InvalidInputException("Please provide a start time using '/from'.");
            case EVENT_TO_PREFIX -> throw new InvalidInputException("Please provide an end time using '/to'.");
            default -> throw new InvalidInputException("Invalid argument prefix.");
            }
        }
        return input.substring(prefix.length()).strip();
    }

    private static DeadlineCommand parseDeadline(String input) throws InvalidInputException {
        String[] deadlineParts = input.split(ARGUMENT_DELIMITER, DEADLINE_PARTS);

        if (deadlineParts.length < DEADLINE_PARTS) {
            throw new InvalidInputException("(format) deadline <description> /by <deadline>");
        }

        String description = parseDescription(deadlineParts[0]);
        String by = parseArgument(deadlineParts[1], DEADLINE_PREFIX);

        return new DeadlineCommand(description, by);
    }

    private static EventCommand parseEvent(String input) throws InvalidInputException {
        String[] eventParts = input.split(ARGUMENT_DELIMITER, EVENT_PARTS);

        if (eventParts.length < EVENT_PARTS) {
            throw new InvalidInputException("(format) event <description> /from <start> /to <end>");
        }

        String description = parseDescription(eventParts[0]);
        String from = parseArgument(eventParts[1], EVENT_FROM_PREFIX);
        String to = parseArgument(eventParts[2], EVENT_TO_PREFIX);

        return new EventCommand(description, from, to);
    }
}
