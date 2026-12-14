package atlas.mcolour;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

class MColourTest {
    private static final int[][] RING = {{0, 1}, {1, 2}, {2, 3}, {3, 0}};
    private static final int[][] TRIANGLE = {{0, 1}, {1, 2}, {0, 2}};
    private static final int[][] COMPLETE = {{0, 1}, {0, 2}, {0, 3}, {1, 2}, {1, 3}, {2, 3}};

    @Test
    void lessonDecisions() {
        MColour.Result ring = MColour.search(4, RING, 2);
        assertTrue(ring.exists());
        assertEquals(5, ring.calls());
        assertEquals(4, ring.placements());
        assertEquals(2, ring.refusals());
        assertEquals(0, ring.backtracks());
        assertEquals(4, ring.depth());
        MColour.Result triangle = MColour.search(4, TRIANGLE, 2);
        assertFalse(triangle.exists());
        assertEquals(5, triangle.calls());
        assertEquals(4, triangle.placements());
        assertEquals(6, triangle.refusals());
        assertEquals(4, triangle.backtracks());
        assertEquals(2, triangle.depth());
        MColour.Result complete = MColour.search(4, COMPLETE, 3);
        assertFalse(complete.exists());
        assertEquals(16, complete.calls());
        assertEquals(15, complete.placements());
        assertEquals(33, complete.refusals());
        assertEquals(15, complete.backtracks());
        assertEquals(3, complete.depth());
    }

    @Test
    void existsAgreesWithTheOracle() {
        for (int colours = 1; colours <= 3; colours++) {
            for (int[][] graph : new int[][][] {RING, TRIANGLE, COMPLETE}) {
                assertEquals(ColourOracle2.exists(4, graph, colours), MColour.exists(4, graph, colours),
                        colours + " colours");
            }
        }
        int[][] path = {{0, 1}, {1, 2}, {2, 3}, {3, 4}};
        for (int colours = 1; colours <= 3; colours++) {
            assertEquals(ColourOracle2.exists(5, path, colours), MColour.exists(5, path, colours));
        }
    }

    @Test
    void chromaticNumbers() {
        assertEquals(2, MColour.chromaticNumber(4, RING));
        assertEquals(3, MColour.chromaticNumber(4, TRIANGLE));
        assertEquals(4, MColour.chromaticNumber(4, COMPLETE));
        assertEquals(2, MColour.chromaticNumber(5, new int[][] {{0, 1}, {1, 2}, {2, 3}, {3, 4}}));
        assertEquals(1, MColour.chromaticNumber(4, new int[0][]));
        for (int[][] graph : new int[][][] {RING, TRIANGLE, COMPLETE}) {
            assertEquals(ColourOracle2.chromaticNumber(4, graph), MColour.chromaticNumber(4, graph));
        }
    }

    @Test
    void theFirstColouringAndTheEmptyOne() {
        assertEquals("[1, 2, 1, 2]", Arrays.toString(MColour.first(4, RING, 2)));
        assertNull(MColour.first(4, TRIANGLE, 2));
        assertNull(MColour.first(4, COMPLETE, 3));
        assertEquals("[1, 1, 1, 1]", Arrays.toString(MColour.first(4, new int[0][], 1)));
        assertTrue(MColour.proper(MColour.first(4, RING, 3), RING));
    }

    @Test
    void refusedInputs() {
        assertThrows(IllegalArgumentException.class, () -> MColour.search(0, new int[0][], 2));
        assertThrows(IllegalArgumentException.class, () -> MColour.search(11, new int[0][], 2));
        assertThrows(IllegalArgumentException.class, () -> MColour.search(3, new int[0][], 0));
        assertThrows(IllegalArgumentException.class, () -> MColour.search(3, new int[0][], 5));
        assertThrows(IllegalArgumentException.class, () -> MColour.search(3, null, 2));
        assertThrows(IllegalArgumentException.class, () -> MColour.search(3, new int[][] {{0}}, 2));
        assertThrows(IllegalArgumentException.class, () -> MColour.search(3, new int[][] {{0, 3}}, 2));
        assertThrows(IllegalArgumentException.class, () -> MColour.search(3, new int[][] {{2, 2}}, 2));
    }

    @Test
    void theAnswerIsACopy() {
        int[] answer = MColour.first(4, RING, 2);
        answer[0] = 9;
        assertEquals("[1, 2, 1, 2]", Arrays.toString(MColour.first(4, RING, 2)));
        assertEquals(2, MColour.chromaticNumber(4, RING));
    }
}
