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

    /**
     * 
     * @param s shape
     * @return copy of the shape received
     */
    public static Shape getShapeCopy(final Shape s) {
        final Shape copy;
        if (s instanceof Rectangle) {
            final Rectangle r = (Rectangle) s;
            copy = new Rectangle(r.getX(), r.getY(), r.getWidth(), r.getHeight());
        } else {
            final Circle c = (Circle) s;
            copy = new Circle(c.getCenterX(), c.getCenterY(), c.getRadius());
        }
        return copy;
    }

}
