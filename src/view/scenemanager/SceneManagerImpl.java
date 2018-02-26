package view.scenemanager;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

import view.utilities.Screens;

/**
 * 
 * Implements the necessary methods for switching between game scenes.
 *
 */
public class SceneManagerImpl implements SceneManager {
    private final Scene scene;
    private final Screens screens;

    /**
     * 
     * @param scene
     *            the scene that must be loaded.
     * @param screens
     *            the required scene name.
     */
    public SceneManagerImpl(final Scene scene, final Screens screens) {
        this.scene = scene;
        this.screens = screens;
        this.loadScene();
    }

    @Override
    public final void loadScene() {
        Parent root;
        try {

            root = FXMLLoader.load(getClass().getResource(this.screens.toString()));
            this.scene.setRoot(root);

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}
