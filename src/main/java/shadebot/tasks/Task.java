package shadebot.tasks;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * shadebot.Task class file
 */
public abstract class Task implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    protected static final DateTimeFormatter
            DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("MMM d yyyy h:mma", Locale.ENGLISH);

    private final String task;
    private boolean isDone;

    public Task(String task) {
        this(task, false);
    }

    public Task(String task, boolean isDone) {
        this.task = task;
        this.isDone = isDone;
    }

    public void mark(boolean isDone) {
        this.isDone = isDone;
    }

    public boolean containsKeyword(String keyword) {
        return this.task.contains(keyword);
    }

    @Override
    public String toString() {
        return String.format("[%s] %s", this.isDone ? "X" : " ", this.task);
    }

    public boolean equals(Object o) {
        return this.toString().equals(o.toString());
    };
}
