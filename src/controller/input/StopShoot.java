package controller.input;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

import model.Model;

/**
 * This command allow at the spaceship to stop of shoot.
 */
public class StopShoot implements Command {

    private final CommandType commandType = CommandType.STOP_SHOOT;

    @Override
    public final void execute(final Model model) {
        model.setSpaceshipShoot(false);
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
        if (obj instanceof StopShoot) {
            final StopShoot other = (StopShoot) obj;
            return new EqualsBuilder().append(this.commandType, other.commandType).isEquals();
        }
        return false;
    }
}
