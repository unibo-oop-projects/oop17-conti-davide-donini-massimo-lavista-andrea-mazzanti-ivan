package model.entities;

import model.entities.properties.Position;
import model.entities.properties.Shape;
import model.entities.properties.Velocity;

/**
 * AbstractEntity contains the common data of all the entities: position,
 * velocity and shape.
 */
public abstract class AbstractEntity implements Entity {

    private static final double TRANSFORMATION_FROM_MILLISECOND_TO_SECOND = 0.001;

    private Position position;
    private Velocity velocity;
    private Shape shape;

    /**
     * 
     * @param position
     *            initial entity's position.
     * @param velocity
     *            initial entity's velocity.
     * @param shape
     *            initial entity's shape.
     */
    public AbstractEntity(final Position position, final Velocity velocity, final Shape shape) {
        this.position = position;
        this.velocity = velocity;
        this.shape = shape;
    }

    @Override
    public final Position getPosition() {
        return this.position;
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
    public final void setPosition(final Position position) {
        this.position = position;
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
    public void updatePosition(final int time) {
        this.setPosition(
                this.getPosition().sum(this.getVelocity().mul(TRANSFORMATION_FROM_MILLISECOND_TO_SECOND * time)));
    }

}
