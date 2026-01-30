package shadebot.commands;

import shadebot.tasks.DeadlineTask;
import shadebot.tasks.Task;
import shadebot.tasks.TaskList;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class DeadlineCommand extends Command {
    private final LocalDateTime by;

    public DeadlineCommand(String task, LocalDateTime by) {
        super(task);
        this.by = by;
    }

    @Override
    public String execute(TaskList tasks) {
        Task t = new DeadlineTask(this.getArgs(), this.by);
        return super.add(tasks, t);
    }
}
