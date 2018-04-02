package view.controller;

import java.util.List;

import model.data.Achievement;

/**
 * Represent the scene for achievements.
 */
public interface AchievementsSceneController extends SecondarySceneController {

    /**
     * 
     * @param achievements
     *            game's achievements
     */
    void setAchievements(List<Achievement> achievements);

}
