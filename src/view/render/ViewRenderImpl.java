package view.render;

import javafx.application.Platform;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.stage.StageStyle;
import model.entities.ViewEntity;
import settings.defaultsettings.StaticSettings;
import utility.StaticUtilities;

import java.util.List;
import java.util.Map;
import java.util.concurrent.Semaphore;

import controller.Controller;
import controller.GameLoop;

/**
 * 
 * Implements the necessaries methods for rendering.
 *
 */
public class ViewRenderImpl implements ViewRender {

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
     */
    public ViewRenderImpl(final Canvas canvas, final Map<String, Label> labels) {
        this.canvas = canvas;
        this.labels = labels;
        this.gamecanvas = this.canvas.getGraphicsContext2D();
        this.stateModelMutex = new Semaphore(GREEN_SEMAPHORE);
        this.controller = new GameLoop(this);
    }

    @Override
    public final void render() {
        long lastTime = System.currentTimeMillis();
        while (this.running) {
            long current = System.currentTimeMillis();
            try {
                this.stateModelMutex.acquire();
                this.currentStateModel = this.nextStateModel;
                this.stateModelMutex.release();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            // TODO: draw example...remove it.
            //rendering the currentStateModel.
            Platform.runLater(() -> {
                this.gamecanvas.setFill(Color.RED);
                this.gamecanvas.fillOval(70, 80, 25, 25);
            });

            StaticUtilities.waitForNextFrame(PERIOD, current);
            lastTime = current;
        }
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
