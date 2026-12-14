package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class ShortestPathPracticeTest {
    @Test
    void q127FirstOfficialExample() {
        assertEquals(5, Q127.ladderLength("hit", "cog",
                List.of("hot", "dot", "dog", "lot", "log", "cog")));
    }

    @Test
    void q127SecondOfficialExample() {
        assertEquals(0, Q127.ladderLength("hit", "cog",
                List.of("hot", "dot", "dog", "lot", "log")));
    }

    @Test
    void q127OneStepIsTwoWords() {
        assertEquals(2, Q127.ladderLength("ab", "ac", List.of("ac")));
    }

    @Test
    void q127RefusesWordsOfDifferentLengths() {
        assertThrows(IllegalArgumentException.class,
                () -> Q127.ladderLength("ab", "abc", List.of("abc")));
    }

    @Test
    void q1129FirstOfficialExample() {
        assertArrayEquals(new int[] {0, 1, -1}, Q1129.shortestAlternatingPaths(3,
                new int[][] {{0, 1}, {1, 2}}, new int[0][]));
    }

    @Test
    void q1129SecondOfficialExample() {
        assertArrayEquals(new int[] {0, 1, -1}, Q1129.shortestAlternatingPaths(3,
                new int[][] {{0, 1}}, new int[][] {{2, 1}}));
    }

    @Test
    void q1129TakesBothColoursToReachTheThirdNode() {
        assertArrayEquals(new int[] {0, 1, 2}, Q1129.shortestAlternatingPaths(3,
                new int[][] {{0, 1}}, new int[][] {{1, 2}}));
    }

    @Test
    void q1129RefusesAnEdgeOutsideTheGraph() {
        assertThrows(IllegalArgumentException.class, () -> Q1129
                .shortestAlternatingPaths(2, new int[][] {{0, 2}}, new int[0][]));
    }
}
