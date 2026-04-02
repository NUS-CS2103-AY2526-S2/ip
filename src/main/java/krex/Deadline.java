package krex;

/**
 * Represents a task that must be completed before a specific date.
 * A Deadline stores its due date as a {@link LocalDate} and displays
 * the date in its string representation.
 */

import java.time.LocalDate;

public class Deadline extends Task {
    private final LocalDate by;

    /**
     * Constructs a new Deadline task with the given description and due date.
     *
     * @param description Description of the deadline task.
     * @param by          Due date of the task.
     */
    public Deadline(String description, LocalDate by) {
        super(description);
        this.by = by;
    }

    /**
     * Returns the deadline date as a {@link LocalDate}.
     *
     * @return The due date of this deadline.
     */
    public LocalDate getBy() {
        return by;
    }

    /**
     * Returns the deadline date as an ISO-8601 string (yyyy-MM-dd).
     *
     * @return The due date in ISO format.
     */
    public String getByIso() {
        return by.toString();
    }

    /**
     * {@inheritDoc}
     * Includes the task type indicator [D] and the due date.
     */
    @Override
    public String toString() {
        return "[D]" + super.toString() + " (by: " + by + ")";
    }

}