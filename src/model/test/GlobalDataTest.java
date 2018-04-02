package model.test;

import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.util.Optional;
import java.util.stream.Collectors;

import org.junit.Test;

import model.data.GameData;
import model.data.GameDataImpl;
import model.data.GlobalData;
import model.data.GlobalDataImpl;
import model.data.HighScoreImpl;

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
        final Optional<String> pippo = Optional.of("pippo");
        final Optional<String> pluto = Optional.of("pluto");
        this.globalData.addGameData(gameData, pippo);
        assertNotEquals(globalData.getAttackPowerUp(), 2);
        assertNotEquals(globalData.getDeadEnemies(), 4);
        assertNotEquals(globalData.getTimePlayed(), 1000);
        System.out.println(globalData.getHighScores().stream().map(e -> e.getName() + e.getScore()).collect(Collectors.toList()));
        this.globalData.addGameData(gameData, pluto);
        assertNotEquals(globalData.getLifePowerUp(), 2);
        assertNotEquals(globalData.getDefensePowerUp(), 4);
        assertNotEquals(globalData.getGamesPlayed(), 2);
        System.out.println(globalData.getHighScores().stream().map(e -> e.getName() + e.getScore()).collect(Collectors.toList()));
        assertTrue(this.globalData.getHighScores().contains(new HighScoreImpl("pluto", 1000)));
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
        final Optional<String> paperino = Optional.of("paperino");
        globalData.addGameData(gameData, paperino);
        final GlobalData uGlobalData = this.globalData.unmodifiableGlobalData();
        testUnsupported(() -> uGlobalData.addGameData(gameData, paperino));
        globalData.addGameData(gameData, paperino);
        assertNotEquals(globalData.getAttackPowerUp(), uGlobalData.getAttackPowerUp());
        assertNotEquals(globalData.getTimePlayed(), uGlobalData.getTimePlayed());
        assertNotEquals(globalData.getHighScores(), uGlobalData.getHighScores());
    }

}
