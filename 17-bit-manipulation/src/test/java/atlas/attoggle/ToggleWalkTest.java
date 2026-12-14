package atlas.attoggle;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ToggleWalkTest {

    private static final int[] POSITIONS = {1, 4, 3};

    @Test
    @DisplayName("the lesson toggles bits one, four and three of thirteen and answers fifteen, thirty-one and twenty-three")
    void lessonResults() {
        assertArrayEquals(new int[] {13, 15, 31, 23}, ToggleWalk.run(13, 5, POSITIONS, new ToggleStats()));
    }

    @Test
    @DisplayName("the lesson reads three steps, one bit set to clear and two bits clear to set")
    void lessonCounters() {
        ToggleStats stats = new ToggleStats();
        ToggleWalk.run(13, 5, POSITIONS, stats);
        assertEquals("steps 3 setToClear 1 clearToSet 2", stats.toString());
        assertEquals(3, stats.steps());
        assertEquals(1, stats.setToClear());
        assertEquals(2, stats.clearToSet());
    }

    @Test
    @DisplayName("the xor flips the asked bit and leaves every other bit alone")
    void xorFlipsOneBit() {
        assertEquals(15, 13 ^ Mask.bit(1));
        assertEquals(5, 13 ^ Mask.bit(3));
        assertEquals(29, 13 ^ Mask.bit(4));
        assertEquals(12, 13 ^ Mask.bit(0));
        assertEquals(13, 13 ^ Mask.bit(2) ^ Mask.bit(2));
        assertEquals(31, Mask.ones(5));
        assertThrows(IllegalArgumentException.class, () -> Mask.bit(31));
        assertThrows(IllegalArgumentException.class, () -> Mask.ones(0));
    }

    @Test
    @DisplayName("toggling the same bit twice answers the value it started from")
    void twiceReturnsTheValue() {
        ToggleStats stats = new ToggleStats();
        assertArrayEquals(new int[] {13, 9, 13}, ToggleWalk.run(13, 5, new int[] {2, 2}, stats));
        assertEquals(2, stats.steps());
        assertEquals(1, stats.setToClear());
        assertEquals(1, stats.clearToSet());
    }

    @Test
    @DisplayName("the pass agrees with an adding and subtracting oracle on five hundred random values")
    void passAgreesWithOracle() {
        Random random = new Random(1706);
        for (int trial = 0; trial < 500; trial++) {
            int width = 1 + random.nextInt(15);
            int value = random.nextInt(1 << width);
            int toggles = 1 + random.nextInt(5);
            int[] positions = new int[toggles];
            for (int step = 0; step < toggles; step++) {
                positions[step] = random.nextInt(width);
            }
            assertArrayEquals(ToggleOracle.run(value, width, positions),
                    ToggleWalk.run(value, width, positions, new ToggleStats()), "trial " + trial);
        }
    }

    @Test
    @DisplayName("toggling every position of an all-ones value answers zero, then all ones again")
    void everyPositionToggled() {
        int[] positions = {0, 1, 2, 3, 4};
        assertArrayEquals(new int[] {31, 30, 28, 24, 16, 0}, ToggleWalk.run(31, 5, positions, new ToggleStats()));
        assertArrayEquals(new int[] {0, 1, 3, 7, 15, 31}, ToggleWalk.run(0, 5, positions, new ToggleStats()));
    }

    @Test
    @DisplayName("a pass of no toggles answers its value and keeps its counters at zero")
    void noToggles() {
        ToggleStats stats = new ToggleStats();
        assertArrayEquals(new int[] {13}, ToggleWalk.run(13, 5, new int[0], stats));
        assertEquals("steps 0 setToClear 0 clearToSet 0", stats.toString());
        assertArrayEquals(new int[] {13}, ToggleOracle.run(13, 5, new int[0]));
    }

    @Test
    @DisplayName("a position outside the width, a value that does not fit and a missing pass are refused")
    void refusals() {
        assertThrows(IllegalArgumentException.class, () -> ToggleWalk.run(13, 5, new int[] {5}, new ToggleStats()));
        assertThrows(IllegalArgumentException.class, () -> ToggleWalk.run(13, 5, new int[] {-1}, new ToggleStats()));
        assertThrows(IllegalArgumentException.class, () -> ToggleWalk.run(32, 5, POSITIONS, new ToggleStats()));
        assertThrows(IllegalArgumentException.class, () -> ToggleWalk.run(-1, 5, POSITIONS, new ToggleStats()));
        assertThrows(IllegalArgumentException.class, () -> ToggleWalk.run(13, 5, null, new ToggleStats()));
        assertThrows(IllegalArgumentException.class, () -> ToggleWalk.run(13, 5, POSITIONS, null));
        assertThrows(IllegalArgumentException.class, () -> ToggleWalk.run(13, 0, POSITIONS, new ToggleStats()));
        assertThrows(IllegalArgumentException.class, () -> ToggleOracle.run(13, 5, null));
        assertThrows(IllegalArgumentException.class, () -> ToggleOracle.run(13, 5, new int[] {5}));
        assertThrows(IllegalArgumentException.class, () -> ToggleOracle.run(32, 5, POSITIONS));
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
