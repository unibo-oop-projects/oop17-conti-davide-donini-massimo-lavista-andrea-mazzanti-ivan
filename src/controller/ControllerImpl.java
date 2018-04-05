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
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Semaphore;

import controller.input.Command;
import controller.input.CommandPressure;
import controller.input.CommandType;
import controller.input.Move;
import controller.input.Shoot;
import controller.input.StopShoot;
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
    private final LinkedList<Command> commandList;
    private final Set<Command> pressedKeys;

    /**
     * The constructor of the class GameLoop.
     * 
     * @param view
     *            game's view
     */
    public ControllerImpl(final View view) {
        super();
        this.model = new ModelImpl(Optional.of((GlobalData) this.readFromFile(STORED_DATA_FILE_PATH).get()));
        this.view = view;
        this.setMenuGlobalData(this.model.getGlobalData());
        this.commandList = new LinkedList<>();
        this.pressedKeys = new HashSet<>();
        this.inputMutex = new Semaphore(GREEN_SEMAPHORE);
        this.loadImage();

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
        final List<Optional<Command>> commands = new ArrayList<>();
        switch (pressure) {
        case PRESS:
            switch (commandType) {
            case SHOOT:
                commands.add(this.addCommand(CommandType.SHOOT));
                break;
            case DOWN:
                commands.add(this.addCommand(CommandType.DOWN));
                break;
            case UP:
                commands.add(this.addCommand(CommandType.UP));
                break;
            case RIGHT:
                commands.add(this.addCommand(CommandType.RIGHT));
                break;
            case LEFT:
                commands.add(this.addCommand(CommandType.LEFT));
                break;
            case PAUSE:
                this.clearInput();
                this.stopGame();
                this.view.getSceneFactory().openPauseScene();
                break;
            default:
                break;
            }
            break;
        case RELEASE:
            switch (commandType) {
            case STOP_UP:
                this.pressedKeys.remove(new Move(CommandType.UP));
                commands.addAll(this.deleteMovement(CommandType.STOP_UP));
                break;
            case STOP_DOWN:
                this.pressedKeys.remove(new Move(CommandType.DOWN));
                commands.addAll(this.deleteMovement(CommandType.STOP_DOWN));
                break;
            case STOP_LEFT:
                this.pressedKeys.remove(new Move(CommandType.LEFT));
                commands.addAll(this.deleteMovement(CommandType.STOP_LEFT));
                break;
            case STOP_RIGHT:
                this.pressedKeys.remove(new Move(CommandType.RIGHT));
                commands.addAll(this.deleteMovement(CommandType.STOP_RIGHT));
                break;
            case STOP_SHOOT:
                this.pressedKeys.remove(new Shoot());
                commands.add(Optional.of(new StopShoot()));
                break;
            default:
                break;
            }
        default:
            break;
        }
        commands.forEach(command -> command.ifPresent(c -> {
            try {
                this.inputMutex.acquire();
                if (!this.commandList.contains(c)) {
                    this.commandList.add(c);
                }
                this.inputMutex.release();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }));
    }

    private void loadImage() {
        try {
            Class.forName("model.entities.properties.EntityType");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private Optional<Command> getMovement() {
        return pressedKeys.contains(new Move(CommandType.DOWN)) ? Optional.of(new Move(CommandType.DOWN))
                : pressedKeys.contains(new Move(CommandType.UP)) ? Optional.of(new Move(CommandType.UP))
                        : pressedKeys.contains(new Move(CommandType.RIGHT)) ? Optional.of(new Move(CommandType.RIGHT))
                                : pressedKeys.contains(new Move(CommandType.LEFT))
                                        ? Optional.of(new Move(CommandType.LEFT))
                                        : Optional.empty();
    }

    private Optional<Command> addCommand(final CommandType commandType) {
        if (commandType == CommandType.SHOOT && !this.pressedKeys.contains(new Shoot())) {
            this.pressedKeys.add(new Shoot());
            return Optional.of(new Shoot());
        } else if (!this.pressedKeys.contains(new Move(commandType))) {
            this.pressedKeys.add(new Move(commandType));
            return Optional.of(new Move(commandType));
        }
        return Optional.empty();
    }

    private List<Optional<Command>> deleteMovement(final CommandType commandType) {
        final List<Optional<Command>> commands = new ArrayList<>();
        if (pressedKeys.isEmpty() || (pressedKeys.size() == 1 && pressedKeys.contains(new Shoot()))) {
            commands.add(Optional.of(new Move(CommandType.STOP_MOVEMENT)));
        } else {
            commands.add(Optional.of(new Move(commandType)));
            commands.add(this.getMovement());
        }
        return commands;
    }

    private void clearInput() {
        this.pressedKeys.clear();
        try {
            this.inputMutex.acquire();
            this.commandList.clear();
            this.commandList.add(new Move(CommandType.STOP_MOVEMENT));
            this.commandList.add(new StopShoot());
            this.inputMutex.release();
        } catch (InterruptedException e1) {
            e1.printStackTrace();
        }
    }

    private Optional<Object> readFromFile(final String fileName) {
        try (ObjectInputStream in = new ObjectInputStream(new BufferedInputStream(new FileInputStream(fileName)))) {
            return Optional.of(in.readObject());
        } catch (FileNotFoundException e) {
            return Optional.empty();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    private void writeFromFile(final String fileName, final Object data) {
        final File outputFile = new File(fileName);
        try {
            outputFile.createNewFile();
        } catch (IOException e1) {
            e1.printStackTrace();
        }
        try (ObjectOutputStream out = new ObjectOutputStream(
                new BufferedOutputStream(new FileOutputStream(outputFile)))) {
            out.writeObject(data);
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
        final GlobalData globalData = this.model.getGlobalData();
        this.model.endGame(Optional.ofNullable(USER_NAME));
        this.setMenuGlobalData(globalData);
        writeFromFile(STORED_DATA_FILE_PATH, globalData);
        this.view.closeGame(this.model.getGameData());
        this.stopGame();
    }

    private class GameLoop extends Thread {
        private volatile boolean running;

        GameLoop() {
            super();
            this.running = true;
        }

        public void run() {
            ControllerImpl.this.clearInput();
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
                    commandList.pop().execute(model);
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
