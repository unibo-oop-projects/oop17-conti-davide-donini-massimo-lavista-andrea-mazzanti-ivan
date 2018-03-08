package controller;

import javafx.application.Application;
import javafx.stage.Stage;
import view.scenefactory.SceneFactoryImpl;
import view.scenemanager.SceneManagerImpl;
import view.utilities.Screens;

/**
 * 
 * Implements methods to initialize the Game.
 *
 */
public final class ViewInitImpl extends Application implements ViewInit {

    @Override
    public void start(final Stage stage) throws Exception {

        SceneFactoryImpl.getClasse().setStage(stage);
        new SceneManagerImpl(stage, Screens.MENU);
        stage.setTitle("MAGNUM CHAOS");
        stage.setResizable(false);
        stage.show();
    }

    @Override
    public void viewLauncher() {
        launch();
    }

}
