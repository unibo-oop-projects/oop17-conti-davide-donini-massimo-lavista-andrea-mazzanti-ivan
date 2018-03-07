package controller.input;

import model.Model;

/**
 * This command allow at the spaceship of shoot.
 */
public class Shoot implements Command {

    @Override
    public final void execute(final Model model) {
        model.spaceshipShoot();
    }

}
