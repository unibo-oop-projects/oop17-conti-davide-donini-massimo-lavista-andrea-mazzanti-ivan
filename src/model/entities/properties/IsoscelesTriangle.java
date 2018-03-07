package model.entities.properties;

/**
 * This Class defines a isosceles triangle shape with its height and base.
 *
 */
public class IsoscelesTriangle implements Shape {

    private final double height;
    private final double base;

    /**
     * Constructs a new Shape.
     * 
     * @param height
     *                  the height of the isosceles triangle.
     * @param base
     *                  the base of the isosceles triangle.
     */
    public IsoscelesTriangle(final double height, final double base) {
        super();
        this.height = height;
        this.base = base;
    }

    /**
     * 
     * @param isoscelesTriangle that will be copied.
     */
    public IsoscelesTriangle(final IsoscelesTriangle isoscelesTriangle) {
        this.height = isoscelesTriangle.getHeight();
        this.base = isoscelesTriangle.getBase();
    }

    /**
    *
    * @return the height of the isosceles triangle.
    */
    public double getHeight() {
        return height;
    }

    /**
    *
    * @return the width of the isosceles triangle.
    */
    public double getBase() {
        return base;
    }

    /**
     * @return the description of the right-angled triangle.
     */
    @Override
    public String toString() {
            return "IsoscelesTriangle[height: " + (this.height > 0 ? this.height : -this.height) + ", width: " + (this.base > 0 ? this.base : -this.base) + "]";
    }

    @Override
    public final Shape copy() {
        return new IsoscelesTriangle(this);
    }

}
