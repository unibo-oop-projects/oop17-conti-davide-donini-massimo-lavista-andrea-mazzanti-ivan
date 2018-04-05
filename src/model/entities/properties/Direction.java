package model.entities.properties;

/**
 * Enumeration used for the direction's entity.
 *
 */
public enum Direction {

    /**
     * Up.
     */
    UP(-1),
    /**
     * Down.
     */
    DOWN(1),
    /**
     * Right.
     */
    RIGHT(1),
    /**
     * Left.
     */
    LEFT(-1),
    /**
     * Stop.
     */
    STOP(0);

    private final Integer direction;

    /**
     * 
     * @param x
     *          indicate if the direction is positive or negative.
     */
    Direction(final Integer direction) {
        this.direction = direction;
    }

    /**
     * 
     * @return the direction is positive or negative
     */
    public Integer geDirection() {
        return this.direction;
    }
}
