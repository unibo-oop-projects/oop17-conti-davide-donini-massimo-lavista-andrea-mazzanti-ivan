package model.entities;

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
     *                  the radius of the circle.
     */

    public Circle(final double radius) {
        this.radius = radius;
    }

    /**
     *
     * @return the radius of the circle
     */

    public double getRadius() {
        return this.radius;
    }

    /**
     * @return the description of the circle
     */
    @Override
    public String toString() {
            return "Circle[radius: " + this.radius + "]";
    }

}
