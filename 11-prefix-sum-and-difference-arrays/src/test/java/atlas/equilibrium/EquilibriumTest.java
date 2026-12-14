package atlas.equilibrium;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class EquilibriumTest {
    @Test
    void totalAndFirstIndexOnTheLessonArray() {
        int[] a = {4, 1, -1, 1, 1, -1, 6};
        assertEquals(11, Equilibrium.total(a));
        assertEquals(4, Equilibrium.firstIndex(a));
        assertArrayEquals(new int[] {4, 5}, Equilibrium.allIndices(a));
    }

    @Test
    void emptyEndsAndSingleValuesCountAsZeroSums() {
        assertEquals(0, Equilibrium.firstIndex(new int[] {7}));
        assertEquals(-1, Equilibrium.firstIndex(new int[0]));
        assertEquals(0, Equilibrium.firstIndex(new int[] {0, 0}));
        assertEquals(-1, Equilibrium.firstIndex(new int[] {2, 5}));
        assertArrayEquals(new int[] {0, 1, 2}, Equilibrium.allIndices(new int[] {0, 0, 0}));
        assertThrows(NullPointerException.class, () -> Equilibrium.firstIndex(null));
    }

    @Test
    void everyIndexMatchesTheDirectSums() {
        Random rnd = new Random(2401);
        for (int round = 0; round < 3000; round++) {
            int n = rnd.nextInt(12);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(7) - 3;
            int[] want = EquilibriumOracle.allIndices(a);
            assertArrayEquals(want, Equilibrium.allIndices(a));
            assertEquals(want.length == 0 ? -1 : want[0], Equilibrium.firstIndex(a));
        }
    }

    @Test
    void leftRightDifferencesMatchTheDirectSums() {
        assertArrayEquals(new long[] {15, 1, 11, 22}, Equilibrium.leftRightDifferences(new int[] {10, 4, 8, 3}));
        Random rnd = new Random(2402);
        for (int round = 0; round < 2000; round++) {
            int n = rnd.nextInt(15);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(2001) - 1000;
            assertArrayEquals(EquilibriumOracle.leftRightDifferences(a), Equilibrium.leftRightDifferences(a));
        }
    }

    @Test
    void averageGapMatchesTheDirectAverages() {
        assertEquals(3, Equilibrium.minAverageDifferenceIndex(new int[] {2, 5, 3, 9, 5, 3}));
        assertEquals(0, Equilibrium.minAverageDifferenceIndex(new int[] {0}));
        Random rnd = new Random(2403);
        for (int round = 0; round < 3000; round++) {
            int n = 1 + rnd.nextInt(12);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(20);
            assertEquals(EquilibriumOracle.minAverageDifferenceIndex(a), Equilibrium.minAverageDifferenceIndex(a));
        }
        assertThrows(IllegalArgumentException.class, () -> Equilibrium.minAverageDifferenceIndex(new int[0]));
    }

    @Test
    void threePartSplitsMatchTheDirectCount() {
        assertEquals(1, Equilibrium.goodSplits(new int[] {1, 1, 1}));
        assertEquals(3, Equilibrium.goodSplits(new int[] {1, 2, 2, 2, 5, 0}));
        assertEquals(0, Equilibrium.goodSplits(new int[] {3, 2, 1}));
        assertEquals(0, Equilibrium.goodSplits(new int[] {5, 5}));
        Random rnd = new Random(2404);
        for (int round = 0; round < 3000; round++) {
            int n = rnd.nextInt(13);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(6);
            assertEquals(EquilibriumOracle.goodSplits(a), Equilibrium.goodSplits(a));
        }
    }

    @Test
    void largeSumsStayLongAndTheInputIsNotChanged() {
        int[] big = {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE};
        assertEquals(3L * Integer.MAX_VALUE, Equilibrium.total(big));
        assertEquals(1, Equilibrium.firstIndex(big));
        assertArrayEquals(new int[] {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE}, big);
        int[] a = {4, 1, -1, 1, 1, -1, 6};
        Equilibrium.allIndices(a);
        Equilibrium.leftRightDifferences(a);
        Equilibrium.goodSplits(new int[] {1, 2, 3});
        assertArrayEquals(new int[] {4, 1, -1, 1, 1, -1, 6}, a);
    }
}
