package view.controller;

import java.util.List;

import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import model.utility.Pair;

/**
 * Implements the scene for high scores.
 */
public class HighScoresSceneControllerImpl extends AbstractSecondarySceneController implements HighScoresSceneController {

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

    @Override
    public void setHighScores(final List<Pair<String, Integer>> highScores) {
        // TODO Auto-generated method stub
    }
}
