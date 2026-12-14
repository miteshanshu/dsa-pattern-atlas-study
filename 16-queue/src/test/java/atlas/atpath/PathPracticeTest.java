package atlas.atpath;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class PathPracticeTest {

    @Test
    void q1926OfficialExamples() {
        assertEquals(1, Q1926.nearestExit(new char[][] {
            {'+', '+', '.', '+'}, {'.', '.', '.', '+'}, {'+', '+', '+', '.'}}, new int[] {1, 2}));
        assertEquals(2, Q1926.nearestExit(new char[][] {
            {'+', '+', '+'}, {'.', '.', '.'}, {'+', '+', '+'}}, new int[] {1, 0}));
        assertEquals(-1, Q1926.nearestExit(new char[][] {{'.', '+'}}, new int[] {0, 0}));
    }

    @Test
    void q1926EntranceDoesNotCountAsAnExit() {
        assertEquals(1, Q1926.nearestExit(new char[][] {{'.', '.', '+'}}, new int[] {0, 0}));
        assertEquals(1, Q1926.nearestExit(new char[][] {{'.'}, {'.'}}, new int[] {0, 0}));
        assertEquals(-1, Q1926.nearestExit(new char[][] {{'.'}}, new int[] {0, 0}));
    }

    @Test
    void q1926WallsCutTheMazeInTwo() {
        assertEquals(-1, Q1926.nearestExit(new char[][] {
            {'.', '+', '.'}, {'+', '+', '.'}, {'.', '.', '.'}}, new int[] {0, 0}));
    }

    @Test
    void q433OfficialExamples() {
        assertEquals(1, Q433.minMutation("AACCGGTT", "AACCGGTA", new String[] {"AACCGGTA"}));
        assertEquals(2, Q433.minMutation("AACCGGTT", "AAACGGTA",
                new String[] {"AACCGGTA", "AACCGCTA", "AAACGGTA"}));
    }

    @Test
    void q433UnreachableGenes() {
        assertEquals(-1, Q433.minMutation("AACCGGTT", "AACCGGTA", new String[0]));
        assertEquals(-1, Q433.minMutation("AACCGGTT", "AACCGGTA", new String[] {"AACCGGTC"}));
        assertEquals(0, Q433.minMutation("AACCGGTT", "AACCGGTT", new String[] {"AACCGGTT"}));
        assertEquals(4, Q433.minMutation("AAAAAAAA", "AAAACCCC",
                new String[] {"AAAAAAAC", "AAAAAACC", "AAAACCCC", "AAAAACCC"}));
    }

    @Test
    void q433BadGenesAndMazesAreRefused() {
        assertThrows(IllegalArgumentException.class, () -> Q433.minMutation(null, "AACCGGTA", new String[0]));
        assertThrows(IllegalArgumentException.class, () -> Q433.minMutation("AACCGGT", "AACCGGTA", new String[0]));
        assertThrows(IllegalArgumentException.class, () -> Q433.minMutation("AACCGGTX", "AACCGGTA", new String[0]));
        assertThrows(IllegalArgumentException.class, () -> Q433.minMutation("AACCGGTT", "AACCGGTA", null));
        assertThrows(IllegalArgumentException.class,
                () -> Q433.minMutation("AACCGGTT", "AACCGGTA", new String[] {"AACCGGT"}));
        assertThrows(IllegalArgumentException.class, () -> Q1926.nearestExit(null, new int[] {0, 0}));
        assertThrows(IllegalArgumentException.class, () -> Q1926.nearestExit(new char[0][], new int[] {0, 0}));
        assertThrows(IllegalArgumentException.class,
                () -> Q1926.nearestExit(new char[][] {{'.', '.'}, {'.'}}, new int[] {0, 0}));
        assertThrows(IllegalArgumentException.class, () -> Q1926.nearestExit(new char[][] {{'.'}}, new int[] {1, 0}));
        assertThrows(IllegalArgumentException.class,
                () -> Q1926.nearestExit(new char[][] {{'+', '.'}}, new int[] {0, 0}));
        assertThrows(IllegalArgumentException.class, () -> Q1926.nearestExit(new char[][] {{'.'}}, new int[] {0}));
    }
}
