package view.render;

import javafx.application.Platform;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;

import java.util.List;
import java.util.Map;

/**
 * 
 * Implements the necessaries methods for rendering.
 *
 */
public class ViewRenderImpl implements ViewRender {
    private final Canvas canvas;
    private final Map<String, Label> labels;
    private final GraphicsContext gamecanvas;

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
    }

    @Override
    public void render() {
        // TODO: draw example...remove it.
        Platform.runLater(() -> {
            this.gamecanvas.fillOval(70, 80, 25, 25);
        });
    }

}
