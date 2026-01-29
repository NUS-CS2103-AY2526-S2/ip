package shadebot.commands;

import shadebot.tasks.Task;
import shadebot.tasks.TaskList;

import java.util.ArrayList;

public class ListCommand extends Command {
    public ListCommand() {
        super("");
    }

    @Override
    public String execute(TaskList tasks) {
        return tasks.list();
    }
}
