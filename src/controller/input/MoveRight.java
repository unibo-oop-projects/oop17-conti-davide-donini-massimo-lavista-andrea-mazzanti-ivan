package controller.input;

import model.Model;

/**
 * This command allow at the spaceship of moves to the right.
 */
public class MoveRight implements Command {

    private static final double VELOCITY_AXIS_X = 200.0;
    private static final double VELOCITY_AXIS_Y = 0.0;

    private final CommandType commandType = CommandType.RIGHT;

    @Override
    public final void execute(final Model model) {
        model.setSpaceshipVelocity(VELOCITY_AXIS_X, VELOCITY_AXIS_Y);
    }

    @Override
    public final CommandType getCommandType() {
        return this.commandType;
    }

}
