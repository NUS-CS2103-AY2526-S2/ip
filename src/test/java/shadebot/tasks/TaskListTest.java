package shadebot.tasks;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import shadebot.parsers.Parser;

import java.util.ArrayList;
import java.util.Arrays;


class TaskListTest {

    @Test
    void add() {
        TaskList list = new TaskList();
        list.add(new TodoTask("test1"));
        list.add(new EventTask("test2",
                Parser.parseDateTime("1/1/2026 1800"),
                Parser.parseDateTime("1/1/2026 1700")));
        list.add(new DeadlineTask("test3", Parser.parseDateTime("1/1/2026 1700")));

        assertEquals(3, list.size());
    }

    @Test
    void size() {
        ArrayList<Task> tasklist = new ArrayList<>(Arrays.asList(new TodoTask("test1"),
                new EventTask("test2",
                    Parser.parseDateTime("1/1/2026 1800"),
                    Parser.parseDateTime("1/1/2026 1700")),
                new DeadlineTask("test3", Parser.parseDateTime("1/1/2026 1700"))));
        TaskList list = new TaskList(tasklist);
        assertEquals(tasklist.size(), list.size());

    }
}