package view.controller;


import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

/**
 * Represent the high scores page of the menu.
 */
public class HighScoresControllerImpl extends AbstractSecondarySceneController implements HighScoresController {

    @FXML
    private final Label names = new Label();
    @FXML
    private final Label scores = new Label();

    /**
     * Initialize page.
     */
    public void initialize() {
        names.textProperty().bind(Bindings.format("pluto"));
        scores.textProperty().bind(Bindings.format("1000"));
    }
}
