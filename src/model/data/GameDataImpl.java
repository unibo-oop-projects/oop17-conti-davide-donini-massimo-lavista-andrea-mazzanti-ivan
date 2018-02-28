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
     * @param defensePowerUp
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
    public final double getLife() {
        return this.life;
    }

    @Override
    public final int getScore() {
        return this.score;
    }

    @Override
    public final int getNumEnemiesDied() {
        return this.numEnemiesDied;
    }

    @Override
    public final Duration getTimer() {
        return this.timer;
    }

    @Override
    public final int getNumAttackPowerUp() {
        return this.numAttack;
    }

    @Override
    public final int getNumRateOfFirePowerUp() {
        return this.numRateOfFire;
    }

    @Override
    public final boolean isDefensePowerUpActive() {
        return this.defensePowerUp;
    }

    @Override
    public final void updateLife(final double life) {
        this.life = life;
    }

    @Override
    public final void addScore(final int score) {
        this.score += score;
    }

    @Override
    public final void increaseNumEnemiesDead() {
        this.numEnemiesDied++;
    }

    @Override
    public final void addTime(final Temporal time) {
        this.timer.addTo(time);
    }

    @Override
    public final void increaseNumAttackPowerUp() {
        this.numAttack++;
    }

    @Override
    public final void increaseNumRateOfFirePowerUp() {
        this.numRateOfFire++;
    }

    @Override
    public final void turnOnDefensePowerUp() {
        this.defensePowerUp = true;
    }

    @Override
    public final void turnOffDefensePowerUp() {
        this.defensePowerUp = false;
    }

    @Override
    public final GameData unmodifiableGameData() {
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
