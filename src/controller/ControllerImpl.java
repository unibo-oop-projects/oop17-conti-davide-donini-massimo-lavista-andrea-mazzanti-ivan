package controller;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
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
import model.data.GlobalData;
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
    private static final String USER_NAME = System.getProperty("user.name");
    private static final String USER_HOME = System.getProperty("user.home");
    private static final String STORED_DATA_FILE_NAME = "MagnumChaosStoredData";
    private static final String STORED_DATA_FILE_PATH = USER_HOME + File.separator + STORED_DATA_FILE_NAME;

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
        this.model = new ModelImpl(this.readGlobalDataFromFile());
        this.view = view;
        this.setMenuGlobalData(this.model.getGlobalData());
        this.commandList = new HashSet<>();
        this.inputMutex = new Semaphore(GREEN_SEMAPHORE);
    }

    @Override
    public void initGame() {
        this.model.initGame();
        this.view.setStateGame(this.model.getEntities(), this.model.getGameData());
    }

    @Override
    public void startGame() {
        this.gameLoop = new GameLoop();
        this.gameLoop.start();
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
                this.deleteCommands(new HashSet<Command>(
                        Arrays.asList(new MoveDown(), new MoveUp(), new MoveLeft(), new MoveRight())));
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

    private Optional<GlobalData> readGlobalDataFromFile() {
        try (ObjectInputStream in = new ObjectInputStream(new BufferedInputStream(new FileInputStream(STORED_DATA_FILE_PATH)))) {
            return Optional.of((GlobalData) in.readObject());
        } catch (FileNotFoundException e) {
            return Optional.empty();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    private void writeGlobalDataFromFile(final GlobalData globalData) {
        final File outputFile = new File(STORED_DATA_FILE_PATH);
        try {
            outputFile.createNewFile();
        } catch (IOException e1) {
            e1.printStackTrace();
        }
        try (ObjectOutputStream out = new ObjectOutputStream(
                new BufferedOutputStream(new FileOutputStream(outputFile)))) {
            out.writeObject(globalData);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void setMenuGlobalData(final GlobalData globalData) {
        this.view.setAchievements(globalData.getAchievements());
        this.view.setHighScores(globalData.getHighScores());
    }

    private void endGame() {
        // TODO eventually ask to player his name
        this.model.endGame(Optional.ofNullable(USER_NAME));
        final GlobalData globalData = this.model.getGlobalData();
        this.setMenuGlobalData(globalData);
        writeGlobalDataFromFile(globalData);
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
        }

        @Override
        public void start() {
            this.running = true;
            super.start();
        }

    }

}
