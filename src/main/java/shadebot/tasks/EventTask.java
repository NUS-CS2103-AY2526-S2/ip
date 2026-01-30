package shadebot.tasks;

import java.time.LocalDateTime;

public class EventTask extends Task {
    private final char TYPE = 'E';
    private final LocalDateTime from;
    private final LocalDateTime to;

    public EventTask(String task, LocalDateTime from, LocalDateTime to) {
        super(task);
        this.from = from;
        this.to = to;
    }

    @Override
    public String toString() {
        return String.format("[%s]%s (from: %s to: %s)", this.TYPE, super.toString(),
                this.from.format(Task.DATE_TIME_FORMATTER), this.to.format(Task.DATE_TIME_FORMATTER));
    }
}
