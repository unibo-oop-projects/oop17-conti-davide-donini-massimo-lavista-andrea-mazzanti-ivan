package view.controller;

import view.scenefactory.SceneFactoryImpl;

/**
 * 
 * Implements the methods to launch the game in different modes.
 *
 */
public class SelectModeControllerImpl extends AbstractSecondarySceneController implements SelectModeController {

    @Override
    public void storyMode() {
        SceneFactoryImpl.getClasse().openGameScene();
    }

    @Override
    public void survivalMode() {
        SceneFactoryImpl.getClasse().openGameScene();
    }

}
