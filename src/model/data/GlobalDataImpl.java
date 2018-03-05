package model.data;

import java.util.Arrays;
import java.util.Collection;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import model.Pair;

/**
 * Class that implements the global data.
 */
public class GlobalDataImpl implements GlobalData {

    private static final int NUM_HIGHSCORES = 5;

    private int gamePlayed;
    private int numDeadEnemies;
    private int numLifePowerUp;
    private int numAttackPowerUp;
    private int numRateOfFirePowerUp;
    private int numDefensePowerUp;
    private int timePlayed;
    private final Collection<Integer> highscores;

    static class Achievements {

        public static final Collection<Integer> GAME_PLAYED = Arrays.asList(10, 100, 500);
        public static final Collection<Integer> DEAD_ENEMIES = Arrays.asList(250, 2500, 10000);
        public static final Collection<Integer> LIFE_POWER_UP = Arrays.asList(25, 100, 500);
        public static final Collection<Integer> ATTACK_POWER_UP = Arrays.asList(25, 100, 500);
        public static final Collection<Integer> RATE_OF_FIRE_POWER_UP = Arrays.asList(25, 100, 500);
        public static final Collection<Integer> DEFENSE_POWER_UP = Arrays.asList(25, 100, 500);
        public static final Collection<Integer> TIME_PLAYED = Arrays.asList(20, 200, 1000);

    }

    /**
     * Constructor used to initialize data when Magnum Chaos start for the first
     * time.
     */
    public GlobalDataImpl() {
        this.gamePlayed = 0;
        this.numDeadEnemies = 0;
        this.numLifePowerUp = 0;
        this.numAttackPowerUp = 0;
        this.numRateOfFirePowerUp = 0;
        this.numDefensePowerUp = 0;
        this.timePlayed = 0;
        this.highscores = IntStream.range(0, NUM_HIGHSCORES).mapToObj(n -> 0).collect(Collectors.toList());
    }

    /**
     * 
     * @param gd
     *            global data to clone
     */
    public GlobalDataImpl(final GlobalData gd) {
        this.gamePlayed = gd.getGamesPlayed().getX();
        this.numDeadEnemies = gd.getDeadEnemies().getX();
        this.numLifePowerUp = gd.getLifePowerUp().getX();
        this.numAttackPowerUp = gd.getAttackPowerUp().getX();
        this.numRateOfFirePowerUp = gd.getRateOfFirePowerUp().getX();
        this.numDefensePowerUp = gd.getDefensePowerUp().getX();
        this.timePlayed = gd.getTimePlayed().getX();
        this.highscores = gd.getHighscores().stream().collect(Collectors.toList());
    }

    @Override
    public final Pair<Integer, Collection<Integer>> getGamesPlayed() {
        return new Pair<>(this.gamePlayed, Achievements.GAME_PLAYED);
    }

    @Override
    public final Pair<Integer, Collection<Integer>> getDeadEnemies() {
        return new Pair<>(this.numDeadEnemies, Achievements.DEAD_ENEMIES);
    }

    @Override
    public final Pair<Integer, Collection<Integer>> getLifePowerUp() {
        return new Pair<>(this.numLifePowerUp, Achievements.LIFE_POWER_UP);
    }

    @Override
    public final Pair<Integer, Collection<Integer>> getAttackPowerUp() {
        return new Pair<>(this.numAttackPowerUp, Achievements.LIFE_POWER_UP);
    }

    @Override
    public final Pair<Integer, Collection<Integer>> getRateOfFirePowerUp() {
        return new Pair<>(this.numRateOfFirePowerUp, Achievements.RATE_OF_FIRE_POWER_UP);
    }

    @Override
    public final Pair<Integer, Collection<Integer>> getDefensePowerUp() {
        return new Pair<>(this.numDefensePowerUp, Achievements.DEFENSE_POWER_UP);
    }

    @Override
    public final Pair<Integer, Collection<Integer>> getTimePlayed() {
        return new Pair<>(this.timePlayed, Achievements.TIME_PLAYED);
    }

    @Override
    public final Collection<Integer> getHighscores() {
        return this.highscores;
    }

    @Override
    public final boolean isHighscore(final int score) {
        return score > this.highscores.stream().mapToInt(n -> n).min().getAsInt();
    }

    @Override
    public final void addGameData(final GameData gameData) {
        this.gamePlayed++;
        this.numDeadEnemies += gameData.getNumDeadEemies();
        this.numLifePowerUp += gameData.getNumLifePowerUp();
        this.numAttackPowerUp += gameData.getNumLifePowerUp();
        this.numRateOfFirePowerUp += gameData.getNumLifePowerUp();
        this.numDefensePowerUp += gameData.getNumLifePowerUp();
        this.numLifePowerUp += gameData.getNumLifePowerUp();
        this.timePlayed += gameData.getTimer();
        if (isHighscore(gameData.getScore())) {
            this.highscores.add(gameData.getScore());
            /* Store only the first NUM_HIGHSCORES bests scores */
            this.highscores.remove(this.highscores.stream().mapToInt(n -> n).min().getAsInt());
        }
    }

    @Override
    public final GlobalData unmodifiableGlobalData() {
        return new UnmodifiableGlobalData(new GlobalDataImpl(this));
    }

}
