package model.data;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Class that implements the global data.
 */
public class GlobalDataImpl implements GlobalData {

    /**
     * 
     */
    private static final long serialVersionUID = -6744064130529602212L;
    private static final int NUM_HIGHSCORES = 5;
    private static final Comparator<HighScore> HIGH_SCORES_COMPARATOR = (a, b) -> Integer.compare(a.getScore(),
            b.getScore());
    private static final int FROM_MILLISECONDS_TO_MINUTE = 60000;

    private int gamePlayed;
    private int timePlayed;
    private int numDeadEnemies;
    private int numLifePowerUp;
    private int numDamagePowerUp;
    private int numRateOfFirePowerUp;
    private int numDefensePowerUp;
    private final List<HighScore> highScores;

    /**
     * Constructor used to initialize data when Magnum Chaos start for the first
     * time.
     */
    public GlobalDataImpl() {
        this.gamePlayed = 0;
        this.timePlayed = 0;
        this.numDeadEnemies = 0;
        this.numLifePowerUp = 0;
        this.numDamagePowerUp = 0;
        this.numRateOfFirePowerUp = 0;
        this.numDefensePowerUp = 0;
        this.highScores = new ArrayList<>();
    }

    @Override
    public final int getGamesPlayed() {
        return this.gamePlayed;
    }

    @Override
    public final int getDeadEnemies() {
        return this.numDeadEnemies;
    }

    @Override
    public final int getLifePowerUp() {
        return this.numLifePowerUp;
    }

    @Override
    public final int getAttackPowerUp() {
        return this.numDamagePowerUp;
    }

    @Override
    public final int getRateOfFirePowerUp() {
        return this.numRateOfFirePowerUp;
    }

    @Override
    public final int getDefensePowerUp() {
        return this.numDefensePowerUp;
    }

    @Override
    public final int getTimePlayed() {
        return this.timePlayed;
    }

    @Override
    public final List<Achievement> getAchievements() {
        final List<Achievement> achievements = new ArrayList<>();
        achievements.add(new AchievementImpl(AchievementType.GAMES_PLAYES, this.gamePlayed));
        achievements.add(
                new AchievementImpl(AchievementType.TIME_PLAYED, (int) this.timePlayed / FROM_MILLISECONDS_TO_MINUTE));
        achievements.add(new AchievementImpl(AchievementType.NUM_DEAD_ENEMIES, this.numDeadEnemies));
        final int numPowerUp = this.numDamagePowerUp + this.numLifePowerUp + this.numRateOfFirePowerUp
                + this.numDefensePowerUp;
        achievements.add(new AchievementImpl(AchievementType.NUM_POWER_UP, numPowerUp));
        return Collections.unmodifiableList(achievements);
    }

    @Override
    public final List<HighScore> getHighScores() {
        return Collections.unmodifiableList(new ArrayList<>(this.highScores));
    }

    @Override
    public final boolean isHighscore(final int score) {
        return this.highScores.size() < GlobalDataImpl.NUM_HIGHSCORES
                || score > this.highScores.stream().mapToInt(h -> h.getScore()).min().getAsInt();
    }

    @Override
    public final void addGameData(final GameData gameData, final Optional<String> name) {
        this.gamePlayed++;
        this.numDeadEnemies += gameData.getNumDeadEemies();
        this.numLifePowerUp += gameData.getNumLifePowerUp();
        this.numDamagePowerUp += gameData.getNumDamagePowerUp();
        this.numRateOfFirePowerUp += gameData.getNumRateOfFirePowerUp();
        this.numDefensePowerUp += gameData.getNumDefensePowerUp();
        this.timePlayed += gameData.getTimer();
        if (isHighscore(gameData.getScore())) {
            this.highScores.add(new HighScoreImpl(name.get(), gameData.getScore()));
            /* Store only the first NUM_HIGHSCORES bests scores */
            if (this.highScores.size() > NUM_HIGHSCORES) {
                this.highScores.remove(this.highScores.stream().min(HIGH_SCORES_COMPARATOR).get());
            }
        }
    }

    @Override
    public final String toString() {
        return "GlobalDataImpl [gamePlayed=" + gamePlayed + ", numDeadEnemies=" + numDeadEnemies + ", numLifePowerUp="
                + numLifePowerUp + ", numAttackPowerUp=" + numDamagePowerUp + ", numRateOfFirePowerUp="
                + numRateOfFirePowerUp + ", numDefensePowerUp=" + numDefensePowerUp + ", timePlayed=" + timePlayed
                + ", highScores=" + highScores + "]";
    }

}
