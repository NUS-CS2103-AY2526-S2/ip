package blue.command;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import blue.BlueException;
import blue.Storage;
import blue.TaskList;
import blue.task.Todo;

public class DeleteCommandTest {
    private static final String TEST_FILE_PATH = "./data/test.txt";

    @AfterEach
    public void cleanup() throws IOException {
        Files.deleteIfExists(Paths.get(TEST_FILE_PATH));
    }

    @Test
    public void execute_validIndex_deletesTask() throws BlueException {
        TaskList tasks = new TaskList();
        tasks.add(new Todo("test task"));
        DeleteCommand cmd = new DeleteCommand(new int[]{0});
        Storage storage = new Storage(TEST_FILE_PATH);
        cmd.execute(tasks, storage);
        assertEquals(0, tasks.size());
    }

    @Test
    public void execute_multipleIndices_deletesAllTasks() throws BlueException {
        TaskList tasks = new TaskList();
        tasks.add(new Todo("test task 1"));
        tasks.add(new Todo("test task 2"));
        tasks.add(new Todo("test task 3"));
        tasks.add(new Todo("test task 4"));
        DeleteCommand cmd = new DeleteCommand(new int[]{1, 3});
        Storage storage = new Storage(TEST_FILE_PATH);
        cmd.execute(tasks, storage);
        assertEquals(2, tasks.size());
        assertEquals("test task 1", tasks.get(0).getDescription());
        assertEquals("test task 3", tasks.get(1).getDescription());
    }
}
