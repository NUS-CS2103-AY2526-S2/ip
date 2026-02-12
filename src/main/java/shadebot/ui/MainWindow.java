package shadebot.ui;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import shadebot.Shade;

import java.util.Objects;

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

    private Shade bot;

    private final Image userImage = new Image(Objects.requireNonNull(
            this.getClass().getResourceAsStream("/images/DaUser.png")));

    private final Image botImage = new Image(Objects.requireNonNull(
            this.getClass().getResourceAsStream("/images/DaBot.png")));

    @FXML
    public void initialize() {
        scrollPane.vvalueProperty().bind(dialogContainer.heightProperty());
    }

    /** Injects the Bot instance */
    public void setBot(Shade shadeInstance) {
        bot = shadeInstance;
    }

    /**
     * Creates two dialog boxes, one echoing user input and the other containing Bot's reply and then appends them to
     * the dialog container. Clears the user input after processing.
     */
    @FXML
    private void handleUserInput() {
        String input = userInput.getText();
        String response = bot.getResponse(input);

        dialogContainer.getChildren().addAll(
                DialogBox.getUserDialog(input, userImage),
                DialogBox.getBotDialog(response, botImage)
        );
        userInput.clear();

        if (bot.isExit()) {
            Platform.exit();
        }
    }

    public void displayWelcome(String welcomeMessage, Image botImage) {
        dialogContainer.getChildren().add(
                DialogBox.getBotDialog(welcomeMessage, botImage)
        );
    }
}