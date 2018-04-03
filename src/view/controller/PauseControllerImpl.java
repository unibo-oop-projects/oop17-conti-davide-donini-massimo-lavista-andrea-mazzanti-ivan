package view.controller;

import view.View;

/**
 * 
 * Implements the pause scene of the game.
 *
 */
public final class PauseControllerImpl extends AbstractSecondarySceneController implements PauseController {

    private View view;

    @Override
    public void setView(final View view) {
        this.view = view;
    }

    @Override
    public void resumeGame() {
        this.getSceneFactory().openGameScene();
        this.view.resumeGame();
    }

}
