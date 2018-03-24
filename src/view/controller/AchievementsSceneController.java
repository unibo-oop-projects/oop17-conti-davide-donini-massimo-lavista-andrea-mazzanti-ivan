package view.controller;

import model.data.GlobalData;

/**
 * Represent the scene for achievements.
 */
public interface AchievementsSceneController extends SecondarySceneController {

    /**
     * 
     * @param globalData
     *            global data that contains achievements.
     */
    void setGlobalData(GlobalData globalData);

}
