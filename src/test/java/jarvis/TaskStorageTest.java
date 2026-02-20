package jarvis;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;  

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jarvis.storage.TaskStorage;
import jarvis.task.Deadline;
import jarvis.task.Event;
import jarvis.task.Task;
import jarvis.task.ToDo;

public class TaskStorageTest {
    @Test 
    public void testStoreAndRetrieveData() {
        String testFilePath = "test_tasks.txt";
        ArrayList<Task> tasksToStore = new ArrayList<>();
        tasksToStore.add(new ToDo("Test ToDo", false));
        tasksToStore.add(new Deadline("Test Deadline", "2023-11-10T10:00", true));
        tasksToStore.add(new Event("Test Event", "2023-11-15T00:00", "2023-11-15T10:00", false));
        
        try {
            // Store tasks
            TaskStorage.writeTasksToFile(testFilePath, tasksToStore);
            
            // Retrieve tasks
            List<Task> retrievedTasks = TaskStorage.loadTasksFromFile(testFilePath);
            
            // Verify the stored and retrieved tasks are the same
            assertEquals(tasksToStore.size(), retrievedTasks.size());
            for (int i = 0; i < tasksToStore.size(); i++) {
                assertEquals(tasksToStore.get(i).toString(), retrievedTasks.get(i).toString());
            }
        } catch (IOException e) {
            fail("IOException occurred: " + e.getMessage());
        } finally {
            // Clean up test file
            File testFile = new File(testFilePath);
            if (testFile.exists()) {
                testFile.delete();
            }
        }
    }

    @Test
    public void testLoadFromNonExistentFile() {
        String nonExistentFilePath = "non_existent_file.txt";
        List<Task> tasks = TaskStorage.loadTasksFromFile(nonExistentFilePath);
        assertTrue(tasks.isEmpty(), "Expected empty task list for non-existent file");
        // Clean up created file
        File testFile = new File(nonExistentFilePath);
        if (testFile.exists()) {
            testFile.delete();
        }
    }   
}
