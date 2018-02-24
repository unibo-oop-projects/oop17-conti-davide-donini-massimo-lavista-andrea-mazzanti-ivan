package model.entities;

/**
 * Implementation of power up, an entity of the game that is generate sometimes
 * after enemies' dead.
 */
public final class PowerUpImpl extends AbstractEntity implements PowerUp {

    private final PowerUpType type;

    /**
     * 
     * @param type
     *            power up's type
     * @param position
     *            initial position
     * @param velocity
     *            initial velocity
     * @param shape
     *            power up's shape
     */
    public PowerUpImpl(final PowerUpType type, final Position position, final Velocity velocity, final Shape shape) {
        super(position, velocity, shape);
        this.type = type;
    }

    @Override
    public PowerUpType getType() {
        return this.type;
    }

    @Override
    public PowerUp unmodifiablePowerUp() {
        final PowerUpType t = this.getType();
        final Position p = this.getPosition();
        final Velocity v = this.getVelocity();
        final Shape s = this.getShape();
        return new UnmodifiablePowerUp(new PowerUpImpl(t, p, v, s));
    }

    @Override
    public void updatePosition(final int time) {
        /* Update position */
    }

}
