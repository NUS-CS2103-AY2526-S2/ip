package gui;

import blue.Blue;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

/**
 * Controller for the main GUI.
 */
public class MainWindow extends AnchorPane {
    @FXML
    private ScrollPane scrollPane;
    @FXML
    private VBox dialogContainer;
    @FXML
    private TextField userInput;
    @FXML
    private Button sendButton;

    private Blue blue;

    private final Image userImage = new Image(this.getClass().getResourceAsStream("/image/user.png"));
    private final Image blueImage = new Image(this.getClass().getResourceAsStream("/image/blue.png"));

    @FXML
    public void initialize() {
        scrollPane.vvalueProperty().bind(dialogContainer.heightProperty());
    }

    /** Injects the Blue instance and shows welcome message */
    public void setBlue(Blue d) {
        blue = d;
        // Show welcome message when Blue is injected
        dialogContainer.getChildren().add(
                DialogBox.getBlueDialog(blue.getMenu(), blueImage)
        );
    }

    /**
     * Creates two dialog boxes, one echoing user input and the other containing Blue's reply and then appends them to
     * the dialog container. Clears the user input after processing.
     */
    @FXML
    private void handleUserInput() {
        String input = userInput.getText();
        String response = blue.getResponse(input);
        dialogContainer.getChildren().addAll(
                DialogBox.getUserDialog(input, userImage),
                DialogBox.getBlueDialog(response, blueImage)
        );
        userInput.clear();
        
        // Check if user entered bye command to close the window
        if (input.trim().equalsIgnoreCase("bye")) {
            // Close the window after a short delay to show the goodbye message
            new Thread(() -> {
                try {
                    Thread.sleep(2000); // 2 second delay
                    Platform.runLater(() -> Platform.exit());
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }).start();
        }
    }
}
