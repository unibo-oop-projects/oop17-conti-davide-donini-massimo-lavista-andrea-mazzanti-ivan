package view.scenemanager;

import java.io.IOException;


import javafx.fxml.FXMLLoader;

import javafx.scene.Scene;
import javafx.scene.layout.Region;
import javafx.stage.Stage;
import settings.defaultsettings.StaticSettings;

import view.utilities.Screens;

/**
 * 
 * Implements the necessary methods for switching between game scenes.
 *
 */
public class SceneManagerImpl implements SceneManager {
    private final Stage stage;
    private final Screens screens;

    /**
     * 
     * @param stage
     *            the stage that must be loaded.
     * 
     * @param screens
     *            the required scene name.
     */
    public SceneManagerImpl(final Stage stage, final Screens screens) {
        this.stage = stage;
        this.screens = screens;
        this.loadScene();
    }

    @Override
    public final void loadScene() {
        final Region root;

        try {

            root = FXMLLoader.load(getClass().getResource(this.screens.toString()));

            root.setPrefSize(StaticSettings.gestSelectedResolutionX(), StaticSettings.gestSelectedResolutionY());

            root.getChildrenUnmodifiable().stream().forEach(e -> {
                e.setScaleX(StaticSettings.getScaleFactorX());
                e.setScaleY(StaticSettings.getScaleFactorY());
            });

            this.stage.setScene(new Scene(root));
            this.stage.getScene().getStylesheets().add(StylePaths.DEFAULTSYLE.getName());
            this.stage.setTitle("MAGNUM CHAOS");
            this.stage.setResizable(false);
            this.stage.sizeToScene();
            this.stage.centerOnScreen();
            //this.stage.setFullScreen(true);
            this.stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    private enum StylePaths {
        DEFAULTSYLE("style.css");

        private static final String STYLEPATH = "/view/style/";
        private final String selectedStyle;

        StylePaths(final String selectedStyle) {
            this.selectedStyle = selectedStyle;
        }

        /**
         * Provides the style sheets names.
         * 
         * @return the style sheets name string.
         */
        public String getName() {
            return StylePaths.STYLEPATH + this.selectedStyle;
        }
    }

}
