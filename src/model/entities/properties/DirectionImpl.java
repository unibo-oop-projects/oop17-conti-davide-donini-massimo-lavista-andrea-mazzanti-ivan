package model.entities.properties;

/**
 * 
 * Defines the direction's entity.
 *
 */
public final class DirectionImpl implements Direction {

    private DirectionX x = DirectionX.STOP;
    private DirectionY y = DirectionY.STOP;

    /**
     * The first constructor of the class DirectionImpl.
     */
    public DirectionImpl() {
        this(DirectionX.STOP, DirectionY.STOP);
    }

    /**
     * 
     * The second constructor of the class DirectionImpl.
     * 
     * @param x
     *          The x direction.
     * @param y
     *          The y direction.
     */
    public DirectionImpl(final DirectionX x, final DirectionY y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public Direction setDirectionX(final DirectionX x) {
        return new DirectionImpl(x, this.y);
    }

    @Override
    public Direction setDirectionY(final DirectionY y) {
        return new DirectionImpl(this.x, y);
    }
    @Override
    public DirectionX getDirectionX() {
        return this.x;
    }
    @Override
    public DirectionY getDirectionY() {
        return this.y;
    }
}
