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
        this.setMenuGlobalData();
        this.commandList = new LinkedList<>();
        this.inputMutex = new Semaphore(GREEN_SEMAPHORE);
    }

    @Override
    public void startGame() {
        this.model.initGame();
        this.gameLoop.start();
        this.view.setStateGame(this.model.getEntities(), this.model.getGameData());
        this.view.startViewRender();
    }

    @Override
    public void stopGame() {
        this.gameLoop.stopGameLoop();
        this.view.stopViewRender();
    }

    @Override
    public void notifyCommand(final CommandType commandType, final CommandPressure pressure) {
        Optional<Command> command = Optional.empty();
        switch (pressure) {
        case PRESS:
            switch (commandType) {
            case SHOOT:
                command = Optional.of(new Shoot());
                break;
            case DOWN:
                command = Optional.of(new MoveDown());
                break;
            case UP:
                command = Optional.of(new MoveUp());
                break;
            case RIGHT:
                command = Optional.of(new MoveRight());
                break;
            case LEFT:
                command = Optional.of(new MoveLeft());
                break;
            default:
                break;
            }
            break;
        case RELEASE:
            command = Optional.of(new StopMovement());
            break;
        default:
            break;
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

    private void setMenuGlobalData() {
        this.view.setAchievements(this.model.getAchievements());
        this.view.setHighScores(this.model.getHighScores());
    }

    private void endGame() {
        this.stopGame();
        //TODO eventually ask to player his name
        this.model.endGame(Optional.ofNullable("Player"));
        this.setMenuGlobalData();
        //TODO start view menu
    }

    private class GameLoop extends Thread {
        private volatile boolean running;

        GameLoop() {
            super();
            this.running = true;
        }

        public void run() {
            long lastTime = System.currentTimeMillis();
            while (this.running && !model.isGameOver()) {
                final long current = System.currentTimeMillis();
                final int elapsed = (int) (current - lastTime);
                processInput();
                model.update(elapsed);
                view.setStateGame(model.getEntities(), model.getGameData());
                StaticUtilities.waitForNextFrame(PERIOD, current);
                lastTime = current;
            }
            if (model.isGameOver()) {
                endGame();
            }
        }

        private void processInput() {
            try {
                ControllerImpl.this.inputMutex.acquire();
                if (!ControllerImpl.this.commandList.isEmpty()) {
                    ControllerImpl.this.commandList.pop().execute(ControllerImpl.this.model);
                }
                ControllerImpl.this.inputMutex.release();
            } catch (InterruptedException e) {
                e.printStackTrace();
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
