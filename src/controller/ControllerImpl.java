package controller;

import java.util.LinkedList;
import java.util.Optional;
import java.util.concurrent.Semaphore;

import controller.input.Command;
import model.Model;
import model.ModelImpl;
import utility.StaticUtilities;
import view.render.RenderNodesImpl;
import view.render.ViewRender;
import view.render.ViewRenderImpl;

/**
 * 
 * This class represents the controller.
 * 
 */
public final class ControllerImpl extends Thread implements Controller {

    private static final int GREEN_SEMAPHORE = 1;
    private static final int PERIOD = 16;

    private ViewRender view;
    private Model model;
    private final Semaphore inputMutex;
    private volatile boolean running;
    private final LinkedList<Command> commandList;

    /**
     * The constructor of the class GameLoop.
     */
    public ControllerImpl() {
        super();
        this.model = new ModelImpl(Optional.empty());
        this.commandList = new LinkedList<>();
        this.inputMutex = new Semaphore(GREEN_SEMAPHORE);

        this.openMenu();
    }

    @Override
    public void run() {
        long lastTime = System.currentTimeMillis();
        while (this.running) {
            final long current = System.currentTimeMillis();
            final int elapsed = (int) (current - lastTime);
            this.processInput();
            this.model.update(elapsed);
            this.view.setStateModel(this.model.getEntities());
            StaticUtilities.waitForNextFrame(PERIOD, current);
            lastTime = current;
        }
    }

    @Override
    public synchronized void stopGameLoop() {
        this.running = false;
        this.view.setRunning(false);
    }

    @Override
    public synchronized void startGameLoop() {
        if (!this.running && !this.view.isRunning()) {
            this.running = true;
            this.view.setRunning(true);
            super.start();
            this.view.render();
        }
    }

    @Override
    public void notifyCommand() {
        // TODO Auto-generated method stub
        // Sincronizzare con il semaforo 'inputMutex'
        /*
         * Verifico che comando è(moveUp,MoveDown, ecc..) inputMutex.aquire();
         * this.commandList.add(cmd); inputMutex.release();
         * 
         */

    }

    private void processInput() {
        try {
            this.inputMutex.acquire();
            if (!this.commandList.isEmpty()) {
                this.commandList.pop().execute(this.model);
            }
            this.inputMutex.release();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void openMenu() {
        new ViewInitImpl().viewLauncher();
    }

    @Override
    public void initRender() {
        new ViewRenderImpl(RenderNodesImpl.getRenderNodesImpl().getCanvas(),
                RenderNodesImpl.getRenderNodesImpl().getGameDataLabels());
    }

}
