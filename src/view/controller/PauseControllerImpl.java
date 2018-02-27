package view.controller;

import view.scenefactory.SceneFactoryImpl;

/**
 * 
 * Implements the pause scene of the game.
 *
 */
public class PauseControllerImpl extends AbstractSecondarySceneController implements PauseController {

    @Override
    public void resumeGame() {
        SceneFactoryImpl.getClasse().openGameScene();
    }

}
