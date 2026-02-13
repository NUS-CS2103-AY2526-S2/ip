package blue.command;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import blue.Storage;
import blue.TaskList;

public class HelpCommandTest {
    private static final String TEST_FILE_PATH = "./data/test.txt";

    @AfterEach
    public void cleanup() throws IOException {
        Files.deleteIfExists(Paths.get(TEST_FILE_PATH));
    }

    @Test
    public void execute_showsHelpMessage() {
        TaskList tasks = new TaskList();
        HelpCommand cmd = new HelpCommand();
        Storage storage = new Storage(TEST_FILE_PATH);
        String result = cmd.execute(tasks, storage);
        assertTrue(result.contains("Available commands"));
        assertTrue(result.contains("help"));
        assertTrue(result.contains("mark"));
        assertTrue(result.contains("e.g., mark 1 2 3"));
    }
}
