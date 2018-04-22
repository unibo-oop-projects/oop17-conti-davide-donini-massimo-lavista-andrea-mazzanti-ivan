package model.test;

import static org.junit.Assert.fail;

import org.junit.Test;

import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import model.manager.Collisions;

/**
 * 
 * Test for Collisions.
 *
 */
public class CollisionsTest {

    private static final double INITIAL_SHAPES_POSITION_X = 0.0;
    private static final double INITIAL_SHAPES_POSITION_Y = 0.0;

    private static final double OUT_CIRCLE_POSITION_X = 7.0;
    private static final double OUT_RECTANGLE_POSITION_X = 4.0;

    private static final double RECTANGLE_WIDTH = 3.0;
    private static final double RECTANGLE_HEIGHT = 2.0;
    private static final double RECTANGLE_DELTA_SHIFT = 0.1;
    private static final double CIRCLE_RADIUS = 3.0;
    private static final double CIRCLE2_RADIUS = 2.0;

    private final Circle circle = new Circle(INITIAL_SHAPES_POSITION_X, INITIAL_SHAPES_POSITION_Y, CIRCLE_RADIUS);
    private final Circle circle2 = new Circle(INITIAL_SHAPES_POSITION_X, INITIAL_SHAPES_POSITION_Y, CIRCLE2_RADIUS);
    private final Rectangle rectangle = new Rectangle(INITIAL_SHAPES_POSITION_X, INITIAL_SHAPES_POSITION_Y,
            RECTANGLE_WIDTH, RECTANGLE_HEIGHT);
    private final Rectangle rectangle2 = new Rectangle(INITIAL_SHAPES_POSITION_X, INITIAL_SHAPES_POSITION_Y,
            RECTANGLE_WIDTH, RECTANGLE_HEIGHT);

    /**
     * Tests the collisions between circles.
     */
    @Test
    public void testCirclesCollisions() {

        if (!Collisions.checkShapesIntersection(this.circle, this.circle2)) {
            fail("Shapes don't collide in the middle.");
        }

        this.circle2.setCenterX(this.circle.getRadius());
        this.circle2.setCenterY(this.circle.getRadius());
        if (!Collisions.checkShapesIntersection(this.circle, this.circle2)) {
            fail("Shapes don't collide in the bottom rith angle.");
        }

        this.circle2.setCenterY(-this.circle.getRadius());
        if (!Collisions.checkShapesIntersection(this.circle, this.circle2)) {
            fail("Shapes don't collide in the upper right angle.");
        }

        this.circle2.setCenterX(-this.circle.getRadius());
        this.circle2.setCenterY(this.circle.getRadius());
        if (!Collisions.checkShapesIntersection(this.circle, this.circle2)) {
            fail("Shapes don't collide in the bottom left angle.");
        }

        this.circle2.setCenterY(-this.circle.getRadius());
        if (!Collisions.checkShapesIntersection(this.circle, this.circle2)) {
            fail("Shapes don't collide in the upper left angle.");
        }

        this.circle2.setCenterX(OUT_CIRCLE_POSITION_X);
        this.circle2.setCenterY(this.circle.getCenterY());
        if (Collisions.checkShapesIntersection(this.circle, this.circle2)) {
            fail("Shapes must not collide here.");
        }
    }

    /**
     * Tests the Circle-Rectangle collisions.
     */
    @Test
    public void testCircleRectangleCollisions() {

        if (!Collisions.checkShapesIntersection(this.circle, this.rectangle)) {
            fail("Shapes don't collide in the middle.");
        }

        this.circle.setCenterX(this.rectangle.getWidth());
        this.circle.setCenterY(this.rectangle.getHeight());
        if (!Collisions.checkShapesIntersection(this.circle, this.rectangle)) {
            fail("Shapes don't collide in the bottom rith angle.");
        }

        this.circle.setCenterY(-this.rectangle.getHeight());
        if (!Collisions.checkShapesIntersection(this.circle, this.rectangle)) {
            fail("Shapes don't collide in the upper right angle.");
        }

        this.circle.setCenterX(this.rectangle.getX());
        this.circle.setCenterY(this.rectangle.getHeight());
        if (!Collisions.checkShapesIntersection(this.circle, this.rectangle)) {
            fail("Shapes don't collide in the bottom left angle.");
        }

        this.circle.setCenterY(-this.rectangle.getHeight());
        if (!Collisions.checkShapesIntersection(this.circle, this.rectangle)) {
            fail("Shapes don't collide in the upper left angle.");
        }

        this.circle.setCenterX(OUT_CIRCLE_POSITION_X);
        this.circle.setCenterY(this.rectangle.getY());
        if (Collisions.checkShapesIntersection(this.circle, this.rectangle)) {
            fail("Shapes must not collide here.");
        }
    }

    /**
     * Tests the collisions between rectangles.
     */
    @Test
    public void testRectanglesCollisions() {

        this.rectangle.setX(INITIAL_SHAPES_POSITION_X);
        this.rectangle.setY(INITIAL_SHAPES_POSITION_Y);
        this.rectangle2.setX(this.rectangle.getX());
        this.rectangle2.setY(this.rectangle.getY());
        if (!Collisions.checkShapesIntersection(this.rectangle, this.rectangle2)) {
            fail("Shapes don't collide in the middle.");
        }

        this.rectangle2.setX(this.rectangle.getWidth() - RECTANGLE_DELTA_SHIFT);
        this.rectangle2.setY(this.rectangle.getHeight() - RECTANGLE_DELTA_SHIFT);
        if (!Collisions.checkShapesIntersection(this.rectangle, this.rectangle2)) {
            fail("Shapes don't collide in the bottom rith angle.");
        }

        this.rectangle2.setY(-this.rectangle.getHeight() + RECTANGLE_DELTA_SHIFT);
        if (!Collisions.checkShapesIntersection(this.rectangle, this.rectangle2)) {
            fail("Shapes don't collide in the upper right angle.");
        }

        this.rectangle2.setX(this.rectangle.getX() - this.rectangle2.getWidth() + RECTANGLE_DELTA_SHIFT);
        this.rectangle2.setY(this.rectangle.getHeight() - RECTANGLE_DELTA_SHIFT);
        if (!Collisions.checkShapesIntersection(this.rectangle, this.rectangle2)) {
            fail("Shapes don't collide in the bottom left angle.");
        }

        this.rectangle2.setY(-this.rectangle.getHeight() + RECTANGLE_DELTA_SHIFT);
        if (!Collisions.checkShapesIntersection(this.rectangle, this.rectangle2)) {
            fail("Shapes don't collide in the upper left angle.");
        }

        this.rectangle2.setX(OUT_RECTANGLE_POSITION_X);
        this.rectangle2.setY(this.rectangle.getY());
        if (Collisions.checkShapesIntersection(this.rectangle, this.rectangle2)) {
            fail("Shapes must not collide here.");
        }
    }
}
