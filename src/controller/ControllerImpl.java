package controller;

import java.util.LinkedList;
import java.util.Optional;
import java.util.concurrent.Semaphore;

import controller.input.Command;
import model.Model;
import model.ModelImpl;
import utility.StaticUtilities;
import view.View;
import view.ViewImpl;

/**
 * 
 * This class represents the controller.
 * 
 */
public final class ControllerImpl implements Controller {

    private static final int GREEN_SEMAPHORE = 1;
    private static final int PERIOD = 16;

    private final GameLoop gameLoop = new GameLoop();
    private final Model model;
    private final View view;
    private final Semaphore inputMutex;
    private final LinkedList<Command> commandList;

    /**
     * The constructor of the class GameLoop.
     */
    public ControllerImpl() {
        super();
        this.model = new ModelImpl(Optional.empty());
        this.view = new ViewImpl();
        System.out.println("controller contructor: " + this);
        this.view.setController(this);
        this.commandList = new LinkedList<>();
        this.inputMutex = new Semaphore(GREEN_SEMAPHORE);
        this.startApplication();
    }

    @Override
    public void stopGame() {
        this.gameLoop.stopGameLoop();
        this.view.stopViewRender();
    }

    @Override
    public void startGame() {
        this.model.init();
        this.gameLoop.start();
        this.view.startViewRender();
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

    private void startApplication() {
        this.view.viewLauncher();
    }

    private class GameLoop extends Thread {
        private volatile boolean running;

        GameLoop() {
            this.running = true;
        }

        public void run() {
            long lastTime = System.currentTimeMillis();
            while (this.running) {
                final long current = System.currentTimeMillis();
                final int elapsed = (int) (current - lastTime);
                processInput();
                model.update(elapsed);
                view.setStateModel(model.getEntities());
                StaticUtilities.waitForNextFrame(PERIOD, current);
                lastTime = current;
            }
        }

        public void stopGameLoop() {
            this.running = false;
        }

        @Override
        public void start() {
            this.running = true;
            super.start();
        }

    }

}
