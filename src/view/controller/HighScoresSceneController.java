package view.controller;

import java.util.Collection;

import model.utilities.Pair;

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
    void setHighScores(Collection<Pair<String, Integer>> highScores);

}
