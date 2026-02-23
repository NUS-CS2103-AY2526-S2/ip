package shadebot.parsers;

import shadebot.commands.Command;
import shadebot.commands.EventCommand;

/**
 * Parser for {@link EventCommand}.
 * <p>
 * Parses input strings of the form "description /from start_datetime /to end_datetime"
 * into an {@link EventCommand}.
 */
public class EventParser implements Parser {
    /**
     * Parses the input string into an {@link EventCommand}.
     *
     * @param inp the user input string in the format
     *            "description /from start_datetime /to end_datetime"
     * @return an {@link EventCommand} representing the parsed event task
     * @throws ArrayIndexOutOfBoundsException if the "/from" or "/to" delimiters are missing
     * @throws RuntimeException if the datetime formats are invalid (via {@link Parser#parseDateTime})
     */
    @Override
    public Command parse(String inp) {
        assert inp != null;
        String[] args = inp.split(" /from ", 2);
        String task = args[0].strip();
        args = args[1].split(" /to ");
        String from = args[0].strip();
        String to = args[1].strip();
        return new EventCommand(task, Parser.parseDateTime(from), Parser.parseDateTime(to));
    }
}
