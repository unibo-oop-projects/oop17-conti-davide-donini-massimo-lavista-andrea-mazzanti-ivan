package controller;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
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

    private GameLoop gameLoop;
    private final Model model;
    private final View view;
    private final Semaphore inputMutex;
    private final Set<Command> commandList;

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
        this.commandList = new HashSet<>();
        this.inputMutex = new Semaphore(GREEN_SEMAPHORE);
    }

    @Override
    public void initGame() {
        this.model.initGame();
        gameLoop = new GameLoop();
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
    public void resumeGame() {
        this.gameLoop.resumeGame();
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
            case PAUSE:
                this.stopGame();
                this.view.getSceneFactory().openPauseScene();
                break;
            default:
                break;
            }
            break;
        case RELEASE:
            switch (commandType) {
            case STOP_MOVEMENT:
                this.deleteCommands(new HashSet<Command>(Arrays.asList(new MoveDown(), new MoveUp(),
                        new MoveLeft(), new MoveRight())));
                command = Optional.of(new StopMovement());
                break;
            case STOP_SHOOT:
                this.deleteCommands(new HashSet<>(Arrays.asList(new Shoot())));
                break;
            default:
                break;
            }
        default:
            break;
        }
        command.ifPresent(c -> {
            try {
                this.inputMutex.acquire();
                if (!this.commandList.contains(c)) {
                    this.commandList.add(c);
                }
                this.inputMutex.release();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
    }

    private void deleteCommands(final Set<Command> commands) {
        try {
            this.inputMutex.acquire();
            commands.stream().forEach(c -> this.commandList.remove(c));
            this.inputMutex.release();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    private void setMenuGlobalData() {
        this.view.setAchievements(this.model.getAchievements());
        this.view.setHighScores(this.model.getHighScores());
    }

    private void endGame() {
        //TODO eventually ask to player his name
        this.model.endGame(Optional.ofNullable("Player"));
        this.setMenuGlobalData();
        this.view.closeGame();
        this.stopGame();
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
                    ControllerImpl.this.commandList.stream().forEach(c -> c.execute(model));
                    ControllerImpl.this.commandList.remove(new StopMovement());
                }
                ControllerImpl.this.inputMutex.release();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        public void stopGameLoop() {
            this.running = false;
            this.suspend();
        }

        public void resumeGame() {
            this.running = true;
            super.resume();
        }

        @Override
        public void start() {
            this.running = true;
            super.start();
        }

    }

}
