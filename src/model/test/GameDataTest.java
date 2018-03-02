package model.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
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

    private final GameData gm = new GameDataImpl();
    private static final double DELTA = 0.1;

    private void testCounter(final Runnable inc, final Supplier<Integer> get) {
        final int length = 10;
        for (int i = 1; i <= length; i++) {
            inc.run();
            assertEquals((long) get.get(), i);
        }
    }

    /**
     * Test lives.
     */
    @Test
    public final void testLife() {
        final double firstLife = 5.0, secondLife = 3.0;
        this.gm.setLife(firstLife);
        assertEquals(this.gm.getLife(), firstLife, DELTA);
        this.gm.setLife(secondLife);
        assertEquals(this.gm.getLife(), secondLife, DELTA);
    }

    /**
     * Test scores.
     */
    @Test
    public final void testScore() {
        int score = 1000;
        final int addingScore = 500;
        this.gm.addScore(score);
        assertEquals((long) this.gm.getScore(), score);
        score += addingScore;
        this.gm.addScore(addingScore);
        assertEquals((long) this.gm.getScore(), score);
    }

    /**
     * Test dead enemies.
     */
    @Test
    public final void testDeadEemies() {
        testCounter(() -> this.gm.increaseNumDeadEemies(), () -> this.gm.getNumDeadEemies());
    }

    /**
     * Test timer.
     */
    @Test
    public final void testTimer() {
        final int firstTime = 2500, secondTime = 10000, thirdTime = 120000;
        assertEquals(this.gm.getTimer(), "00:00:000");
        this.gm.addTime(firstTime);
        assertEquals(this.gm.getTimer(), "00:02:500");
        this.gm.addTime(secondTime);
        assertEquals(this.gm.getTimer(), "00:12:500");
        this.gm.addTime(thirdTime);
        assertEquals(this.gm.getTimer(), "02:12:500");
    }

    /**
     * Test power ups.
     */
    @Test
    public final void testPowerUp() {
        testCounter(() -> this.gm.increaseNumAttackPowerUp(), () -> this.gm.getNumAttackPowerUp());
        testCounter(() -> this.gm.increaseNumRateOfFirePowerUp(), () -> this.gm.getNumRateOfFirePowerUp());
        assertFalse(this.gm.isDefensePowerUpActive());
        this.gm.turnOnDefensePowerUp();
        assertTrue(this.gm.isDefensePowerUpActive());
        this.gm.turnOnDefensePowerUp();
        assertTrue(this.gm.isDefensePowerUpActive());
        this.gm.turnOffDefensePowerUp();
        assertFalse(this.gm.isDefensePowerUpActive());
    }

    private void testUnsupperted(final Runnable inc) {
        try {
            inc.run();
            fail();
        } catch (UnsupportedOperationException exp) {
        } catch (Exception e) {
            fail();
        }
    }

    /**
     * Test power ups.
     */
    @Test
    public final void testUnmodifiable() {
        final GameData ugm = this.gm.unmodifiableGameData();
        testUnsupperted(() -> ugm.setLife(1));
        testUnsupperted(() -> ugm.addScore(1));
        testUnsupperted(() -> ugm.increaseNumDeadEemies());
        testUnsupperted(() -> ugm.addTime(1));
        testUnsupperted(() -> ugm.increaseNumAttackPowerUp());
        testUnsupperted(() -> ugm.increaseNumRateOfFirePowerUp());
        testUnsupperted(() -> ugm.turnOnDefensePowerUp());
        testUnsupperted(() -> ugm.turnOffDefensePowerUp());
    }
}
