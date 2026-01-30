package shadebot.storage;

import org.junit.jupiter.api.Test;
import shadebot.parsers.Parser;
import shadebot.tasks.DeadlineTask;
import shadebot.tasks.EventTask;
import shadebot.tasks.Task;
import shadebot.tasks.TodoTask;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class DefaultStorageTest {

    @Test
    void save() {
        ArrayList<Task> tasklist = new ArrayList<>(Arrays.asList(new TodoTask("test1"),
                new EventTask("test2",
                        Parser.parseDateTime("1/1/2026 1800"),
                        Parser.parseDateTime("1/1/2026 1700")),
                new DeadlineTask("test3", Parser.parseDateTime("1/1/2026 1700"))));
        DefaultStorage.getInstance("test.dat").save(tasklist);
        assertTrue(new File("test.dat").exists());
    }

    @Test
    void load() {
        ArrayList<Task> tasklist = new ArrayList<>(Arrays.asList(new TodoTask("test1"),
                new EventTask("test2",
                        Parser.parseDateTime("1/1/2026 1800"),
                        Parser.parseDateTime("1/1/2026 1700")),
                new DeadlineTask("test3", Parser.parseDateTime("1/1/2026 1700"))));
        Storage storage = DefaultStorage.getInstance("test.dat");
        storage.save(tasklist);

        ArrayList<Task> loaded = storage.load();
        assertArrayEquals(tasklist.toArray(), loaded.toArray());
    }
}