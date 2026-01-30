package blue.task;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class DeadlineTest {
    @Test
    public void toString_unmarkedTask_correctFormat() {
        Deadline deadline = new Deadline("submit report", "2024-12-31 2359");
        assertTrue(deadline.toString().startsWith("[D][ ] submit report (by:"));
    }

    @Test
    public void mark_unmarkedTask_marksAsDone() {
        Deadline deadline = new Deadline("submit report", "2024-12-31 2359");
        deadline.mark();
        assertTrue(deadline.isDone());
        assertTrue(deadline.toString().startsWith("[D][X]"));
    }
}
