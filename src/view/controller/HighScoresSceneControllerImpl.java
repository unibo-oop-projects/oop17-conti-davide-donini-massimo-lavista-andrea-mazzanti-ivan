package view.controller;

import java.util.Collection;

import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import model.utilities.Pair;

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
    public void setHighScores(final Collection<Pair<String, Integer>> highScores) {
        // TODO Auto-generated method stub
        highScores.stream()
        .sorted((a, b) -> Integer.compare(b.getY(), a.getY()))
        .forEach(e -> System.out.println(e));
    }
}
