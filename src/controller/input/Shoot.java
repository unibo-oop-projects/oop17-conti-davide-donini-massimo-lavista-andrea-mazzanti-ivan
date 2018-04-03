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

}
