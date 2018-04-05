package controller.input;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

import model.Model;
import model.entities.properties.Direction;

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
                model.setSpaceshipDirectionY(Direction.UP);
                break;
            case DOWN:
                model.setSpaceshipDirectionY(Direction.DOWN);
                break;
            case LEFT:
                model.setSpaceshipDirectionX(Direction.LEFT);
                break;
            case RIGHT:
                model.setSpaceshipDirectionX(Direction.RIGHT);
                break;
            case STOP_UP:
                model.setSpaceshipDirectionY(Direction.STOP);
                break;
            case STOP_DOWN:
                model.setSpaceshipDirectionY(Direction.STOP);
                break;
            case STOP_RIGHT:
                model.setSpaceshipDirectionX(Direction.STOP);
                break;
            case STOP_LEFT:
                model.setSpaceshipDirectionX(Direction.STOP);
                break;
            case STOP_MOVEMENT:
                model.setSpaceshipDirectionX(Direction.STOP);
                model.setSpaceshipDirectionY(Direction.STOP);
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
