package shadebot.commands;

import shadebot.tasks.TaskList;

public class ListCommand extends Command {
    public ListCommand() {
        super("");
    }

    @Override
    public String execute(TaskList tasks) {
        return tasks.list();
    }
}
