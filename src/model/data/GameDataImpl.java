package model.data;

import java.time.Duration;
import java.time.temporal.Temporal;

/**
 * Class that represents the game data.
 */
public class GameDataImpl implements GameData {

    private double life;
    private int score;
    private int numEnemiesDied;
    private Duration timer;
    private int numAttack;
    private int numRateOfFire;
    private boolean defensePowerUp;

    /**
     * 
     * Initialize data game with setting all fields.
     * 
     * @param life
     *            to set
     * @param score
     *            to set
     * @param numEnemiesDied
     *            to set
     * @param timer
     *            to set
     * @param numAttack
     *            to set
     * @param numRateOfFire
     *            to set
     */
    public GameDataImpl(final double life, final int score, final int numEnemiesDied, final Duration timer,
            final int numAttack, final int numRateOfFire, final boolean defensePowerUp) {
        this.life = life;
        this.score = score;
        this.numEnemiesDied = numEnemiesDied;
        this.timer = timer;
        this.numAttack = numAttack;
        this.numRateOfFire = numRateOfFire;
        this.defensePowerUp = defensePowerUp;
    }

    /**
     * Constructor used to initialize data when new game start.
     */
    public GameDataImpl() {
        this(0, 0, 0, Duration.ZERO, 0, 0, false);
    }

    @Override
    public double getLife() {
        return this.life;
    }

    @Override
    public int getScore() {
        return this.score;
    }

    @Override
    public int getNumEnemiesDied() {
        return this.numEnemiesDied;
    }

    @Override
    public Duration getTimer() {
        return this.timer;
    }

    @Override
    public int getNumAttackPowerUp() {
        return this.numAttack;
    }

    @Override
    public int getNumRateOfFirePowerUp() {
        return this.numRateOfFire;
    }

    @Override
    public boolean isDefensePowerUpActive() {
        return this.defensePowerUp;
    }

    @Override
    public void updateLife(final double life) {
        this.life = life;
    }

    @Override
    public void addScore(final int score) {
        this.score += score;
    }

    @Override
    public void increaseNumEnemiesDead() {
        this.numEnemiesDied++;
    }

    @Override
    public void addTime(final Temporal time) {
        this.timer.addTo(time);
    }

    @Override
    public void increaseNumAttackPowerUp() {
        this.numAttack++;
    }

    @Override
    public void increaseNumRateOfFirePowerUp() {
        this.numRateOfFire++;
    }

    @Override
    public void turnOnDefensePowerUp() {
        this.defensePowerUp = true;
    }

    @Override
    public void turnOffDefensePowerUp() {
        this.defensePowerUp = false;
    }

    @Override
    public GameData unmodifiableGameData() {
        final double l = this.getLife();
        final int s = this.getScore();
        final int e = this.getNumEnemiesDied();
        final Duration t = this.getTimer();
        final int a = this.getNumAttackPowerUp();
        final int r = this.getNumRateOfFirePowerUp();
        final boolean d = this.isDefensePowerUpActive();
        return new UnmodifiableGameData(new GameDataImpl(l, s, e, t, a, r, d));
    }

}
