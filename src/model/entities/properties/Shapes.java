package model.entities.properties;

import java.util.Optional;

import javafx.scene.shape.Shape;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

/**
 * Utilities methods for shape.
 */
public final class Shapes {

    private Shapes() {
    }

    /**
     * 
     * @param shape
     *            shape whose we want to know position
     * @return the position of the shape
     */
    public static Position getPositionbyShape(final Shape shape) {
        Optional<Position> position = Optional.empty();
        if (shape instanceof Rectangle) {
            final Rectangle rectange = (Rectangle) shape;
            position = Optional.of(new PositionImpl(rectange.getX(), rectange.getY()));
        } else if (shape instanceof Circle) {
            final Circle circle = (Circle) shape;
            position = Optional.of(new PositionImpl(circle.getCenterX(), circle.getCenterY()));
        }
        return position.orElseThrow(() -> new IllegalStateException());
    }

}
