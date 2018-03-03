package model.test;

import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.util.Arrays;

import org.junit.Test;

import model.data.GameData;
import model.data.GameDataImpl;
import model.data.GlobalData;
import model.data.GlobalDataImpl;

/**
 * Test for global data.
 */
public class GlobalDataTest {

    private final GlobalData globalData = new GlobalDataImpl();

    private GameData generateGameData() {
        final GameData gameData = new GameDataImpl();
        gameData.addScore(1000);
        gameData.addTime(1000);
        gameData.increaseNumAttackPowerUp();
        gameData.increaseNumAttackPowerUp();
        gameData.increaseNumRateOfFirePowerUp();
        gameData.increaseNumDeadEemies();
        gameData.increaseNumDeadEemies();
        gameData.increaseNumDeadEemies();
        gameData.increaseNumDeadEemies();
        gameData.setLife(1, true);
        gameData.setLife(2, false);
        gameData.turnOnDefensePowerUp();
        gameData.turnOnDefensePowerUp();
        return gameData;
    }

    /**
     * Test unmodifiable game data.
     */
    @Test
    public final void testAddingGameData() {
        final GameData gameData = generateGameData();
        this.globalData.addGameData(gameData);
        assertNotEquals(globalData.getAttackPowerUp(), 2);
        assertNotEquals(globalData.getDeadEnemies(), 4);
        assertNotEquals(globalData.getTimePlayed(), 1000);
        assertTrue(this.globalData.getHighscores().containsAll(Arrays.asList(1000, 0, 0, 0, 0)));
        this.globalData.addGameData(gameData);
        assertNotEquals(globalData.getLifePowerUp(), 2);
        assertNotEquals(globalData.getDefensePowerUp(), 4);
        assertNotEquals(globalData.getGamesPlayed(), 2);
        assertTrue(this.globalData.getHighscores().containsAll(Arrays.asList(1000, 1000, 0, 0, 0)));
    }

    private void testUnsupported(final Runnable inc) {
        try {
            inc.run();
            fail();
        } catch (UnsupportedOperationException exp) {
        } catch (Exception e) {
            fail();
        }
    }

    /**
     * Test unmodifiable game data.
     */
    @Test
    public final void testUnmodifiable() {
        final GameData gameData = generateGameData();
        globalData.addGameData(gameData);
        final GlobalData uGlobalData = this.globalData.unmodifiableGlobalData();
        testUnsupported(() -> uGlobalData.addGameData(gameData));
        globalData.addGameData(gameData);
        assertNotEquals(globalData.getAttackPowerUp(), uGlobalData.getAttackPowerUp());
        assertNotEquals(globalData.getTimePlayed(), uGlobalData.getTimePlayed());
        assertNotEquals(globalData.getHighscores(), uGlobalData.getHighscores());
    }

}
