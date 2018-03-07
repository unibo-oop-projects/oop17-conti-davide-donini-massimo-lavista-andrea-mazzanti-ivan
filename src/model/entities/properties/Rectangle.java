package model.entities.properties;

/**
 * This Class defines a rectangle shape with its height and width.
 *
 */

public class Rectangle implements Shape {

    private final double height;
    private final double width;

    /**
     * Constructs a new Shape.
     * 
     * @param height
     *            the height of the rectangle.
     * @param width
     *            the width of the rectangle
     */

    public Rectangle(final double height, final double width) {
        this.height = height;
        this.width = width;
    }

    /**
     * 
     * @param rectangle
     *            to clone
     */
    public Rectangle(final Rectangle rectangle) {
        this.height = rectangle.getHeight();
        this.width = rectangle.getWidth();
    }

    /**
     *
     * @return the height of the rectangle.
     */
    public double getHeight() {
        return this.height;
    }

    /**
     *
     * @return the width of the rectangle.
     */
    public double getWidth() {
        return this.width;
    }

    @Override
    public final Shape copy() {
        return new Rectangle(this);
    }

    @Override
    public final int hashCode() {
        final int prime = 31;
        int result = 1;
        long temp;
        temp = Double.doubleToLongBits(height);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        temp = Double.doubleToLongBits(width);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        return result;
    }

    @Override
    public final boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Rectangle other = (Rectangle) obj;
        if (Double.doubleToLongBits(height) != Double.doubleToLongBits(other.height)) {
            return false;
        }
        return Double.doubleToLongBits(width) == Double.doubleToLongBits(other.width);
    }

    /**
     * @return the description of the rectangle
     */
    @Override
    public String toString() {
        return "Rectangle[height: " + this.height + ", width: " + this.width + "]";
    }
}
