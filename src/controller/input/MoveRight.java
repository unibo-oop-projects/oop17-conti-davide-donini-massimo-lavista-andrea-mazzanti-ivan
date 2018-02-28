package controller.input;

/**
 * This command allow at the spaceship of moves to the right.
 */
public class MoveRight extends AbstractMovementCommand {

    private static final double VELOCITY_AXIS_X_SPACESHIP = 2.0;
    private static final double VELOCITY_AXIS_Y_SPACESHIP = 0.0;

    @Override
    protected double getVelocityAxisX() {
        return VELOCITY_AXIS_X_SPACESHIP;
    }

    @Override
    protected double getVelocityAxisY() {
        return VELOCITY_AXIS_Y_SPACESHIP;
    }

}
