package view.controller;

import model.data.GlobalData;

/**
 * Implements the scene for achievements.
 */
public class AchievementsSceneControllerImpl extends AbstractSecondarySceneController
        implements AchievementsSceneController {

    @Override
    public void setGlobalData(final GlobalData globalData) {
        // TODO Auto-generated method stub
        System.out.println(globalData.getTimePlayed());
        System.out.println(globalData.getDeadEnemies());
    }

}
