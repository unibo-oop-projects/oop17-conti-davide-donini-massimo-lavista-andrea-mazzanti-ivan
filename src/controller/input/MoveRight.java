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

    @Override
    public final int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((this.commandType == null) ? 0 : this.commandType.hashCode());
        return result;
    }

    @Override
    public final boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final MoveRight other = (MoveRight) obj;
        return this.commandType != other.commandType ? false : true;
    }
}
