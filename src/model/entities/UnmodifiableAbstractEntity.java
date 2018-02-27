package model.entities;

/**
 * UnmodifiableAbstractEntity contains the common method of the unmodifiable
 * entities, that can't being invoked.
 */
public abstract class UnmodifiableAbstractEntity implements Entity {

    /**
     * UnomodifiableAbstractEntity doesn't support setPosition operation.
     * 
     * @param position
     *            ignored
     */
    public void setPosition(final Position position) {
        throw new UnsupportedOperationException();
    }

    /**
     * UnomodifiableAbstractEntity doesn't support setVelocity operation.
     * 
     * @param velocity
     *            ignored
     */
    public void setVelocity(final Velocity velocity) {
        throw new UnsupportedOperationException();
    }

    /**
     * UnomodifiableAbstractEntity doesn't support setShape operation.
     * 
     * @param shape
     *            ignored
     */
    public void setShape(final Shape shape) {
        throw new UnsupportedOperationException();
    }

    /**
     * UnomodifiableAbstractEntity doesn't support setShape operation.
     * 
     * @param time
     *            ignored
     */
    public void updatePosition(final int time) {
        throw new UnsupportedOperationException();
    }
}
