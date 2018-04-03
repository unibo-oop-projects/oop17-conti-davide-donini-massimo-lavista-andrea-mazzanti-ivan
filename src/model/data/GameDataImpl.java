package model.data;

/**
 * Class that represents the game data.
 */
public class GameDataImpl implements GameData {

    private double life;
    private int score;
    private int numEnemiesDied;
    private int timer;
    private int numLifePowerUp;
    private int numDamagePowerUp;
    private int numRateOfFirePowerUp;
    private int numDefensePowerUp;
    private boolean defensePowerUpActive;

    /**
     * Constructor used to initialize data when new game start.
     */
    public GameDataImpl() {
        this.life = 0;
        this.numLifePowerUp = 0;
        this.score = 0;
        this.numEnemiesDied = 0;
        this.timer = 0;
        this.numDamagePowerUp = 0;
        this.numRateOfFirePowerUp = 0;
        this.numDefensePowerUp = 0;
        this.defensePowerUpActive = false;
    }

    /**
     * 
     * @param gameData
     *            game data to clone
     */
    public GameDataImpl(final GameData gameData) {
        this.life = gameData.getLife();
        this.numLifePowerUp = gameData.getNumLifePowerUp();
        this.score = gameData.getScore();
        this.numEnemiesDied = gameData.getNumDeadEemies();
        this.timer = gameData.getTimer();
        this.numDamagePowerUp = gameData.getNumDamagePowerUp();
        this.numRateOfFirePowerUp = gameData.getNumRateOfFirePowerUp();
        this.numDefensePowerUp = gameData.getNumDefensePowerUp();
        this.defensePowerUpActive = gameData.isDefensePowerUpActive();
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
    public final int getTimer() {
        return this.timer;
    }

    @Override
    public final int getNumLifePowerUp() {
        return this.numLifePowerUp;
    }

    @Override
    public final int getNumDamagePowerUp() {
        return this.numDamagePowerUp;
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
    public final void increaseLifePowerUp() {
        this.numLifePowerUp++;
    }

    @Override
    public final void increaseNumAttackPowerUp() {
        this.numDamagePowerUp++;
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
        return "GameDataImpl [lives=" + life + ", numLifePowerUp=" + numLifePowerUp + ", score=" + score
                + ", numEnemiesDied=" + numEnemiesDied + ", timer=" + timer + ", numAttackPowerUp=" + numDamagePowerUp
                + ", numRateOfFirePowerUp=" + numRateOfFirePowerUp + ", numDefensePowerUp=" + numDefensePowerUp
                + ", defensePowerUpActive=" + defensePowerUpActive + "]";
    }

}
