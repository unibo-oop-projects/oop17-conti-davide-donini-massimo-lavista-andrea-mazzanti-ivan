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

    private final Integer unitVector;

    /**
     * 
     * @param x
     *          indicate if the direction is positive or negative.
     */
    Direction(final Integer unitVector) {
        this.unitVector = unitVector;
    }

    /**
     * 
     * @return the direction is positive or negative
     */
    public Integer getUnitVector() {
        return this.unitVector;
    }
}
