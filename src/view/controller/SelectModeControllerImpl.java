package view.controller;

import controller.container.ControllersContainerImpl;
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
        this.startGameLoop();
    }

    @Override
    public void survivalMode() {
        SceneFactoryImpl.getSceneFactoryImpl().openGameScene();
        this.startGameLoop();
    }

    /**
     * Starts the Game Loop of the Controller.
     */
    private void startGameLoop() {
        ControllersContainerImpl.getControllersContainerImpl().getController().initRender();
        ControllersContainerImpl.getControllersContainerImpl().getController().startGameLoop();
    }
}
