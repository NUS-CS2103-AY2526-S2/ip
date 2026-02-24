package shadebot.ui;

import java.util.Objects;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import shadebot.Shade;


/**
 * Controller for the main GUI.
 */
public class MainWindow extends AnchorPane {
    /**
     * The scroll pane containing the dialog history.
     */
    @FXML
    private ScrollPane scrollPane;

    /**
     * The container where dialog boxes (user and bot messages) are appended.
     */
    @FXML
    private VBox dialogContainer;

    /**
     * The text field where the user types their input.
     */
    @FXML
    private TextField userInput;

    /**
     * The core bot logic instance.
     */
    private Shade bot;

    /**
     * The avatar image representing the user.
     */
    private final Image userImage = new Image(Objects.requireNonNull(
            this.getClass().getResourceAsStream("/images/DaUser.png")));

    /**
     * The avatar image representing the bot.
     */
    private final Image botImage = new Image(Objects.requireNonNull(
            this.getClass().getResourceAsStream("/images/DaBot.png")));

    /**
     * Initializes the controller class. This method is automatically called
     * after the FXML file has been loaded.
     * It binds the vertical value of the scroll pane to the height of the dialog
     * container, ensuring the view automatically scrolls down as new messages are added.
     */
    @FXML
    public void initialize() {
        scrollPane.vvalueProperty().bind(dialogContainer.heightProperty());
    }

    /**
     * Injects the Shade bot instance into this controller.
     *
     * @param shadeInstance The initialized Shade bot instance.
     */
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

    /**
     * Displays an initial welcome message from the bot in the GUI.
     *
     * @param welcomeMessage The greeting text to be displayed.
     * @param botImage       The avatar image to accompany the welcome message.
     *      Can be null if a default or alternate handling is expected.
     */
    public void displayWelcome(String welcomeMessage, Image botImage) {
        dialogContainer.getChildren().add(
                DialogBox.getBotDialog(welcomeMessage, botImage)
        );
    }
}
