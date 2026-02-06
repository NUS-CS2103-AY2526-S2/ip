package blue.command;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import blue.Storage;
import blue.TaskList;
import blue.task.Deadline;
import blue.task.Todo;

public class FindCommandTest {
    private static final String TEST_FILE_PATH = "./data/test.txt";

    @AfterEach
    public void cleanup() throws IOException {
        Files.deleteIfExists(Paths.get(TEST_FILE_PATH));
    }

    @Test
    public void execute_matchingKeyword_showsMatchingTasks() {
        TaskList tasks = new TaskList();
        tasks.add(new Todo("read book"));
        tasks.add(new Todo("buy groceries"));
        tasks.add(new Deadline("return book", "2024-12-31 2359"));
        FindCommand cmd = new FindCommand("book");
        Storage storage = new Storage(TEST_FILE_PATH);
        String result = cmd.execute(tasks, storage);
        assertTrue(result.contains("Here are the matching tasks:"));
        assertTrue(result.contains("read book"));
        assertFalse(result.contains("buy groceries"));
        assertTrue(result.contains("return book"));
    }
}
