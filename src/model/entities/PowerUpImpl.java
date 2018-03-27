package model.entities;

import model.entities.properties.Position;
import model.entities.properties.Shape;
import model.entities.properties.Velocity;
import view.utilities.EntityType;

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
    public ViewEntity getEntityForView() {
        final EntityType type;
        switch (this.type) {
            case LIFE:
                type = EntityType.ATTACK_POWER_UP;
                break;
            case ATTACK:
                type = EntityType.ATTACK_POWER_UP;
                break;
            case RATE_OF_FIRE:
                type = EntityType.ATTACK_POWER_UP;
                break;
           default:
                type = EntityType.ATTACK_POWER_UP;
                break;
        }
        return new ViewEntityImpl(this.getPosition(), this.getShape(), type);
    }
}
