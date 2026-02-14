package jarvis.ui;

import java.util.ArrayList;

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
        StringBuilder builder = new StringBuilder("Here are your tasks:");
        for (int i = 0; i < tasks.size(); i++) {
            builder.append("\n").append(i + DISPLAY_INDEX_OFFSET).append(". ").append(tasks.get(i));
        }
        return builder.toString();
    }
}
