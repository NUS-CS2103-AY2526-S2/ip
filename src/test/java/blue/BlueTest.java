package blue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BlueTest {
    private static final String TEST_FILE_PATH = "./data/test.txt";

    @AfterEach
    public void cleanup() throws IOException {
        Path path = Paths.get(TEST_FILE_PATH);
        Files.deleteIfExists(path);
    }

    @Test
    public void storage_addTasks_persistsCorrectly() throws BlueException, IOException {
        Storage storage = new Storage(TEST_FILE_PATH);
        TaskList tasks = new TaskList();
        
        tasks.add(new blue.task.Todo("borrow book"));
        tasks.add(new blue.task.Deadline("return book", "2026-02-02 1400"));
        storage.save(tasks.getTasks());

        ArrayList<blue.task.Task> loadedTasks = storage.load();
        assertEquals(2, loadedTasks.size());
        assertEquals("borrow book", loadedTasks.get(0).getDescription());
        assertEquals("return book", loadedTasks.get(1).getDescription());
    }

    @Test
    public void storage_markAndSave_persistsStatus() throws BlueException, IOException {
        Storage storage = new Storage(TEST_FILE_PATH);
        TaskList tasks = new TaskList();
        
        tasks.add(new blue.task.Todo("borrow book"));
        tasks.get(0).mark();
        storage.save(tasks.getTasks());

        ArrayList<blue.task.Task> loadedTasks = storage.load();
        assertEquals(1, loadedTasks.size());
        assertTrue(loadedTasks.get(0).isDone());
    }
}