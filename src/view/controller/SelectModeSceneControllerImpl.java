package view.controller;

/**
 * 
 * Implements the methods to launch the game in different modes.
 *
 */
public final class SelectModeSceneControllerImpl extends AbstractSecondarySceneController implements SelectModeSceneController {

    @Override
    public void storyMode() {
        this.getSceneFactory().openGameScene();
    }

    @Override
    public void survivalMode() {
        this.getSceneFactory().openGameScene();
    }

}
