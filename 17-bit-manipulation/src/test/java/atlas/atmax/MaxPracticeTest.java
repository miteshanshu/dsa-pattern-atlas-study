package atlas.atmax;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.Test;

class MaxPracticeTest {

    @Test
    void official421Examples() {
        assertEquals(28, Q421.findMaximumXOR(new int[] {3, 10, 5, 25, 2, 8}));
        assertEquals(127, Q421.findMaximumXOR(new int[] {14, 70, 53, 83, 49, 91, 36, 80, 92, 51, 66, 70}));
    }

    @Test
    void official421Edges() {
        assertEquals(0, Q421.findMaximumXOR(new int[] {5}));
        assertEquals(0, Q421.findMaximumXOR(new int[] {5, 5}));
        assertEquals(3, Q421.findMaximumXOR(new int[] {0, 3}));
        assertThrows(IllegalArgumentException.class, () -> Q421.findMaximumXOR(null));
        assertThrows(IllegalArgumentException.class, () -> Q421.findMaximumXOR(new int[0]));
    }

    @Test
    void official1707Examples() {
        assertArrayEquals(new int[] {3, 3, 7},
                Q1707.maximizeXor(new int[] {0, 1, 2, 3, 4}, new int[][] {{3, 1}, {1, 3}, {5, 6}}));
        assertArrayEquals(new int[] {15, -1, 5},
                Q1707.maximizeXor(new int[] {5, 2, 4, 6, 6, 3}, new int[][] {{12, 4}, {8, 1}, {6, 3}}));
    }

    @Test
    void official1707Edges() {
        assertArrayEquals(new int[] {-1}, Q1707.maximizeXor(new int[] {5}, new int[][] {{1, 4}}));
        assertArrayEquals(new int[] {0}, Q1707.maximizeXor(new int[] {5}, new int[][] {{5, 5}}));
        assertThrows(IllegalArgumentException.class, () -> Q1707.maximizeXor(null, new int[][] {{1, 1}}));
        assertThrows(IllegalArgumentException.class, () -> Q1707.maximizeXor(new int[] {1}, new int[0][0]));
        assertThrows(IllegalArgumentException.class, () -> Q1707.maximizeXor(new int[] {1}, new int[][] {{1}}));
    }

    @Test
    void q421AgreesWithTheOracleOnFiveHundredRandomArrays() {
        Random random = new Random(421);
        for (int i = 0; i < 500; i++) {
            int length = random.nextInt(20) + 1;
            int[] values = new int[length];
            for (int j = 0; j < length; j++) {
                values[j] = random.nextInt(1 << 12);
            }
            assertEquals(MaxOracle.best(values), Q421.findMaximumXOR(values), "array " + i);
        }
    }

    @Test
    void q1707AgreesWithComparingEveryAllowedValueOnFiveHundredRandomCases() {
        Random random = new Random(1707);
        for (int i = 0; i < 500; i++) {
            int length = random.nextInt(10) + 1;
            int[] values = new int[length];
            for (int j = 0; j < length; j++) {
                values[j] = random.nextInt(64);
            }
            int queryCount = random.nextInt(5) + 1;
            int[][] queries = new int[queryCount][2];
            for (int q = 0; q < queryCount; q++) {
                queries[q][0] = random.nextInt(64);
                queries[q][1] = random.nextInt(80);
            }
            int[] expected = new int[queryCount];
            for (int q = 0; q < queryCount; q++) {
                int best = -1;
                for (int value : values) {
                    if (value <= queries[q][1]) {
                        best = Math.max(best, value ^ queries[q][0]);
                    }
                }
                expected[q] = best;
            }
            assertArrayEquals(expected, Q1707.maximizeXor(values, queries), "case " + i);
        }
    }

    @Test
    void aMissingArrayIsRefusedByBothProblems() {
        assertThrows(IllegalArgumentException.class, () -> Q421.findMaximumXOR(null));
        assertThrows(IllegalArgumentException.class, () -> Q1707.maximizeXor(null, null));
    }
}
