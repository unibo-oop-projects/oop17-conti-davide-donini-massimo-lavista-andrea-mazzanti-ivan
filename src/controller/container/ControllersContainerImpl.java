package controller.container;

import controller.Controller;

/**
 * 
 * Contains the Game's Controllers instances.
 *
 */
public final class ControllersContainerImpl implements ControllersContainer {

    private static final ControllersContainerImpl SINGLETON = new ControllersContainerImpl();
    private Controller controller;

    private ControllersContainerImpl() {
    }

    /**
     * Gets the singleton of this Class.
     * 
     * @return the ControllersContainerImpl instance.
     */
    public static ControllersContainerImpl getControllersContainerImpl() {
        return SINGLETON;
    }

    @Override
    public void setController(final Controller controller) {
        this.controller = controller;
    }

    @Override
    public Controller getController() {
        return this.controller;
    }

}
