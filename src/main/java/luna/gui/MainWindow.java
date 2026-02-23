package luna.gui;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

import luna.Luna;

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

    private Image userImage = new Image(this.getClass().getResourceAsStream("/images/DaUser.png"));
    private Image lunaImage = new Image(this.getClass().getResourceAsStream("/images/DaDuke.png"));
    private Luna luna;

    @FXML
    public void initialize() {
        scrollPane.vvalueProperty().bind(dialogContainer.heightProperty());
    }

    /** Injects the Duke instance */
    public void setLuna(Luna l) {
        luna = l;
    }

    /**
     * Creates two dialog boxes, one echoing user input and the other containing Duke's reply and then appends them to
     * the dialog container. Clears the user input after processing.
     */
    @FXML
    private void handleUserInput() {
        String input = userInput.getText();
        String response = luna.getResponse(input);
        dialogContainer.getChildren().addAll(
                DialogBox.getUserDialog(input, userImage),
                DialogBox.getLunaDialog(response, lunaImage)
        );
        userInput.clear();

        if (luna.isExit(input)) {
            Platform.exit();
        }
    }
    // private void handleUserInput() {
    //     String input = userInput.getText();
    //     String response = luna.getResponse(input);
    //     dialogContainer.getChildren().addAll(
    //             DialogBox.getUserDialog(input, userImage),
    //             DialogBox.getDukeDialog(response, dukeImage)
    //     );
    //     userInput.clear();
    // }
}

