package controller;

import javafx.application.Application;
import javafx.stage.Stage;
import view.scenefactory.SceneFactoryImpl;

/**
 * 
 * Implements methods to initialize the Game.
 *
 */
public final class ViewInitImpl extends Application implements ViewInit {

    @Override
    public void start(final Stage stage) throws Exception {

        SceneFactoryImpl.getSceneFactoryImpl().setStage(stage);
        SceneFactoryImpl.getSceneFactoryImpl().openMenuScene();

    }

    @Override
    public void viewLauncher() {
        launch();
    }

}
