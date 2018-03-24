package view.controller;

import java.util.List;

import model.utility.Pair;

/**
 * 
 * Represent the scene for high score.
 *
 */
public interface HighScoresSceneController extends SecondarySceneController {

    /**
     * 
     * @param highScores
     *            high scores to print.
     */
    void setHighScores(List<Pair<String, Integer>> highScores);

}
