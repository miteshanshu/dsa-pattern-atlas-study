package atlas.atkset;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class SetWalkTest {

    private static final int[] POSITIONS = {1, 4, 3};

    @Test
    @DisplayName("the lesson writes bits one, four and three into thirteen and answers fifteen, thirty-one and thirty-one")
    void lessonResults() {
        assertArrayEquals(new int[] {13, 15, 31, 31}, SetWalk.run(13, 5, POSITIONS, new SetStats()));
    }

    @Test
    @DisplayName("the lesson reads three steps, two changes and one bit that was already set")
    void lessonCounters() {
        SetStats stats = new SetStats();
        SetWalk.run(13, 5, POSITIONS, stats);
        assertEquals("steps 3 changed 2 unchanged 1", stats.toString());
        assertEquals(3, stats.steps());
        assertEquals(2, stats.changed());
        assertEquals(1, stats.unchanged());
    }

    @Test
    @DisplayName("the or sets the asked bit and leaves every other bit alone")
    void orSetsOneBit() {
        assertEquals(15, 13 | Mask.bit(1));
        assertEquals(13, 13 | Mask.bit(3));
        assertEquals(29, 13 | Mask.bit(4));
        assertEquals(13, 13 | 0);
        assertEquals(1, Mask.bit(0));
        assertEquals(2, Mask.bit(1));
        assertEquals(31, Mask.ones(5));
        assertEquals(Integer.MAX_VALUE, Mask.ones(31));
        assertThrows(IllegalArgumentException.class, () -> Mask.bit(-1));
        assertThrows(IllegalArgumentException.class, () -> Mask.bit(31));
        assertThrows(IllegalArgumentException.class, () -> Mask.ones(0));
        assertThrows(IllegalArgumentException.class, () -> Mask.ones(32));
    }

    @Test
    @DisplayName("setting a bit twice leaves the second write unchanged, and the counters say so")
    void secondWriteIsUnchanged() {
        SetStats stats = new SetStats();
        assertArrayEquals(new int[] {13, 15, 15}, SetWalk.run(13, 5, new int[] {1, 1}, stats));
        assertEquals(2, stats.steps());
        assertEquals(1, stats.changed());
        assertEquals(1, stats.unchanged());
    }

    @Test
    @DisplayName("the pass agrees with an adding oracle on five hundred random values")
    void passAgreesWithOracle() {
        Random random = new Random(1704);
        for (int trial = 0; trial < 500; trial++) {
            int width = 1 + random.nextInt(15);
            int value = random.nextInt(1 << width);
            int writes = 1 + random.nextInt(5);
            int[] positions = new int[writes];
            for (int step = 0; step < writes; step++) {
                positions[step] = random.nextInt(width);
            }
            assertArrayEquals(SetOracle.run(value, width, positions),
                    SetWalk.run(value, width, positions, new SetStats()), "trial " + trial);
        }
    }

    @Test
    @DisplayName("setting every position of a width of ones answers all ones")
    void everyPositionSet() {
        int[] positions = {0, 1, 2, 3, 4};
        assertArrayEquals(new int[] {0, 1, 3, 7, 15, 31}, SetWalk.run(0, 5, positions, new SetStats()));
    }

    @Test
    @DisplayName("a pass of no writes answers its value and keeps its counters at zero")
    void noWrites() {
        SetStats stats = new SetStats();
        assertArrayEquals(new int[] {13}, SetWalk.run(13, 5, new int[0], stats));
        assertEquals("steps 0 changed 0 unchanged 0", stats.toString());
        assertArrayEquals(new int[] {13}, SetOracle.run(13, 5, new int[0]));
    }

    @Test
    @DisplayName("a position outside the width, a value that does not fit and a missing pass are refused")
    void refusals() {
        assertThrows(IllegalArgumentException.class, () -> SetWalk.run(13, 5, new int[] {5}, new SetStats()));
        assertThrows(IllegalArgumentException.class, () -> SetWalk.run(13, 5, new int[] {-1}, new SetStats()));
        assertThrows(IllegalArgumentException.class, () -> SetWalk.run(32, 5, POSITIONS, new SetStats()));
        assertThrows(IllegalArgumentException.class, () -> SetWalk.run(-1, 5, POSITIONS, new SetStats()));
        assertThrows(IllegalArgumentException.class, () -> SetWalk.run(13, 5, null, new SetStats()));
        assertThrows(IllegalArgumentException.class, () -> SetWalk.run(13, 5, POSITIONS, null));
        assertThrows(IllegalArgumentException.class, () -> SetWalk.run(13, 0, POSITIONS, new SetStats()));
        assertThrows(IllegalArgumentException.class, () -> SetOracle.run(13, 5, null));
        assertThrows(IllegalArgumentException.class, () -> SetOracle.run(13, 5, new int[] {5}));
        assertThrows(IllegalArgumentException.class, () -> SetOracle.run(32, 5, POSITIONS));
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
