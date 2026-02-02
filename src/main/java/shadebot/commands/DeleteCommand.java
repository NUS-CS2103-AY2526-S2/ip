package shadebot.commands;

import shadebot.tasks.TaskList;

public class DeleteCommand extends Command {
    public DeleteCommand(String args) {
        super(args);
    }

    @Override
    public String execute(TaskList tasks) {
        int idx = Integer.parseInt(this.getArgs()) - 1;
        return "Noted. I've removed this task:\n" +
                "  " + tasks.remove(idx) + "\n" +
                "Now you have " + tasks.size() + " tasks in the list.";
    }
}