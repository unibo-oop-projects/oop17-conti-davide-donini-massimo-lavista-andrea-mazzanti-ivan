package model.entities;

import javafx.scene.shape.Shape;
import javafx.scene.shape.Rectangle;

import java.util.Optional;

import javafx.scene.shape.Circle;
import model.entities.properties.Velocity;
import model.utilities.Pair;

/**
 * AbstractEntity contains the common data of all the entities: shape and velocity.
 */
public abstract class AbstractEntity implements Entity {

    private static final double TRANSFORMATION_FROM_MILLISECOND_TO_SECOND = 0.001;

    private Shape shape;
    private Velocity velocity;

    /**
     * @param shape
     *            initial entity's shape.
     * @param velocity
     *            initial entity's velocity.
     */
    public AbstractEntity(final Shape shape, final Velocity velocity) {
        this.velocity = velocity;
        this.shape = shape;
    }

    @Override
    public final Velocity getVelocity() {
        return this.velocity;
    }

    @Override
    public final Shape getShape() {
        return this.shape;
    }

    @Override
    public final Pair<Double, Double> getPosition() {
        Optional<Pair<Double, Double>> position = Optional.empty();
        if (this.shape instanceof Rectangle) {
            final Rectangle rectange = (Rectangle) this.shape;
            position = Optional.of(new Pair<Double, Double>(rectange.getX(), rectange.getY()));
        } else if (this.shape instanceof Circle) {
            final Circle circle = (Circle) this.getShape();
            position = Optional.of(new Pair<Double, Double>(circle.getCenterX(), circle.getCenterY()));
        }
        return position.orElseThrow(() -> new IllegalStateException());
    }

    @Override
    public final void setVelocity(final Velocity velocity) {
        this.velocity = velocity;
    }

    @Override
    public final void setShape(final Shape shape) {
        this.shape = shape;
    }

    /**
     * Update the entity's position according to velocity and position.
     */
    @Override
    public void update(final int time) {
        final Velocity velocity = this.getVelocity().mul(TRANSFORMATION_FROM_MILLISECOND_TO_SECOND * time);
        if (this.shape instanceof Rectangle) {
            final Rectangle rectange = (Rectangle) this.shape;
            rectange.setX(rectange.getX() + velocity.getX());
            rectange.setY(rectange.getY() + velocity.getY());
        } else if (this.shape instanceof Circle) {
            final Circle circle = (Circle) this.getShape();
            circle.setCenterX(circle.getCenterX() + velocity.getX());
            circle.setCenterY(circle.getCenterY() + velocity.getY());
        }
    }

}
