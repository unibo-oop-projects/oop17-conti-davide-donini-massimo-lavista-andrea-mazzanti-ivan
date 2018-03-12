package controller;

import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Semaphore;

import controller.input.Command;
import model.Model;
import model.entities.ViewEntity;
import view.render.ViewRender;

/**
 * 
 * This class represents the controller.
 * 
 */
public class GameLoop extends Thread implements Controller {

    private static final int GREEN_SEMAPHORE = 1;
    private static final int PERIOD = 16;

    private final ViewRender view;
    private final Model model;
    private final Semaphore inputMutex;
    private volatile boolean running;
    private final LinkedList<Command> commandList;

    /**
     * The constructor of the class GameLoop.
     * 
     * @param view
     *          the view of the application.
     */
    public GameLoop(final ViewRender view) {
        this.view = view;
        /*TODO LAVISTA ANDREA
        this.model = new ModelImpl();
        */
        this.commandList = new LinkedList<>();
        this.inputMutex = new Semaphore(GREEN_SEMAPHORE);
        this.running = true;
        super.start();
    }

    @Override
    public final void run() {
        long lastTime = System.currentTimeMillis();
        while (this.running) {
                long current = System.currentTimeMillis();
                int elapsed = (int) (current - lastTime);
                this.processInput();
                this.model.update(elapsed);
                final List<ViewEntity> stateModel = this.model.getEntities();
                this.view.setStateModel(stateModel);
                this.waitForNextFrame(current);
                lastTime = current;
        }
    }

    private void waitForNextFrame(final long current) {
        final long dt = System.currentTimeMillis() - current;
        if (dt < PERIOD) {
            try {
                Thread.sleep(PERIOD - dt);
            } catch (final Exception e) {
                e.printStackTrace();
            }
        }
}

    @Override
    public final synchronized void stopGameLoop() {
        this.running = false;
    }

    @Override
    public final synchronized void resumeGameLoop() {
        if (!this.running) {
            this.running = true;
            super.start();
        }
    }

    @Override
    public void notifyCommand() {
        // TODO Auto-generated method stub
        //Sincronizzare con il semaforo 'inputMutex'
        /*
         * Verifico che comando è(moveUp,MoveDown, ecc..)
         * inputMutex.aquire();
         * this.commandList.add(cmd);
         * inputMutex.release();
         * 
         * */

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

}
