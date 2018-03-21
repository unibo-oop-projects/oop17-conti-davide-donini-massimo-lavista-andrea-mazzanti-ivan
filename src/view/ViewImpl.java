package view;

import javafx.application.Application;
import javafx.stage.Stage;
import view.scenefactory.SceneFactory;
import view.scenefactory.SceneFactoryImpl;

/**
 * 
 * Implements methods to initialize the Game.
 *
 */
public final class ViewImpl extends Application implements View {

    private final SceneFactory sceneFactory;

    /**
     * Initialize fields.
     */
    public ViewImpl() {
        super();
        this.sceneFactory = new SceneFactoryImpl(this);
    }

    @Override
    public void start(final Stage stage) throws Exception {

        this.sceneFactory.setStage(stage);
        this.sceneFactory.openMenuScene();

    }

    @Override
    public void viewLauncher() {
        launch();
    }

    @Override
    public SceneFactory getSceneFactory() {
        return this.sceneFactory;
    }
}
