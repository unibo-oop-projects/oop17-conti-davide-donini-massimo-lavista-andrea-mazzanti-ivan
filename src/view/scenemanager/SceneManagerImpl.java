package view.scenemanager;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

import view.utilities.Scenes;

/**
 * 
 * Implements the necessary methods for switching between game scenes.
 *
 */
public class SceneManagerImpl implements SceneManager {
    private final Scene scene;
    private final Scenes scenes;

    /**
     * 
     * @param scene
     *            the scene that must be loaded.
     * @param scenes
     *            the required scene name.
     */
    public SceneManagerImpl(final Scene scene, final Scenes scenes) {
        this.scene = scene;
        this.scenes = scenes;
        this.loadScene();
    }

    @Override
    public final void loadScene() {
        Parent root;
        try {

            root = FXMLLoader.load(getClass().getResource(this.scenes.toString()));
            this.scene.setRoot(root);

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}
