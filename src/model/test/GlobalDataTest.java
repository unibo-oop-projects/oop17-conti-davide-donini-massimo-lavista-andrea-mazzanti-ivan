package model.test;

import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.junit.Test;

import model.data.Achievement;
import model.data.GameData;
import model.data.GameDataImpl;
import model.data.GlobalData;
import model.data.GlobalDataImpl;
import model.data.HighScore;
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
        gameData.setLife(1);
        gameData.setLife(2);
        gameData.turnOnDefensePowerUp();
        gameData.turnOnDefensePowerUp();
        return gameData;
    }

    /**
     * Basic test game data.
     */
    @Test
    public final void testAddingGameData() {
        final GameData gameData = generateGameData();
        final Optional<String> pippo = Optional.of("pippo");
        final Optional<String> pluto = Optional.of("pluto");
        this.globalData.addGameData(gameData, pippo);
        assertEquals(globalData.getAttackPowerUp(), 2);
        assertNotEquals(globalData.getDeadEnemies(), 3);
        assertEquals(globalData.getTimePlayed(), 1000);
        System.out.println(globalData.getHighScores().stream().map(e -> e.getName() + e.getScore()).collect(Collectors.toList()));
        this.globalData.addGameData(gameData, pluto);
        assertNotEquals(globalData.getLifePowerUp(), 2);
        assertEquals(globalData.getDefensePowerUp(), 4);
        assertEquals(globalData.getDeadEnemies(), 8);
        assertEquals(globalData.getGamesPlayed(), 2);
        assertTrue(this.globalData.getHighScores().contains(new HighScoreImpl("pluto", 1000)));
    }

    /**
     * Test unmodifiable lists.
     */
    @Test
    public final void testUnmodifiableLists() {
        final GameData gameData = generateGameData();
        final Optional<String> paperino = Optional.of("paperino");
        globalData.addGameData(gameData, paperino);
        final List<HighScore> hs = this.globalData.getHighScores();
        final List<Achievement> a = this.globalData.getAchievements();
        assertEquals(this.globalData.getHighScores(), hs);
        assertEquals(this.globalData.getAchievements(), a);
        globalData.addGameData(gameData, paperino);
        assertNotEquals(this.globalData.getHighScores(), hs);
        assertNotEquals(this.globalData.getAchievements(), a);
    }

}
