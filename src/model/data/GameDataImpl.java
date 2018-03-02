package model.data;

/**
 * Class that represents the game data.
 */
public class GameDataImpl implements GameData {

    private static final int MILLISECONDS_IN_SECOND = 1000;
    private static final int SECOND_IN_MINUTE = 60;

    private double life;
    private int score;
    private int numEnemiesDied;
    private int timer;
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
    public GameDataImpl(final double life, final int score, final int numEnemiesDied, final int timer,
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
        this(0, 0, 0, 0, 0, 0, false);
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
    public final int getNumDeadEemies() {
        return this.numEnemiesDied;
    }

    @Override
    public final String getTimer() {
        final int m = timer / (MILLISECONDS_IN_SECOND * SECOND_IN_MINUTE);
        final int s = (timer / MILLISECONDS_IN_SECOND) % SECOND_IN_MINUTE;
        final int ms = timer % MILLISECONDS_IN_SECOND;
        return String.format("%02d", m) + ":" + String.format("%02d", s) + ":" + String.format("%03d", ms);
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
    public final void setLife(final double life) {
        this.life = life;
    }

    @Override
    public final void addScore(final int score) {
        this.score += score;
    }

    @Override
    public final void increaseNumDeadEemies() {
        this.numEnemiesDied++;
    }

    @Override
    public final void addTime(final int time) {
        this.timer += time;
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
        final double l = this.life;
        final int s = this.score;
        final int e = this.numEnemiesDied;
        final int t = this.timer;
        final int a = this.numAttack;
        final int r = this.numRateOfFire;
        final boolean d = this.defensePowerUp;
        return new UnmodifiableGameData(new GameDataImpl(l, s, e, t, a, r, d));
    }

}
