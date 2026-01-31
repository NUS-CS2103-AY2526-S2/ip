import java.beans.Transient;

public class TaskStorageTest {
    @Test 
    public void testStoreAndRetrieveData() {
        String testFilePath = "test_tasks.txt";
        ArrayList<Task> tasksToStore = new ArrayList<>();
        tasksToStore.add(new ToDo("Test ToDo", false));
        tasksToStore.add(new Deadline("Test Deadline", "2024-12-31", true));
        tasksToStore.add(new Event("Test Event", "2024-11-01", "2024-11-02", false));
        
        try {
            // Store tasks
            TaskStorage.writeTasksToFile(testFilePath, tasksToStore);
            
            // Retrieve tasks
            ArrayList<Task> retrievedTasks = TaskStorage.loadTasksFromFile(testFilePath);
            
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
        try {
            ArrayList<Task> tasks = TaskStorage.loadTasksFromFile(nonExistentFilePath);
            assertTrue(tasks.isEmpty(), "Expected empty task list for non-existent file");
        } catch (IOException e) {
            fail("IOException occurred: " + e.getMessage());
        }
    }   
}
