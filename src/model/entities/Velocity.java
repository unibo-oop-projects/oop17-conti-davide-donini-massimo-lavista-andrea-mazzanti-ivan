package model.entities;

/**
 * Class that represent the entity's velocity in the game.

 */
public class Velocity extends Pair<Double, Double> {

    /** 
     * Constructor that passes this entity's velocity parameters to the super-class.
     * @param x 
     *          This entity's velocity axis X
     * 
     * @param y 
     *          This entity's velocity axis Y
     */
    public Velocity(final double x, final double y) {
        super(x, y);
    }
}
