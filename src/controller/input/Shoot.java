package controller.input;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

import model.Model;

/**
 * This command allow at the spaceship of shoot.
 */
public class Shoot implements Command {

    private final CommandType commandType = CommandType.SHOOT;

    @Override
    public final void execute(final Model model) {
        model.setSpaceshipShoot(true);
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
        if (obj instanceof Shoot) {
            final Shoot other = (Shoot) obj;
            return new EqualsBuilder().append(this.commandType, other.commandType).isEquals();
        }
        return false;
    } 
}
