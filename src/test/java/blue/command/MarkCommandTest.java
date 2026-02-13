package blue.command;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import blue.BlueException;
import blue.Storage;
import blue.TaskList;
import blue.task.Todo;

public class MarkCommandTest {
    private static final String TEST_FILE_PATH = "./data/test.txt";

    @AfterEach
    public void cleanup() throws IOException {
        Files.deleteIfExists(Paths.get(TEST_FILE_PATH));
    }

    @Test
    public void execute_validIndex_marksTask() throws BlueException {
        TaskList tasks = new TaskList();
        tasks.add(new Todo("test task"));
        MarkCommand cmd = new MarkCommand(new int[]{0});
        Storage storage = new Storage(TEST_FILE_PATH);
        cmd.execute(tasks, storage);
        assertTrue(tasks.get(0).isDone());
    }

    @Test
    public void execute_multipleIndices_marksAllTasks() throws BlueException {
        TaskList tasks = new TaskList();
        tasks.add(new Todo("test task 1"));
        tasks.add(new Todo("test task 2"));
        tasks.add(new Todo("test task 3"));
        MarkCommand cmd = new MarkCommand(new int[]{0, 2});
        Storage storage = new Storage(TEST_FILE_PATH);
        cmd.execute(tasks, storage);
        assertTrue(tasks.get(0).isDone());
        assertTrue(tasks.get(2).isDone());
    }
}
