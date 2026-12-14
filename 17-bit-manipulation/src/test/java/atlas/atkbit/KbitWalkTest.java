package atlas.atkbit;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class KbitWalkTest {

    private static final int[] QUERIES = {0, 1, 2, 3, 4};

    @Test
    @DisplayName("the lesson asks thirteen about each of its five bits and answers set, clear, set, set, clear")
    void lessonAnswers() {
        assertArrayEquals(new boolean[] {true, false, true, true, false},
                KbitWalk.run(13, 5, QUERIES, new KbitStats()));
    }

    @Test
    @DisplayName("the lesson reads five checks, three set, two clear and three as the highest set bit")
    void lessonCounters() {
        KbitStats stats = new KbitStats();
        KbitWalk.run(13, 5, QUERIES, stats);
        assertEquals("checks 5 ones 3 zeros 2 highest 3", stats.toString());
        assertEquals(5, stats.checks());
        assertEquals(3, stats.ones());
        assertEquals(2, stats.zeros());
        assertEquals(3, stats.highest());
    }

    @Test
    @DisplayName("a single-bit mask is one shifted to the position, and a width of ones is that many ones")
    void masks() {
        assertEquals(1, Mask.bit(0));
        assertEquals(2, Mask.bit(1));
        assertEquals(8, Mask.bit(3));
        assertEquals(1 << 30, Mask.bit(30));
        assertEquals(31, Mask.ones(5));
        assertEquals(1, Mask.ones(1));
        assertEquals(Integer.MAX_VALUE, Mask.ones(31));
        assertThrows(IllegalArgumentException.class, () -> Mask.bit(-1));
        assertThrows(IllegalArgumentException.class, () -> Mask.bit(31));
        assertThrows(IllegalArgumentException.class, () -> Mask.ones(0));
        assertThrows(IllegalArgumentException.class, () -> Mask.ones(32));
    }

    @Test
    @DisplayName("the and keeps only the asked bit, so the answer is zero or the mask itself")
    void andKeepsOnlyTheAskedBit() {
        assertEquals(8, 13 & Mask.bit(3));
        assertEquals(0, 13 & Mask.bit(4));
        assertEquals(Mask.bit(3), 13 & Mask.bit(3));
        assertTrue(Mask.fits(13, 5));
        assertTrue(Mask.fits(0, 1));
        assertFalse(Mask.fits(32, 5));
        assertFalse(Mask.fits(-1, 5));
    }

    @Test
    @DisplayName("the pass agrees with a written-out bit string on five hundred random values")
    void passAgreesWithOracle() {
        Random random = new Random(1703);
        for (int trial = 0; trial < 500; trial++) {
            int width = 1 + random.nextInt(15);
            int value = random.nextInt(1 << width);
            int asked = 1 + random.nextInt(6);
            int[] queries = new int[asked];
            for (int step = 0; step < asked; step++) {
                queries[step] = random.nextInt(width);
            }
            assertArrayEquals(KbitOracle.run(value, width, queries),
                    KbitWalk.run(value, width, queries, new KbitStats()), "trial " + trial);
        }
    }

    @Test
    @DisplayName("asking about the same bit twice answers the same way twice and counts twice")
    void repeatedQuestions() {
        KbitStats stats = new KbitStats();
        boolean[] answers = KbitWalk.run(13, 5, new int[] {3, 3}, stats);
        assertArrayEquals(new boolean[] {true, true}, answers);
        assertEquals(2, stats.checks());
        assertEquals(2, stats.ones());
        assertEquals(3, stats.highest());
    }

    @Test
    @DisplayName("a pass of no questions answers nothing and keeps its counters at zero")
    void noQuestions() {
        KbitStats stats = new KbitStats();
        assertArrayEquals(new boolean[0], KbitWalk.run(13, 5, new int[0], stats));
        assertEquals("checks 0 ones 0 zeros 0 highest -1", stats.toString());
        assertArrayEquals(new boolean[0], KbitOracle.run(13, 5, new int[0]));
    }

    @Test
    @DisplayName("zero answers clear everywhere, and a value of all ones answers set everywhere")
    void theTwoExtremes() {
        assertArrayEquals(new boolean[] {false, false, false},
                KbitWalk.run(0, 3, new int[] {0, 1, 2}, new KbitStats()));
        assertArrayEquals(new boolean[] {true, true, true},
                KbitWalk.run(7, 3, new int[] {0, 1, 2}, new KbitStats()));
    }

    @Test
    @DisplayName("a question outside the width, a value that does not fit and a missing pass are refused")
    void refusals() {
        assertThrows(IllegalArgumentException.class, () -> KbitWalk.run(13, 5, new int[] {5}, new KbitStats()));
        assertThrows(IllegalArgumentException.class, () -> KbitWalk.run(13, 5, new int[] {-1}, new KbitStats()));
        assertThrows(IllegalArgumentException.class, () -> KbitWalk.run(32, 5, QUERIES, new KbitStats()));
        assertThrows(IllegalArgumentException.class, () -> KbitWalk.run(-1, 5, QUERIES, new KbitStats()));
        assertThrows(IllegalArgumentException.class, () -> KbitWalk.run(13, 5, null, new KbitStats()));
        assertThrows(IllegalArgumentException.class, () -> KbitWalk.run(13, 5, QUERIES, null));
        assertThrows(IllegalArgumentException.class, () -> KbitWalk.run(13, 0, QUERIES, new KbitStats()));
        assertThrows(IllegalArgumentException.class, () -> KbitOracle.run(13, 5, null));
        assertThrows(IllegalArgumentException.class, () -> KbitOracle.run(13, 5, new int[] {5}));
        assertThrows(IllegalArgumentException.class, () -> KbitOracle.run(32, 5, QUERIES));
    }
}
