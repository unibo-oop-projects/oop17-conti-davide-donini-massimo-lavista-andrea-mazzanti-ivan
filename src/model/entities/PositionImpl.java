package model.entities;

/**
 * Class that represent the entity's position in the game.
 */
public class PositionImpl implements Position {

    private final double x;
    private final double y;

    /** 
     * Constructor that passes this entity's position parameters to the super-class.
     * @param x 
     *          This entity's position axis X
     * 
     * @param y 
     *          This entity's position axis Y
     */
    public Position(final double x, final double y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public Position sum(final Velocity v) {
        return new Position(x + v.getX(), y + v.getY());
    }

    @Override
    public Velocity sub(final Position p) {
        return new Velocity(x - v.getX(), y - v.getY());
    }

    @Override
    public double getX() {
        return this.x;
    }

    @Override
    public double getY() {
        return this.y;
    }

}
