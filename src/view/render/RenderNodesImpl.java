package view.render;

import java.util.Map;

import javafx.scene.canvas.Canvas;
import javafx.scene.control.Label;

/**
 * 
 * Contains the nodes that are necessaries for the rendering.
 *
 */
public final class RenderNodesImpl implements RenderNodes {

    private static final RenderNodesImpl SINGLETON = new RenderNodesImpl();
    private Canvas canvas;
    private Map<String, Label> gamedatalabelmap;

    private RenderNodesImpl() {
    }

    /**
     * Gets the singleton of this Class.
     * 
     * @return the RenderNodesImpl instance.
     */
    public static RenderNodesImpl getRenderNodesImpl() {
        return SINGLETON;
    }

    @Override
    public void setCanvas(final Canvas canvas) {
        this.canvas = canvas;
    }

    @Override
    public Canvas getCanvas() {
        return this.canvas;
    }

    @Override
    public void setLabels(final Map<String, Label> gamedatalabelmap) {
        this.gamedatalabelmap = gamedatalabelmap;

    }

    @Override
    public Map<String, Label> getGameDataLabels() {
        return this.gamedatalabelmap;
    }

}
