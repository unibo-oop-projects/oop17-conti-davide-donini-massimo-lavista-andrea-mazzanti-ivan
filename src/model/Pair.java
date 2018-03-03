package model;

/**
 * 
 * A standard generic Pair<X,Y>, with getters, hashCode, equals, and toString
 * well implemented.
 * 
 * @param <X>
 *            type of first element
 * @param <Y>
 *            type of second element
 */
public final class Pair<X, Y> {

    private final X x;
    private final Y y;

    /**
     * 
     * @param x
     *            value to first element
     * @param y
     *            value to seconds element
     */
    public Pair(final X x, final Y y) {
        this.x = x;
        this.y = y;
    }

    /**
     * 
     * @return the first element
     */
    public X getX() {
        return x;
    }

    /**
     * 
     * @return the first element
     */
    public Y getY() {
        return y;
    }

}
