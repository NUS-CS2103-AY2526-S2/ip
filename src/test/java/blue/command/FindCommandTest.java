package blue.command;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import blue.Storage;
import blue.TaskList;
import blue.Ui;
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
        Ui ui = new Ui();
        Storage storage = new Storage(TEST_FILE_PATH);
        
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        
        cmd.execute(tasks, ui, storage);
        
        String output = outContent.toString();
        assertTrue(output.contains("Here are the matching tasks:"));
        assertTrue(output.contains("read book"));
        assertFalse(output.contains("buy groceries"));
        assertTrue(output.contains("return book"));
        
        System.setOut(System.out);
    }
}
