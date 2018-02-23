package model.entities;

/**
 * This class is a wrapper of a power up. The power up can be read, but not
 * modified.
 */
public final class UnmodifiablePowerUp implements PowerUp {

    private final PowerUp powerUp;

    /**
     * 
     * @param powerUp
     *            power up to wrap into this class
     */
    public UnmodifiablePowerUp(final PowerUp powerUp) {
        this.powerUp = powerUp;
    }

    @Override
    public Position getPosition() {
        return this.powerUp.getPosition();
    }

    @Override
    public Velocity getVelocity() {
        return this.powerUp.getVelocity();
    }

    @Override
    public Shape getShape() {
        return this.powerUp.getShape();
    }

    /**
     * UnomodifiablePowerUp doesn't support setPosition operation.
     * 
     * @param position
     *            ignored
     */
    public void setPosition(final Position position) {
        unsopportedOperation();
    }

    /**
     * UnomodifiablePowerUp doesn't support setVelocity operation.
     * 
     * @param velocity
     *            ignored
     */
    public void setVelocity(final Velocity velocity) {
        unsopportedOperation();
    }

    /**
     * UnomodifiablePowerUp doesn't support setShape operation.
     * 
     * @param shape
     *            ignored
     */
    public void setShape(final Shape shape) {
        unsopportedOperation();
    }

    @Override
    public PowerUpType getType() {
        return this.powerUp.getType();
    }

    @Override
    public void update(final int time) {
        unsopportedOperation();
    }

    @Override
    public PowerUp unmodifiablePowerUp() {
        return this;
    }

    private void unsopportedOperation() {
        throw new UnsupportedOperationException();
    }

}
