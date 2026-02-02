package shadebot.commands;

import java.util.concurrent.atomic.AtomicInteger;
import shadebot.tasks.Task;
import shadebot.tasks.TaskList;

public class FindCommand extends Command {
    public FindCommand(String args) {
        super(args);
    }

    @Override
    public String execute(TaskList tasks) {
        AtomicInteger i = new AtomicInteger(1);
        return "Here are the matching tasks in your list:" +
                tasks.find(this.getArgs()).stream().map(Task::toString)
                        .reduce("", (x, y) -> x + "\n" + i.getAndIncrement() + ". " + y);
    }
}
