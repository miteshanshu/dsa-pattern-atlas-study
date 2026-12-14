package atlas.atcount;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CountWalkTest {

    @Test
    @DisplayName("thirteen has three ones however they are counted")
    void lessonCounts() {
        assertEquals(3, CountWalk.byShift(13, new CountStats()));
        assertEquals(3, CountWalk.byClearing(13, new CountStats()));
        assertEquals(3, CountWalk.byBuiltIn(13, new CountStats()));
        assertEquals(3, CountOracle.run(13));
    }

    @Test
    @DisplayName("the shifting count reads one step per position and the clearing count one step per one")
    void lessonCounters() {
        CountStats shift = new CountStats();
        CountWalk.byShift(13, shift);
        assertEquals("steps 4 ones 3", shift.toString());
        CountStats clearing = new CountStats();
        CountWalk.byClearing(13, clearing);
        assertEquals("steps 3 ones 3", clearing.toString());
        CountStats builtIn = new CountStats();
        CountWalk.byBuiltIn(13, builtIn);
        assertEquals("steps 0 ones 3", builtIn.toString());
    }

    @Test
    @DisplayName("the three counts agree on five hundred random values")
    void countsAgree() {
        Random random = new Random(1707);
        for (int trial = 0; trial < 500; trial++) {
            int value = random.nextInt(Integer.MAX_VALUE);
            int shift = CountWalk.byShift(value, new CountStats());
            int clearing = CountWalk.byClearing(value, new CountStats());
            int builtIn = CountWalk.byBuiltIn(value, new CountStats());
            assertEquals(shift, clearing, "clearing on trial " + trial);
            assertEquals(shift, builtIn, "built in on trial " + trial);
            assertEquals(shift, CountOracle.run(value), "oracle on trial " + trial);
        }
    }

    @Test
    @DisplayName("zero has no ones and costs no steps, and every count agrees on it")
    void zeroHasNoOnes() {
        CountStats shift = new CountStats();
        assertEquals(0, CountWalk.byShift(0, shift));
        assertEquals("steps 0 ones 0", shift.toString());
        assertEquals(0, CountWalk.byClearing(0, new CountStats()));
        assertEquals(0, CountWalk.byBuiltIn(0, new CountStats()));
        assertEquals(0, CountOracle.run(0));
    }

    @Test
    @DisplayName("a value of all ones costs one step per one, which is the width")
    void allOnes() {
        CountStats clearing = new CountStats();
        assertEquals(5, CountWalk.byClearing(31, clearing));
        assertEquals("steps 5 ones 5", clearing.toString());
        CountStats shift = new CountStats();
        assertEquals(5, CountWalk.byShift(31, shift));
        assertEquals("steps 5 ones 5", shift.toString());
    }

    @Test
    @DisplayName("a single high bit costs one step however large the value is")
    void singleHighBit() {
        CountStats clearing = new CountStats();
        assertEquals(1, CountWalk.byClearing(1 << 30, clearing));
        assertEquals("steps 1 ones 1", clearing.toString());
        CountStats shift = new CountStats();
        assertEquals(1, CountWalk.byShift(1 << 30, shift));
        assertEquals("steps 31 ones 1", shift.toString());
    }

    @Test
    @DisplayName("the masks of the chapter still hold")
    void masks() {
        assertEquals(8, Mask.bit(3));
        assertEquals(31, Mask.ones(5));
        assertThrows(IllegalArgumentException.class, () -> Mask.bit(31));
        assertThrows(IllegalArgumentException.class, () -> Mask.ones(0));
        assertTrue(Mask.fits(13, 5));
        assertFalse(Mask.fits(32, 5));
    }

    @Test
    @DisplayName("a negative value and a missing counter are refused")
    void refusals() {
        assertThrows(IllegalArgumentException.class, () -> CountWalk.byShift(-1, new CountStats()));
        assertThrows(IllegalArgumentException.class, () -> CountWalk.byClearing(-1, new CountStats()));
        assertThrows(IllegalArgumentException.class, () -> CountWalk.byBuiltIn(-1, new CountStats()));
        assertThrows(IllegalArgumentException.class, () -> CountWalk.byShift(13, null));
        assertThrows(IllegalArgumentException.class, () -> CountWalk.byClearing(13, null));
        assertThrows(IllegalArgumentException.class, () -> CountWalk.byBuiltIn(13, null));
        assertThrows(IllegalArgumentException.class, () -> CountOracle.run(-1));
    }

    @Test
    @DisplayName("the built-in count costs no steps at all, because it is one instruction")
    void builtInCostsNothing() {
        CountStats stats = new CountStats();
        assertEquals(31, CountWalk.byBuiltIn(Integer.MAX_VALUE, stats));
        assertEquals("steps 0 ones 31", stats.toString());
        assertEquals(31, CountWalk.byClearing(Integer.MAX_VALUE, new CountStats()));
    }
}
