package controller.input;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

import model.Model;

/**
 * This command allow at the spaceship to move or to stop.
 */
public class Move implements Command {

    private static final double VELOCITY1_AXIS_X = -200.0;
    private static final double VELOCITY2_AXIS_X = 200.0;
    private static final double VELOCITY3_AXIS_X = 0.0;
    private static final double VELOCITY1_AXIS_Y = -200.0;
    private static final double VELOCITY2_AXIS_Y = 200.0;
    private static final double VELOCITY3_AXIS_Y = 0.0;

    private final CommandType commandType;

    /**
     * The constructor of the class Move.
     * 
     * @param command
     *                  the type of the command.
     */
    public Move(final CommandType command) {
        this.commandType = command;
    }

    @Override
    public final void execute(final Model model) {
        switch (this.commandType) {
            case UP:
                model.setSpaceshipVelocityY(VELOCITY1_AXIS_Y);
                break;
            case DOWN:
                model.setSpaceshipVelocityY(VELOCITY2_AXIS_Y);
                break;
            case LEFT:
                model.setSpaceshipVelocityX(VELOCITY1_AXIS_X);
                break;
            case RIGHT:
                model.setSpaceshipVelocityX(VELOCITY2_AXIS_X);
                break;
            case STOP_UP:
                model.setSpaceshipVelocityY(VELOCITY3_AXIS_Y);
                break;
            case STOP_DOWN:
                model.setSpaceshipVelocityY(VELOCITY3_AXIS_Y);
                break;
            case STOP_RIGHT:
                model.setSpaceshipVelocityX(VELOCITY3_AXIS_X);
                break;
            case STOP_LEFT:
                model.setSpaceshipVelocityX(VELOCITY3_AXIS_X);
                break;
            case STOP_MOVEMENT:
                model.setSpaceshipVelocityX(VELOCITY3_AXIS_X);
                model.setSpaceshipVelocityY(VELOCITY3_AXIS_Y);
            default:
                break;
        }
    }

    @Override
    public final CommandType getCommandType() {
        return this.commandType;
    }

    @Override
    public final int hashCode() {
        return new HashCodeBuilder().append(this.commandType).toHashCode();
    }

    @Override
    public final boolean equals(final Object obj) {
        if (obj instanceof Move) {
            final Move other = (Move) obj;
            return new EqualsBuilder().append(this.commandType, other.commandType).isEquals();
        }
        return false;
    } 
}
