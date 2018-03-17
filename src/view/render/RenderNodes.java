package view.render;

import java.util.Map;

import javafx.scene.canvas.Canvas;
import javafx.scene.control.Label;

/**
 * 
 * Represents a container for nodes that are necessaries for the rendering.
 *
 */
public interface RenderNodes {

    /**
     * Sets the game canvas.
     * 
     * @param canvas
     *            the game canvas.
     */
    void setCanvas(Canvas canvas);

    /**
     * Gets the game canvas.
     * 
     * @return the game canvas.
     */
    Canvas getCanvas();

    /**
     * Sets the game data labels.
     * 
     * @param gamedatalabelmap
     *            a map containing the game data labels with their id.
     */
    void setLabels(Map<String, Label> gamedatalabelmap);

    /**
     * Gets the game data labels.
     * 
     * @return the game data labels.
     */
    Map<String, Label> getGameDataLabels();
}
