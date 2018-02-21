package model.entities;

/**
 * Class that represent the entity's position in the game.

 */
public class Position extends Pair<Double, Double> {

    /** 
     * Constructor that passes this entity's position parameters to the super-class.
     * @param x 
     *          This entity's position axis X
     * 
     * @param y 
     *          This entity's position axis Y
     */
    public Position(final double x, final double y) {
        super(x, y);
    }
}
