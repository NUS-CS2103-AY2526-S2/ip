package shadebot.tasks;

import java.time.LocalDateTime;

public class DeadlineTask extends Task {
    private final char TYPE = 'D';
    private final LocalDateTime by;

    public DeadlineTask(String task, LocalDateTime by) {
        super(task);
        this.by = by;
    }

    @Override
    public String toString() {
        return String.format("[%s]%s (by: %s)", this.TYPE, super.toString(), this.by.format(Task.DATE_TIME_FORMATTER));
    }
}
