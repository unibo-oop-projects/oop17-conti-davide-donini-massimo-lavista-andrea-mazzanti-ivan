package view.controller;

import view.scenefactory.SceneFactoryImpl;

/**
 * 
 * Implements the methods to launch the game in different modes.
 *
 */
public final class SelectModeControllerImpl extends AbstractSecondarySceneController implements SelectModeController {

    @Override
    public void storyMode() {
        SceneFactoryImpl.getSceneFactoryImpl().openGameScene();
    }

    @Override
    public void survivalMode() {
        SceneFactoryImpl.getSceneFactoryImpl().openGameScene();
    }
}
