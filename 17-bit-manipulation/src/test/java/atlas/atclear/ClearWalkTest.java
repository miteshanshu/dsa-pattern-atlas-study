package atlas.atclear;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ClearWalkTest {

    private static final int[] POSITIONS = {1, 2, 3};

    @Test
    @DisplayName("the lesson clears bits one, two and three of thirteen and answers thirteen, nine and one")
    void lessonResults() {
        assertArrayEquals(new int[] {13, 13, 9, 1}, ClearWalk.run(13, 5, POSITIONS, new ClearStats()));
    }

    @Test
    @DisplayName("the lesson reads three steps, two changes and one bit that was already clear")
    void lessonCounters() {
        ClearStats stats = new ClearStats();
        ClearWalk.run(13, 5, POSITIONS, stats);
        assertEquals("steps 3 changed 2 unchanged 1", stats.toString());
        assertEquals(3, stats.steps());
        assertEquals(2, stats.changed());
        assertEquals(1, stats.unchanged());
    }

    @Test
    @DisplayName("the and with a complement clears the asked bit and leaves every other bit alone")
    void andClearsOneBit() {
        assertEquals(13, 13 & ~Mask.bit(1));
        assertEquals(9, 13 & ~Mask.bit(2));
        assertEquals(5, 13 & ~Mask.bit(3));
        assertEquals(12, 13 & ~Mask.bit(0));
        assertEquals(23, Mask.clearMask(3, 5));
        assertEquals(30, Mask.clearMask(0, 5));
        assertEquals(31, Mask.ones(5));
        assertThrows(IllegalArgumentException.class, () -> Mask.clearMask(5, 5));
        assertThrows(IllegalArgumentException.class, () -> Mask.bit(-1));
        assertThrows(IllegalArgumentException.class, () -> Mask.ones(0));
    }

    @Test
    @DisplayName("clearing a bit twice leaves the second clear unchanged, and the counters say so")
    void secondClearIsUnchanged() {
        ClearStats stats = new ClearStats();
        assertArrayEquals(new int[] {13, 9, 9}, ClearWalk.run(13, 5, new int[] {2, 2}, stats));
        assertEquals(2, stats.steps());
        assertEquals(1, stats.changed());
        assertEquals(1, stats.unchanged());
    }

    @Test
    @DisplayName("the pass agrees with a subtracting oracle on five hundred random values")
    void passAgreesWithOracle() {
        Random random = new Random(1705);
        for (int trial = 0; trial < 500; trial++) {
            int width = 1 + random.nextInt(15);
            int value = random.nextInt(1 << width);
            int clears = 1 + random.nextInt(5);
            int[] positions = new int[clears];
            for (int step = 0; step < clears; step++) {
                positions[step] = random.nextInt(width);
            }
            assertArrayEquals(ClearOracle.run(value, width, positions),
                    ClearWalk.run(value, width, positions, new ClearStats()), "trial " + trial);
        }
    }

    @Test
    @DisplayName("clearing every position of an all-ones value answers zero")
    void everyPositionCleared() {
        int[] positions = {0, 1, 2, 3, 4};
        assertArrayEquals(new int[] {31, 30, 28, 24, 16, 0}, ClearWalk.run(31, 5, positions, new ClearStats()));
    }

    @Test
    @DisplayName("a pass of no clears answers its value and keeps its counters at zero")
    void noClears() {
        ClearStats stats = new ClearStats();
        assertArrayEquals(new int[] {13}, ClearWalk.run(13, 5, new int[0], stats));
        assertEquals("steps 0 changed 0 unchanged 0", stats.toString());
        assertArrayEquals(new int[] {13}, ClearOracle.run(13, 5, new int[0]));
    }

    @Test
    @DisplayName("a position outside the width, a value that does not fit and a missing pass are refused")
    void refusals() {
        assertThrows(IllegalArgumentException.class, () -> ClearWalk.run(13, 5, new int[] {5}, new ClearStats()));
        assertThrows(IllegalArgumentException.class, () -> ClearWalk.run(13, 5, new int[] {-1}, new ClearStats()));
        assertThrows(IllegalArgumentException.class, () -> ClearWalk.run(32, 5, POSITIONS, new ClearStats()));
        assertThrows(IllegalArgumentException.class, () -> ClearWalk.run(-1, 5, POSITIONS, new ClearStats()));
        assertThrows(IllegalArgumentException.class, () -> ClearWalk.run(13, 5, null, new ClearStats()));
        assertThrows(IllegalArgumentException.class, () -> ClearWalk.run(13, 5, POSITIONS, null));
        assertThrows(IllegalArgumentException.class, () -> ClearWalk.run(13, 0, POSITIONS, new ClearStats()));
        assertThrows(IllegalArgumentException.class, () -> ClearOracle.run(13, 5, null));
        assertThrows(IllegalArgumentException.class, () -> ClearOracle.run(13, 5, new int[] {5}));
        assertThrows(IllegalArgumentException.class, () -> ClearOracle.run(32, 5, POSITIONS));
    }

    @Test
    @DisplayName("a value fits its width only when it is zero or more and inside it")
    void fits() {
        assertTrue(Mask.fits(13, 5));
        assertTrue(Mask.fits(0, 1));
        assertFalse(Mask.fits(32, 5));
        assertFalse(Mask.fits(-1, 5));
        assertThrows(IllegalArgumentException.class, () -> Mask.fits(13, 0));
    }
}
