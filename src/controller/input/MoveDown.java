package controller.input;

import model.Model;

/**
 * This command allow at the spaceship of moves downwards.
 */
public class MoveDown implements Command {

    private static final double VELOCITY_AXIS_X = 0.0;
    private static final double VELOCITY_AXIS_Y = 200.0;

    @Override
    public final void execute(final Model model) {
        model.setSpaceshipVelocity(VELOCITY_AXIS_X, VELOCITY_AXIS_Y);
    }

}
