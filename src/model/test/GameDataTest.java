package model.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.util.function.Supplier;

import org.junit.Test;

import model.data.GameData;
import model.data.GameDataImpl;

/**
 * Test for game data.
 */
public class GameDataTest {

    private final GameData gd = new GameDataImpl();
    private static final double DELTA = 0.1;

    private void testCounter(final Runnable inc, final Supplier<Integer> get) {
        final int length = 10;
        for (int i = 1; i <= length; i++) {
            inc.run();
            assertEquals((int) get.get(), i);
        }
    }

    /**
     * Test lives.
     */
    @Test
    public final void testLife() {
        final double firstLife = 3.0, secondLife = 4.0, thirdLife = 5.0;
        this.gd.setLife(firstLife);
        assertEquals(this.gd.getLife(), firstLife, DELTA);
        assertEquals(this.gd.getNumLifePowerUp(), 0);
        this.gd.setLife(secondLife);
        this.gd.increaseLifePowerUp();
        assertEquals(this.gd.getLife(), secondLife, DELTA);
        assertEquals(this.gd.getNumLifePowerUp(), 1);
        this.gd.setLife(thirdLife);
        assertEquals(this.gd.getLife(), thirdLife, DELTA);
        assertEquals(this.gd.getNumLifePowerUp(), 1);
    }

    /**
     * Test scores.
     */
    @Test
    public final void testScore() {
        int score = 1000;
        final int addingScore = 500;
        this.gd.addScore(score);
        assertEquals(this.gd.getScore(), score);
        score += addingScore;
        this.gd.addScore(addingScore);
        assertEquals(this.gd.getScore(), score);
    }

    /**
     * Test dead enemies.
     */
    @Test
    public final void testDeadEemies() {
        testCounter(() -> this.gd.increaseNumDeadEemies(), () -> this.gd.getNumDeadEemies());
    }

    /**
     * Test timer.
     */
    @Test
    public final void testTimer() {
        final int firstTime = 2500, secondTime = 10000, thirdTime = 120000;
        assertEquals(this.gd.getTimer(), 0);
        this.gd.addTime(firstTime);
        assertEquals(this.gd.getTimer(), firstTime);
        this.gd.addTime(secondTime);
        assertEquals(this.gd.getTimer(), firstTime + secondTime);
        this.gd.addTime(thirdTime);
        assertEquals(this.gd.getTimer(), firstTime + secondTime + thirdTime);
    }

    /**
     * Test power ups.
     */
    @Test
    public final void testPowerUp() {
        testCounter(() -> this.gd.increaseNumAttackPowerUp(), () -> this.gd.getNumDamagePowerUp());
        testCounter(() -> this.gd.increaseNumRateOfFirePowerUp(), () -> this.gd.getNumRateOfFirePowerUp());
        assertFalse(this.gd.isDefensePowerUpActive());
        this.gd.turnOnDefensePowerUp();
        assertTrue(this.gd.isDefensePowerUpActive());
        this.gd.turnOnDefensePowerUp();
        assertTrue(this.gd.isDefensePowerUpActive());
        this.gd.turnOffDefensePowerUp();
        assertFalse(this.gd.isDefensePowerUpActive());
    }

    private void testUnsupported(final Runnable inc) {
        try {
            inc.run();
            fail();
        } catch (UnsupportedOperationException exp) {
            exp.printStackTrace();
        } catch (Exception e) {
            fail();
        }
    }

    /**
     * Test unmodifiable game data.
     */
    @Test
    public final void testUnmodifiable() {
        final GameData ugd = this.gd.unmodifiableGameData();
        testUnsupported(() -> ugd.setLife(1));
        testUnsupported(() -> ugd.addScore(1));
        testUnsupported(() -> ugd.increaseNumDeadEemies());
        testUnsupported(() -> ugd.addTime(1));
        testUnsupported(() -> ugd.increaseNumAttackPowerUp());
        testUnsupported(() -> ugd.increaseNumRateOfFirePowerUp());
        testUnsupported(() -> ugd.turnOnDefensePowerUp());
        testUnsupported(() -> ugd.turnOffDefensePowerUp());
        /* check if ugd is a copy of gd */
        gd.increaseNumAttackPowerUp();
        assertNotEquals(ugd.getNumDamagePowerUp(), gd.getNumDamagePowerUp());
        gd.turnOnDefensePowerUp();
        assertNotEquals(ugd.isDefensePowerUpActive(), gd.isDefensePowerUpActive());
    }
}
