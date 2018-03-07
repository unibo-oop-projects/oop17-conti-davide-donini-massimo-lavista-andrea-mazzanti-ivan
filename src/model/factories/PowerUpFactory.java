package model.factories;

import model.entities.PowerUp;
import model.entities.properties.Position;

/**
 * The factory that creates power up.
 */
public interface PowerUpFactory {

    /**
     * 
     * @param position
     *            position to assign to the power up
     * @return a power up which type is random
     */
    PowerUp createRandomPowerUpWithSpecifiedPosition(Position position);
}
