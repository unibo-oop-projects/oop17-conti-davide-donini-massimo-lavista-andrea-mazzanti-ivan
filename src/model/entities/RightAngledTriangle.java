package model.entities;

/**
 * This Class defines a right-angled triangle shape with its height and base.
 *
 */
public class RightAngledTriangle implements Shape {

    private final double height;
    private final double base;

    /**
     * Constructs a new Shape.
     * 
     * @param height
     *                  the height of the right-angled triangle.
     * @param base
     *                  the base of the right-angled triangle.
     */
    public RightAngledTriangle(final double height, final double base) {
        super();
        this.height = height;
        this.base = base;
    }

    /**
    *
    * @return the height of the right-angled triangle.
    */
    public double getHeight() {
        return height;
    }

    /**
    *
    * @return the width of the right-angled triangle.
    */
    public double getBase() {
        return base;
    }

    /**
     * @return the description of the right-angled triangle.
     */
    @Override
    public String toString() {
            return "RightAngledTriangle[height: " + (this.height > 0 ? this.height : -this.height) + ", width: " + (this.base > 0 ? this.base : -this.base) + "]";
    }

}
