package model.entities.properties;

/**
 * 
 * Defines the direction's entity.
 *
 */
public final class DirectionImpl implements Direction {

    private DirectionX x = DirectionX.STOP;
    private DirectionY y = DirectionY.STOP;

    @Override
    public void setDirectionX(final DirectionX x) {
        this.x = x;
    }
    @Override
    public void setDirectionX(final DirectionY y) {
        this.y = y;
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
