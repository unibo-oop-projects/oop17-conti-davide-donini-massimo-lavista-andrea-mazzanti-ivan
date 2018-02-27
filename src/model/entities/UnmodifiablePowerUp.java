package model.entities;

/**
 * This class is a wrapper of a power up. The power up can be read, but not
 * modified.
 */
public final class UnmodifiablePowerUp extends UnmodifiableAbstractEntity implements PowerUp {

    private final PowerUp powerUp;

    /**
     * 
     * @param powerUp
     *            power up to wrap into this class
     */
    public UnmodifiablePowerUp(final PowerUp powerUp) {
        super();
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

    @Override
    public PowerUpType getType() {
        return this.powerUp.getType();
    }

    @Override
    public PowerUp unmodifiablePowerUp() {
        return this;
    }

}
