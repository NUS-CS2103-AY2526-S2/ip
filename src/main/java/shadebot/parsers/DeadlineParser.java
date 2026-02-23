package shadebot.parsers;

import shadebot.commands.Command;
import shadebot.commands.DeadlineCommand;

/**
 * Parser for {@link DeadlineCommand}.
 * <p>
 * Parses input strings of the form "description /by datetime" into a {@link DeadlineCommand}.
 */
public class DeadlineParser implements Parser {
    /**
     * Parses the input string into a {@link DeadlineCommand}.
     *
     * @param inp the user input string in the format "description /by datetime"
     * @return a {@link DeadlineCommand} representing the parsed task
     */
    @Override
    public Command parse(String inp) {
        assert inp != null;
        String[] args = inp.split(" /by ", 2);
        return new DeadlineCommand(args[0].strip(), Parser.parseDateTime(args[1].strip()));
    }
}
