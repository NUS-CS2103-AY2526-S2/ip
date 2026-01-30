package shadebot.commands;

import shadebot.parsers.Parser;
import shadebot.tasks.EventTask;
import shadebot.tasks.Task;
import shadebot.tasks.TaskList;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class EventCommand extends Command {
    private final LocalDateTime from;
    private final LocalDateTime to;

    public EventCommand(String task, LocalDateTime from, LocalDateTime to) {
        super(task);
        this.from = from;
        this.to = to;
    }

    @Override
    public String execute(TaskList tasks) {
        Task t = new EventTask(this.getArgs(), this.from, this.to);
        return super.add(tasks, t);
    }
}