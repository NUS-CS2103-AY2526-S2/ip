package gui;

import blue.Blue;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.VBox;

/**
 * Controller for the main GUI.
 */
public class MainWindow extends AnchorPane {
    @FXML
    private AnchorPane mainPane;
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

    /**
     * Initialises the main window by binding scroll behaviour,
     * dialog container width, and applying the background image.
     */
    @FXML
    public void initialize() {
        scrollPane.vvalueProperty().bind(dialogContainer.heightProperty());
        dialogContainer.prefWidthProperty().bind(scrollPane.widthProperty());

        Image bgImage = new Image(this.getClass().getResourceAsStream("/image/background.jpg"));
        BackgroundSize bgSize = new BackgroundSize(
                BackgroundSize.AUTO, BackgroundSize.AUTO, true, true, false, true);
        BackgroundImage bg = new BackgroundImage(
                bgImage,
                BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, bgSize);
        mainPane.setBackground(new Background(bg));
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
