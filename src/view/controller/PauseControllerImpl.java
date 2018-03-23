package view.controller;


/**
 * 
 * Implements the pause scene of the game.
 *
 */
public final class PauseControllerImpl extends AbstractSecondarySceneController implements PauseController {

    @Override
    public void resumeGame() {
        this.getSceneFactory().openGameScene();
    }

}
