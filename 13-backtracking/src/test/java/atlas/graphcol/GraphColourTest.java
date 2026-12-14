package atlas.graphcol;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

class GraphColourTest {
    private static final int[][] RING = {{0, 1}, {1, 2}, {2, 3}, {3, 0}};
    private static final int[][] TRIANGLE = {{0, 1}, {1, 2}, {0, 2}};

    @Test
    void lessonCounts() {
        GraphColour.Result three = GraphColour.colour(4, RING, 3);
        assertEquals(18, three.count());
        assertEquals(40, three.calls());
        assertEquals(39, three.placements());
        assertEquals(27, three.refusals());
        assertEquals(4, three.depth());
        GraphColour.Result two = GraphColour.colour(4, RING, 2);
        assertEquals(2, two.count());
        assertEquals(9, two.calls());
        assertEquals(8, two.placements());
        assertEquals(6, two.refusals());
        assertEquals(4, two.depth());
        GraphColour.Result none = GraphColour.colour(4, TRIANGLE, 2);
        assertEquals(0, none.count());
        assertEquals(5, none.calls());
        assertEquals(4, none.placements());
        assertEquals(6, none.refusals());
        assertEquals(2, none.depth());
    }

    @Test
    void everyColouringIsProperAndDistinct() {
        for (int colours = 1; colours <= 3; colours++) {
            List<int[]> all = GraphColour.colour(4, RING, colours).colourings();
            Set<String> seen = new HashSet<>();
            for (int[] assignment : all) {
                assertTrue(GraphColour.proper(assignment, RING), Arrays.toString(assignment));
                assertTrue(seen.add(Arrays.toString(assignment)));
            }
            assertEquals(all.size(), seen.size());
        }
    }

    @Test
    void walkAgreesWithTheOracle() {
        for (int colours = 1; colours <= 3; colours++) {
            assertEquals(ColourOracle.count(4, RING, colours), GraphColour.count(4, RING, colours));
            assertEquals(ColourOracle.count(4, TRIANGLE, colours), GraphColour.count(4, TRIANGLE, colours));
        }
        int[][] path = {{0, 1}, {1, 2}, {2, 3}, {3, 4}};
        for (int colours = 1; colours <= 3; colours++) {
            assertEquals(ColourOracle.count(5, path, colours), GraphColour.count(5, path, colours));
        }
        assertEquals(0, GraphColour.count(3, new int[][] {{0, 1}, {1, 2}, {0, 2}}, 2));
    }

    @Test
    void theFirstColouringAndTheEmptyOne() {
        assertEquals("[1, 2, 1, 2]", Arrays.toString(GraphColour.first(4, RING, 3)));
        assertNull(GraphColour.first(4, TRIANGLE, 2));
        assertEquals("[1]", Arrays.toString(GraphColour.first(1, new int[0][], 1)));
        assertEquals(4, GraphColour.count(1, new int[0][], 4));
    }

    @Test
    void refusedInputs() {
        assertThrows(IllegalArgumentException.class, () -> GraphColour.colour(0, new int[0][], 2));
        assertThrows(IllegalArgumentException.class, () -> GraphColour.colour(11, new int[0][], 2));
        assertThrows(IllegalArgumentException.class, () -> GraphColour.colour(3, new int[0][], 0));
        assertThrows(IllegalArgumentException.class, () -> GraphColour.colour(3, new int[0][], 5));
        assertThrows(IllegalArgumentException.class, () -> GraphColour.colour(3, null, 2));
        assertThrows(IllegalArgumentException.class, () -> GraphColour.colour(3, new int[][] {{0}}, 2));
        assertThrows(IllegalArgumentException.class, () -> GraphColour.colour(3, new int[][] {{0, 3}}, 2));
        assertThrows(IllegalArgumentException.class, () -> GraphColour.colour(3, new int[][] {{1, 1}}, 2));
    }

    @Test
    void theCallerArrayIsNeverChanged() {
        int[] assignment = {0, 0, 0, 0};
        GraphColour.colour(4, RING, 3);
        assertEquals("[0, 0, 0, 0]", Arrays.toString(assignment));
        List<int[]> all = new ArrayList<>(GraphColour.colour(4, RING, 2).colourings());
        Collections.sort(all, (a, b) -> Arrays.toString(a).compareTo(Arrays.toString(b)));
        assertEquals("[1, 2, 1, 2]", Arrays.toString(all.get(0)));
    }
}
