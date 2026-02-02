package shadebot.parsers;

import shadebot.commands.Command;
import shadebot.commands.DeleteCommand;
import shadebot.commands.FindCommand;
import shadebot.commands.ListCommand;
import shadebot.commands.MarkCommand;
import shadebot.commands.TodoCommand;
import shadebot.exceptions.InsufficientArgumentException;
import shadebot.exceptions.UnknownCommandException;

/**
 * Default implementation of the {@link Parser} interface.
 * <p>
 * Converts user input strings into corresponding {@link Command} objects.
 * Supports commands like {@code mark}, {@code unmark}, {@code list}, {@code todo},
 * {@code deadline}, {@code event}, and {@code delete}.
 */
public class DefaultParser implements Parser {

    /**
     * Parses the input string and returns the corresponding {@link Command}.
     *
     * @param inp the raw user input string
     * @return the {@link Command} corresponding to the input
     * @throws InsufficientArgumentException if required arguments are missing
     * @throws UnknownCommandException if the command is not recognized
     */
    @Override
    public Command parse(String inp) {
        String[] words = inp.strip().split(" ", 2);
        switch (words[0]) {
            case "mark":
            case "unmark":
                return new MarkCommand(this.getArg(words), words[0].equals("mark"));
            case "list":
                return new ListCommand();
            case "todo":
                return new TodoCommand(this.getArg(words));
            case "deadline":
                return new DeadlineParser().parse(this.getArg(words));
            case "event":
                return new EventParser().parse(this.getArg(words));
            case "delete":
                return new DeleteCommand(this.getArg(words));
            case "find":
                return new FindCommand(this.getArg(words));
        }
        throw new UnknownCommandException("OOPS!!! I'm sorry, but I don't know what that means :-(");
    }

    /**
     * Extracts the argument portion of a command input.
     *
     * @param inp the input split into words
     * @return the argument string (everything after the command keyword)
     * @throws InsufficientArgumentException if no argument is provided
     */
    private String getArg(String[] inp) {
        if (inp.length < 2) {
            throw new InsufficientArgumentException(String.format("Insufficient arguments provided for %s", inp[0]));
        }
        return inp[1];
    }
}
