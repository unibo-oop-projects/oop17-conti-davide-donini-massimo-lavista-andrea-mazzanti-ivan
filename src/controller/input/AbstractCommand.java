package controller.input;

import model.Model;
import model.entities.Spaceship;
import model.entities.VelocityImpl;

/**
 * This class factories the common method between the commands.
 */
public class AbstractCommand implements Command {

    private final double velocityAxisX;
    private final double velocityAxisY;

    /**
     * The constructor of the abstract class AbstractCommand.
     * @param velocityAxisX
     *                          Spaceship's velocity on the axis x.
     * @param velocityAxisY
     *                          Spaceship's velocity on the axis y.
     */
    public AbstractCommand(final double velocityAxisX, final double velocityAxisY) {
        this.velocityAxisX = velocityAxisX;
        this.velocityAxisY = velocityAxisY;
    }

    @Override
    public void execute(final Model model) {
            final Spaceship spaceship = model.getSpaceship();
            if (spaceship.getVelocity().getX() != this.velocityAxisX 
                    && spaceship.getVelocity().getY() != this.velocityAxisY) {
                spaceship.setVelocity(new VelocityImpl(this.velocityAxisX, this.velocityAxisY));
            }
    }

}
