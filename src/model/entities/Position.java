package model.entities;

/**
 * Class that represent the entity's position in the game.
 */
public interface Position {

    /**
     * @param v
     *        The velocity of the entity.
     */
    void sum(Velocity v);
}
