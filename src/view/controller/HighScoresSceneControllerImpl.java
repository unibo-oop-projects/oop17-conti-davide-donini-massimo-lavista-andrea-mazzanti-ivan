package view.controller;

import java.util.List;
import java.util.stream.Collectors;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import model.data.HighScore;

/**
 * Implements the scene for high scores.
 */
public class HighScoresSceneControllerImpl extends AbstractSecondarySceneController
        implements HighScoresSceneController {

    @FXML
    private GridPane highScoresGridPane;

    @Override
    public final void setHighScores(final List<HighScore> highScores) {
        //sort high scores
        final List<HighScore> sortedHighScores = highScores.stream()
                .sorted((a, b) -> Integer.compare(b.getScore(), a.getScore()))
                .collect(Collectors.toList());
        for (int i = 0; i < sortedHighScores.size(); i++) {
            final HighScore hs = sortedHighScores.get(i);
            final Label name = new Label(hs.getName());
            final Label score = new Label(String.valueOf(hs.getScore()));
            this.highScoresGridPane.add(name, 1, i); // (child, columnIndex, rowIndex)
            this.highScoresGridPane.add(score, 2, i);
        }
        this.highScoresGridPane.setAlignment(Pos.CENTER);
        // TODO Auto-generated method stub
    }
}
