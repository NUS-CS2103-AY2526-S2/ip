package shadebot.commands;

import shadebot.tasks.Task;
import shadebot.tasks.TaskList;

import java.util.ArrayList;

public class MarkCommand extends Command {
    private final boolean isMark;
    public MarkCommand(String args, boolean isMark) {
        super(args);
        this.isMark = isMark;
    }

    @Override
    public String execute(TaskList tasks) {
        int idx = Integer.parseInt(this.getArgs());
        return (this.isMark
                ? "Nice! I've marked this task as done:"
                : "OK, I've marked this task as not done yet:")
                + "\n  " + tasks.mark(idx - 1, this.isMark);
    }
}
