package controller;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import view.scenefactory.SceneFactoryImpl;
import view.utilities.Screens;

/**
 * 
 * Implements methods to initialize the Game.
 *
 */
public final class ViewInitImpl extends Application implements ViewInit {

    @Override
    public void start(final Stage stage) throws Exception {
        final Parent root = FXMLLoader.load(getClass().getResource(Screens.MENU.toString()));
        final Scene scene = new Scene(root, 800, 600);

        SceneFactoryImpl.getClasse().setScene(scene);

        stage.setTitle("MAGNUM CHAOS");
        // stage.setResizable(false);
        stage.setScene(scene);

        stage.getScene().getStylesheets().add(StylePaths.DEFAULTSYLE.getName());

        stage.sizeToScene();
        stage.centerOnScreen();

        stage.show();
    }

    @Override
    public void viewLauncher() {
        launch();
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
