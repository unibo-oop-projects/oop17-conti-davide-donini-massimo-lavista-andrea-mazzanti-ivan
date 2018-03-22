package view;

import java.util.List;
import java.util.Map;
import java.util.concurrent.Semaphore;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import model.entities.ViewEntity;
import settings.defaultsettings.StaticSettings;
import utility.StaticUtilities;
import view.scenefactory.SceneFactory;
import view.scenefactory.SceneFactoryImpl;

/**
 * 
 * Implements methods to initialize the Game.
 *
 */
public final class ViewImpl extends Application implements View {

    private static final int GREEN_SEMAPHORE = 1;
    private static final int PERIOD = 1000 / StaticSettings.getSelectedFPS();

    private final ViewRender viewRender;
    private List<ViewEntity> currentStateModel;
    private List<ViewEntity> nextStateModel;
    private final Semaphore stateModelMutex;
    private final SceneFactory sceneFactory;

    /**
     * Initialize fields.
     */
    public ViewImpl() {
        super();
        this.viewRender = new ViewRender(RenderNodesImpl.getRenderNodesImpl().getCanvas(),
                RenderNodesImpl.getRenderNodesImpl().getGameDataLabels());
        this.stateModelMutex = new Semaphore(GREEN_SEMAPHORE);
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
    public void startViewRender() {
        this.viewRender.start();
    }

    @Override
    public void stopViewRender() {
        this.viewRender.stopRender();
    }

    @Override
    public SceneFactory getSceneFactory() {
        return this.sceneFactory;
    }

    @Override
    public void setStateModel(final List<ViewEntity> stateModel) {
        try {
            this.stateModelMutex.acquire();
            this.nextStateModel = stateModel;
            this.stateModelMutex.release();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /**
     * Thread that renders view.
     */
    private class ViewRender extends Thread {

        private volatile boolean running;
        private final Canvas canvas;
        private final Map<String, Label> labels;
        private final GraphicsContext gamecanvas;

        /**
         * 
         * @param canvas
         *            the game canvas object.
         * @param labels
         *            the labels that display the game data.
         * 
         */
        ViewRender(final Canvas canvas, final Map<String, Label> labels) {
            super();
            this.running = true;
            this.canvas = canvas;
            this.labels = labels;
            this.gamecanvas = this.canvas.getGraphicsContext2D();

            sceneFactory.getStage().getScene().addEventHandler(KeyEvent.KEY_PRESSED, e -> {
                if (e.getCode() == KeyCode.UP) {
                    System.out.println("UP UP");
                }
            });

            sceneFactory.getStage().getScene().addEventHandler(KeyEvent.KEY_RELEASED, e -> {
                if (e.getCode() == KeyCode.UP) {
                    System.out.println("UP DOWN");
                }
            });
        }

        @Override
        public final void run() {
            while (this.running) {
                final long current = System.currentTimeMillis();
                try {
                    stateModelMutex.acquire();
                    currentStateModel = nextStateModel;
                    stateModelMutex.release();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                // TODO: draw example...remove it.
                // rendering the currentStateModel.
                Platform.runLater(() -> {
                    this.gamecanvas.setFill(Color.RED);
                    this.gamecanvas.setStroke(Color.YELLOW);
                    this.gamecanvas.setLineWidth(2.0);
                    this.gamecanvas.fillOval(70, 80, 25, 25);
                    this.gamecanvas.strokeOval(70, 80, 25, 25);

                    this.gamecanvas.fillRect(20, 40, 40, 20);
                    this.gamecanvas.strokeRect(20, 40, 40, 20);

                    this.gamecanvas.fillRoundRect(120, -10, 60, 40, 30.0, 20.0);
                    this.gamecanvas.strokeRoundRect(120, -10, 60, 40, 30.0, 20.0);

                    final Image image = new Image(
                            "http://icons.iconarchive.com/icons/jozef89/origami-birds/72/bird-blue-icon.png");
                    this.gamecanvas.drawImage(image, 150, 300, 50, 50);

                    this.gamecanvas.drawImage(new Image("file:res/view/images/flower.jpg"), 300, 300, 50, 50);
                    this.gamecanvas.drawImage(new Image("file:res/view/images/flower.png"), 250, 300, 300, 300);
                });

                StaticUtilities.waitForNextFrame(PERIOD, current);
            }
        }

        public final void stopRender() {
            this.running = false;
        }

        @Override
        public void start() {
            this.running = true;
            super.start();
        }

    }

}
