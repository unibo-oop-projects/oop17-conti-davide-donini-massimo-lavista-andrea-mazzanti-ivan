package controller;

import java.util.LinkedList;
import java.util.Optional;
import java.util.concurrent.Semaphore;

import controller.input.Command;
import controller.input.CommandPressure;
import controller.input.CommandType;
import controller.input.MoveDown;
import controller.input.MoveLeft;
import controller.input.MoveRight;
import controller.input.MoveUp;
import controller.input.Shoot;
import controller.input.StopMovement;
import model.Model;
import model.ModelImpl;
import utility.StaticUtilities;
import view.View;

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
     * 
     * @param view
     *            game's view
     */
    public ControllerImpl(final View view) {
        super();
        this.model = new ModelImpl(Optional.empty());
        this.view = view;
        this.view.setGlobalData(this.model.getGlobalData());
        this.commandList = new LinkedList<>();
        this.inputMutex = new Semaphore(GREEN_SEMAPHORE);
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
        this.view.setStateGame(this.model.getEntities(), this.model.getGameData());
        this.view.startViewRender();
    }

    @Override
    public void notifyCommand(final CommandType commandType, final CommandPressure pressure) {
        Optional<Command> command = Optional.empty();
        if (pressure == CommandPressure.NEUTRAL) {
            command = Optional.of(new Shoot());
        } else if (pressure == CommandPressure.DOWN) {
            command = Optional.of(new StopMovement());
        } else if (pressure == CommandPressure.UP) {
            if (commandType == CommandType.MOVE_DOWN) {
                command = Optional.of(new MoveDown());
            } else if (commandType == CommandType.MOVE_UP) {
                command = Optional.of(new MoveUp());
            } else if (commandType == CommandType.MOVE_RIGHT) {
                command = Optional.of(new MoveRight());
            } else if (commandType == CommandType.MOVE_LEFT) {
                command = Optional.of(new MoveLeft());
            }
        }
        command.ifPresent(c -> {
            try {
                this.inputMutex.acquire();
                this.commandList.add(c);
                this.inputMutex.release();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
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

    private class GameLoop extends Thread {
        private volatile boolean running;

        GameLoop() {
            super();
            this.running = true;
        }

        public void run() {
            long lastTime = System.currentTimeMillis();
            while (this.running) {
                final long current = System.currentTimeMillis();
                final int elapsed = (int) (current - lastTime);
                processInput();
                model.update(elapsed);
                view.setStateGame(model.getEntities(), model.getGameData());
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
