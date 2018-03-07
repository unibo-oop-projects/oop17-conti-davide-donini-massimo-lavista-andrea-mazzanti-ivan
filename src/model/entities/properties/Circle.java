package model.entities.properties;

/**
 * This Class defines a circle shape with its radius.
 *
 */

public class Circle implements Shape {

    private final double radius;

    /**
     * Constructs a new Shape.
     * 
     * @param radius
     *            the radius of the circle.
     */

    public Circle(final double radius) {
        this.radius = radius;
    }

    /**
     * 
     * @param circle
     *            to clone
     */
    public Circle(final Circle circle) {
        this.radius = circle.getRadius();
    }

    /**
     *
     * @return the radius of the circle
     */

    public double getRadius() {
        return this.radius;
    }

    @Override
    public final Shape copy() {
        return new Circle(this);
    }

    @Override
    public final int hashCode() {
        final int prime = 31;
        int result = 1;
        long temp;
        temp = Double.doubleToLongBits(radius);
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
        final Circle other = (Circle) obj;
        return Double.doubleToLongBits(radius) == Double.doubleToLongBits(other.radius);
    }

    /**
     * @return the description of the circle
     */
    @Override
    public String toString() {
        return "Circle[radius: " + this.radius + "]";
    }

}
