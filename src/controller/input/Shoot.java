package controller.input;

import model.Model;
import model.entities.Spaceship;

/**
 * This command allow at the spaceship of shoot.
 */
public class Shoot implements Command {

    @Override
    public void execute(final Model model) {
        final Spaceship spaceship = model.getSpaceship();
        if (spaceship.canShoot()) {
            //model.getBullets().addAll(spaceship.shoot());
        }
    }

}
