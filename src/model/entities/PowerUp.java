package model.entities;

/**
 * Represent the power up.
 */
public interface PowerUp extends Entity {
    /**
     * 
     * @return the type of the power up
     */
    PowerUpType getType();

    /**
     * Update the power up's status in the game.
     */
    void update();

    /**
     * 
     * @return an unmodifiable view of the specified power up. Attempts to modify
     *         the returned power up result in an UnsupportedOperationException.
     */
    PowerUp unmodifiablePowerUp();

}
