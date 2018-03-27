package model.data;

/**
 * Class that represents the game data.
 */
public class GameDataImpl implements GameData {

    /*
     * private static final int MILLISECONDS_IN_SECOND = 1000; private static final
     * int SECOND_IN_MINUTE = 60;
     */
    private double lives;
    private int numLifePowerUp;
    private int score;
    private int numEnemiesDied;
    private int timer;
    private int numAttackPowerUp;
    private int numRateOfFirePowerUp;
    private int numDefensePowerUp;
    private boolean defensePowerUpActive;

    /**
     * Constructor used to initialize data when new game start.
     */
    public GameDataImpl() {
        this.lives = 0;
        this.numLifePowerUp = 0;
        this.score = 0;
        this.numEnemiesDied = 0;
        this.timer = 0;
        this.numAttackPowerUp = 0;
        this.numRateOfFirePowerUp = 0;
        this.numDefensePowerUp = 0;
        this.defensePowerUpActive = false;
    }

    /**
     * 
     * @param gd
     *            game data to clone
     */
    public GameDataImpl(final GameData gd) {
        this.lives = gd.getLives();
        this.numLifePowerUp = gd.getNumLifePowerUp();
        this.score = gd.getScore();
        this.numEnemiesDied = gd.getNumDeadEemies();
        this.timer = gd.getTimer();
        this.numAttackPowerUp = gd.getNumAttackPowerUp();
        this.numRateOfFirePowerUp = gd.getNumRateOfFirePowerUp();
        this.numDefensePowerUp = gd.getNumDefensePowerUp();
        this.defensePowerUpActive = gd.isDefensePowerUpActive();
    }

    @Override
    public final double getLives() {
        return this.lives;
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
    public final int getTimer() {
        /*
         * final int m = timer / (MILLISECONDS_IN_SECOND * SECOND_IN_MINUTE); final int
         * s = (timer / MILLISECONDS_IN_SECOND) % SECOND_IN_MINUTE; final int ms = timer
         * % MILLISECONDS_IN_SECOND; return String.format("%02d", m) + ":" +
         * String.format("%02d", s) + ":" + String.format("%03d", ms);
         */
        return this.timer;
    }

    @Override
    public final int getNumLifePowerUp() {
        return this.numLifePowerUp;
    }

    @Override
    public final int getNumAttackPowerUp() {
        return this.numAttackPowerUp;
    }

    @Override
    public final int getNumRateOfFirePowerUp() {
        return this.numRateOfFirePowerUp;
    }

    @Override
    public final int getNumDefensePowerUp() {
        return this.numDefensePowerUp;
    }

    @Override
    public final boolean isDefensePowerUpActive() {
        return this.defensePowerUpActive;
    }

    @Override
    public final void setLife(final double lives, final boolean byPowerUp) {
        this.numLifePowerUp += (byPowerUp) ? 1 : 0;
        this.lives = lives;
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
        this.numAttackPowerUp++;
    }

    @Override
    public final void increaseNumRateOfFirePowerUp() {
        this.numRateOfFirePowerUp++;
    }

    @Override
    public final void turnOnDefensePowerUp() {
        this.numDefensePowerUp++;
        this.defensePowerUpActive = true;
    }

    @Override
    public final void turnOffDefensePowerUp() {
        this.defensePowerUpActive = false;
    }

    @Override
    public final GameData unmodifiableGameData() {
        return new UnmodifiableGameData(new GameDataImpl(this));
    }

    @Override
    public final String toString() {
        return "GameDataImpl [lives=" + lives + ", numLifePowerUp=" + numLifePowerUp + ", score=" + score
                + ", numEnemiesDied=" + numEnemiesDied + ", timer=" + timer + ", numAttackPowerUp=" + numAttackPowerUp
                + ", numRateOfFirePowerUp=" + numRateOfFirePowerUp + ", numDefensePowerUp=" + numDefensePowerUp
                + ", defensePowerUpActive=" + defensePowerUpActive + "]";
    }

}
