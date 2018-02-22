package model.entities;

/**
 * Class that represent the entity's position in the game.

 */
public class PositionImpl extends Pair<Double, Double> {

    /** 
     * Constructor that passes this entity's position parameters to the super-class.
     * @param x 
     *          This entity's position axis X
     * 
     * @param y 
     *          This entity's position axis Y
     */
    public PositionImpl(final double x, final double y) {
        super(x, y);
    }

    /**
     * @param v
     *        The velocity of the entity.
     */
    public void sum(final Velocity v) {
        super.setX(super.getX() + v.getX());
        super.setY(super.getY() + v.getY());
    }

}
