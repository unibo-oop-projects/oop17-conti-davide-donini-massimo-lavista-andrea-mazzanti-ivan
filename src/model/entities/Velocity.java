package model.entities;

/**
 * Class that represent the entity's velocity in the game.
 */
public interface Velocity {

    /**
     * @param v
     *          the velocity of the entity
     * @return new velocity
     */
    Velocity sum(Velocity v);

    /**
     * @return the velocity of the entity
     */
    double module();

    /**
     * @param fact
     *          use to computer a new velocity
     * @return new velocity
     */
    Velocity mul(double fact);

    /**
     * Getter position axis x.
     *
     * @return the position axis x.
     */
    double getX();

    /**
     * Getter position axis y.
     *
     * @return the position axis y.
     */
    double getY();

}
