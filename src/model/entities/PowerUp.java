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
     * 
     * @return an object with only data necessary to draw power up in the view.
     */
    ViewEntity powerUpForView();

}
