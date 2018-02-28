package controller.input;

import model.Model;
import model.entities.Spaceship;
import model.entities.VelocityImpl;

/**
 * This class factories the common method between the movement commands.
 */
public abstract class AbstractMovementCommand implements Command {

    @Override
    public void execute(final Model model) {
            final Spaceship spaceship = model.getSpaceship();
            if (spaceship.getVelocity().getX() != this.getVelocityAxisX()
                    && spaceship.getVelocity().getY() != this.getVelocityAxisY()) {
                spaceship.setVelocity(new VelocityImpl(this.getVelocityAxisX(), this.getVelocityAxisY()));
            }
    }

    /**
     * @return the velocity on the axis x.
     */
    protected abstract double getVelocityAxisX();

    /**
     * @return the velocity on the axis y.
     */
    protected abstract double getVelocityAxisY();

}
