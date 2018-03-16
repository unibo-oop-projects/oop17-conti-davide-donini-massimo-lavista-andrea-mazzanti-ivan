package view.render;

import javafx.application.Platform;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;
import javafx.stage.StageStyle;
import model.entities.ViewEntity;
import settings.defaultsettings.StaticSettings;
import utility.StaticUtilities;
import view.scenefactory.SceneFactoryImpl;

import java.util.List;
import java.util.Map;
import java.util.concurrent.Semaphore;

import controller.Controller;
import controller.ControllerImpl;

/**
 * 
 * Implements the necessaries methods for rendering.
 *
 */
public class ViewRenderImpl extends Thread implements ViewRender {

    private static final int GREEN_SEMAPHORE = 1;
    private static final int PERIOD = 1000 / StaticSettings.getSelectedFPS();

    private final Controller controller;
    private final Canvas canvas;
    private volatile boolean running;
    private final Map<String, Label> labels;
    private final GraphicsContext gamecanvas;
    private List<ViewEntity> currentStateModel;
    private List<ViewEntity> nextStateModel;
    private final Semaphore stateModelMutex;

    /**
     * 
     * @param canvas
     *            the game canvas object.
     * @param labels
     *            the labels that display the game data.
     * @param controller
     *            the controller of the application.
     */
    public ViewRenderImpl(final Canvas canvas, final Map<String, Label> labels, final Controller controller) {
        super();
        this.canvas = canvas;
        this.labels = labels;
        this.gamecanvas = this.canvas.getGraphicsContext2D();
        this.stateModelMutex = new Semaphore(GREEN_SEMAPHORE);
        this.controller = controller;

        SceneFactoryImpl.getSceneFactoryImpl().getStage().getScene().addEventHandler(KeyEvent.KEY_PRESSED, e -> {
            if (e.getCode() == KeyCode.UP) {
                System.out.println("UP UP");
            }
        });

        SceneFactoryImpl.getSceneFactoryImpl().getStage().getScene().addEventHandler(KeyEvent.KEY_RELEASED, e -> {
            if (e.getCode() == KeyCode.UP) {
                System.out.println("UP DOWN");
            }
        });
    }

    @Override
    public final void render() {
        super.start();
    }

    @Override
    public final void run() {
        // while (this.running) {
        final long current = System.currentTimeMillis();
        try {
            this.stateModelMutex.acquire();
            this.currentStateModel = this.nextStateModel;
            this.stateModelMutex.release();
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
        // }
    }

    @Override
    public final synchronized boolean isRunning() {
        return this.running;
    }

    @Override
    public final synchronized void setRunning(final boolean running) {
        this.running = running;
    }

    @Override
    public final void setStateModel(final List<ViewEntity> stateModel) {
        try {
            this.stateModelMutex.acquire();
            this.nextStateModel = stateModel;
            this.stateModelMutex.release();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

}
