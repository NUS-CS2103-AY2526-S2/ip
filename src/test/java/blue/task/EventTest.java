package blue.task;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class EventTest {
    @Test
    public void toString_unmarkedTask_correctFormat() {
        Event event = new Event("meeting", "2024-12-25 1400", "2024-12-25 1600");
        assertTrue(event.toString().startsWith("[E][ ] meeting (from:"));
    }

    @Test
    public void mark_unmarkedTask_marksAsDone() {
        Event event = new Event("meeting", "2024-12-25 1400", "2024-12-25 1600");
        event.mark();
        assertTrue(event.isDone());
        assertTrue(event.toString().startsWith("[E][X]"));
    }
}
