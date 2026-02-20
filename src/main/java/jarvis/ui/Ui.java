package jarvis.ui;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import jarvis.task.Task;

public class Ui {
    public String showWelcome() {
        return "Welcome to Jarvis! How can I assist you today?";
    }

    public String showFarewell() {
        return "Goodbye! Have a great day!";
    }

    public String showError(String message) {
        String safeMessage = (message == null || message.isBlank())
                ? "Unexpected error. Please try again."
                : message;
        return "Error: " + safeMessage;
    }

    public String showMessage(String message) {
        return message;
    }

    public String showTaskList(List<Task> tasks) {
        String taskLines = IntStream.range(0, tasks.size())
                .mapToObj(i -> (i + 1) + ". " + tasks.get(i))
                .collect(Collectors.joining("\n"));
        return taskLines.isEmpty()
                ? "Here are your tasks:"
                : "Here are your tasks:\n" + taskLines;
    }
}
