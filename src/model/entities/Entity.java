package model.entities;

/**
 * An entity is a component of the game.
 */
public interface Entity {
    /**
     * 
     * @return entity's position
     */
    Position getPosition();

    /**
     * 
     * @return entity's velocity
     */
    Velocity getVelocity();

    /**
     * 
     * @return entity's shape
     */
    Shape getShape();
}
