package gui;

import java.io.IOException;
import java.util.Collections;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

/**
 * Represents a dialog box consisting of an ImageView to represent the speaker's face
 * and a label containing text from the speaker.
 */
public class DialogBox extends HBox {

    private static final String BUBBLE_COMMON =
            "-fx-background-radius: 14; -fx-padding: 9 14 9 14;"
            + " -fx-font-size: 13px; -fx-text-fill: white;";

    /** Squirtle blue — bot responses (transparent with blue border) */
    private static final String BUBBLE_BOT =
            "-fx-background-color: rgba(30, 110, 210, 0.55); "
            + "-fx-border-color: rgba(80, 150, 255, 0.85); "
            + "-fx-border-radius: 14; -fx-border-width: 1.5; "
            + BUBBLE_COMMON;

    /** Charmander orange — user messages (transparent with orange border) */
    private static final String BUBBLE_USER =
            "-fx-background-color: rgba(235, 100, 20, 0.55); "
            + "-fx-border-color: rgba(255, 140, 60, 0.85); "
            + "-fx-border-radius: 14; -fx-border-width: 1.5; "
            + BUBBLE_COMMON;

    @FXML
    private Label dialog;
    @FXML
    private ImageView displayPicture;

    private DialogBox(String text, Image img) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(MainWindow.class.getResource("/view/DialogBox.fxml"));
            fxmlLoader.setController(this);
            fxmlLoader.setRoot(this);
            fxmlLoader.load();
        } catch (IOException e) {
            e.printStackTrace();
        }

        dialog.setText(text);
        displayPicture.setImage(img);
    }

    /**
     * Flips the dialog box such that the ImageView is on the left and text on the right.
     */
    private void flip() {
        ObservableList<Node> tmp = FXCollections.observableArrayList(this.getChildren());
        Collections.reverse(tmp);
        getChildren().setAll(tmp);
        setAlignment(Pos.TOP_LEFT);
    }

    public static DialogBox getUserDialog(String text, Image img) {
        var db = new DialogBox(text, img);
        db.dialog.setStyle(BUBBLE_USER);
        return db;
    }

    public static DialogBox getBlueDialog(String text, Image img) {
        var db = new DialogBox(text, img);
        db.flip();
        db.dialog.setStyle(BUBBLE_BOT);
        return db;
    }
}
