package model.entities;

import java.util.Optional;

/**
 * 
 * Interface that represents an hostile character.
 *
 */

public interface Enemy extends Character {
    /**
     * @return the power up that may spawn after the enemy death.
     */
    Optional<PowerUpType> getPowerUp();
}
