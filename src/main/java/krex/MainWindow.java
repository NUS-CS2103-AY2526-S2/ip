package krex;

/**
 * Builds and manages the main GUI window for the Krex chatbot.
 * Contains the dialog container, text input field, and send button.
 * Delegates command processing to the {@link Krex} instance.
 */

import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import krex.Krex;

public class MainWindow {

    private final Krex krex;
    private final VBox dialogContainer = new VBox(10);
    private final TextField userInput = new TextField();
    private final Button sendButton = new Button("Send");

    /**
     * Constructs a MainWindow backed by the given Krex instance.
     *
     * @param krex The Krex chatbot logic to use for processing commands.
     */
    public MainWindow(Krex krex) {
        this.krex = krex;
    }

    /**
     * Creates and returns the root UI node for the main window.
     * The layout consists of a scrollable dialog area and a bottom input bar.
     *
     * @return The root {@link Parent} node for the scene.
     */
    public Parent getRoot() {
        sendButton.setOnAction(e -> handleInput());

        HBox inputBox = new HBox(10, userInput, sendButton);

        ScrollPane scrollPane = new ScrollPane(dialogContainer);
        scrollPane.setFitToWidth(true);

        BorderPane root = new BorderPane();
        root.setCenter(scrollPane);
        root.setBottom(inputBox);

        dialogContainer.getChildren().add(new Label("Hello! I'm Krex. What can I do for you?"));

        return root;
    }

    private void handleInput() {
        String input = userInput.getText();

        // show user input
        dialogContainer.getChildren().add(new Label("You: " + input));

        // get bot response
        String response = krex.getResponse(input);
        dialogContainer.getChildren().add(new Label("Krex: " + response));

        // clear input field
        userInput.clear();

        // disable input after bye
        if (krex.isExit()) {
            userInput.setDisable(true);
            sendButton.setDisable(true);
        }
    }

}