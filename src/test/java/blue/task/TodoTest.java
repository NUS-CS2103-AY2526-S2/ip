package blue.task;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class TodoTest {
    @Test
    public void toString_unmarkedTask_correctFormat() {
        Todo todo = new Todo("read book");
        assertEquals("[T][ ] read book", todo.toString());
    }

    @Test
    public void mark_unmarkedTask_marksAsDone() {
        Todo todo = new Todo("read book");
        todo.mark();
        assertTrue(todo.isDone());
        assertEquals("[T][X] read book", todo.toString());
    }
}
