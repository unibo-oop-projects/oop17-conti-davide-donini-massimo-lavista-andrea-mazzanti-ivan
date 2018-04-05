package controller.input;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

import model.Model;
import model.entities.properties.DirectionX;
import model.entities.properties.DirectionY;

/**
 * This command allow at the spaceship to move or to stop.
 */
public class Move implements Command {

    private final CommandType commandType;

    /**
     * The constructor of the class Move.
     * 
     * @param command
     *                  the type
     */
    public Move(final CommandType command) {
        this.commandType = command;
    }

    @Override
    public final void execute(final Model model) {
        switch (this.commandType) {
            case UP:
                model.setSpaceshipDirectionY(DirectionY.UP);
                break;
            case DOWN:
                model.setSpaceshipDirectionY(DirectionY.DOWN);
                break;
            case LEFT:
                model.setSpaceshipDirectionX(DirectionX.LEFT);
                break;
            case RIGHT:
                model.setSpaceshipDirectionX(DirectionX.RIGHT);
                break;
            case STOP_UP:
                model.setSpaceshipDirectionY(DirectionY.STOP);
                break;
            case STOP_DOWN:
                model.setSpaceshipDirectionY(DirectionY.STOP);
                break;
            case STOP_RIGHT:
                model.setSpaceshipDirectionX(DirectionX.STOP);
                break;
            case STOP_LEFT:
                model.setSpaceshipDirectionX(DirectionX.STOP);
                break;
            case STOP_MOVEMENT:
                model.setSpaceshipDirectionX(DirectionX.STOP);
                model.setSpaceshipDirectionY(DirectionY.STOP);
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
