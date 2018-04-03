package controller.input;

import model.Model;

/**
 * This command allow at the spaceship of shoot.
 */
public class Shoot implements Command {

    private final CommandType commandType = CommandType.SHOOT;

    @Override
    public final void execute(final Model model) {
        model.spaceshipShoot();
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
        final Shoot other = (Shoot) obj;
        return this.commandType != other.commandType ? false : true;
    } 
}
