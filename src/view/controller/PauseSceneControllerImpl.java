package view.controller;

/**
 * 
 * Implements the pause scene of the game.
 *
 */
public final class PauseSceneControllerImpl extends AbstractSecondarySceneController implements PauseSceneController {

    @Override
    public void resumeGame() {
        this.getSceneFactory().openGameScene();
    }

}
