package model.entities;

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
     *                  the height of the rectangle.
     * @param width
     *                  the width of the rectangle
     */

    public Rectangle(final double height, final double width) {
        this.height = height;
        this.width = width;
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

    /**
     * @return the description of the rectangle
     */
    @Override
    public String toString() {
            return "Rectangle[height: " + this.height + ", width: " + this.width + "]";
    }
}
