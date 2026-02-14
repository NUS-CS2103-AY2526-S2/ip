package jarvis.ui;

import java.util.ArrayList;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import jarvis.task.Task;

public class Ui {
    private static final int DISPLAY_INDEX_OFFSET = 1;
    public String showWelcome() {
        return "Welcome to Jarvis! How can I assist you today?";
    }

    public String showFarewell() {
        return "Goodbye! Have a great day!";
    }

    public String showError(String message) {
        return "Error: " + message;
    }

    public String showMessage(String message) {
        return message;
    }

    public String showTaskList(ArrayList<Task> tasks) {
        String taskLines = IntStream.range(0, tasks.size())
                .mapToObj(i -> (i + 1) + ". " + tasks.get(i))
                .collect(Collectors.joining("\n"));
        return taskLines.isEmpty()
                ? "Here are your tasks:"
                : "Here are your tasks:\n" + taskLines;
    }
}
