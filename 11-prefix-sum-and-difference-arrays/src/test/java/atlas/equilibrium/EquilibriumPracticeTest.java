package atlas.equilibrium;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class EquilibriumPracticeTest {
    @Test
    void officialExamples() {
        assertArrayEquals(new int[] {15, 1, 11, 22}, new LeftRightGap().differences(new int[] {10, 4, 8, 3}));
        assertArrayEquals(new int[] {0}, new LeftRightGap().differences(new int[] {1}));
        assertEquals(3, new MinAverageGap().minimumAverageDifference(new int[] {2, 5, 3, 9, 5, 3}));
        assertEquals(0, new MinAverageGap().minimumAverageDifference(new int[] {0}));
        assertEquals(1, new ThreePartSplits().waysToSplit(new int[] {1, 1, 1}));
        assertEquals(3, new ThreePartSplits().waysToSplit(new int[] {1, 2, 2, 2, 5, 0}));
        assertEquals(0, new ThreePartSplits().waysToSplit(new int[] {3, 2, 1}));
    }

    @Test
    void sideDifferencesMatchTheOracleAndTheStandaloneClass() {
        Random rnd = new Random(2405);
        for (int round = 0; round < 3000; round++) {
            int n = 1 + rnd.nextInt(14);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = 1 + rnd.nextInt(100000);
            long[] want = EquilibriumOracle.leftRightDifferences(a);
            int[] got = new LeftRightGap().differences(a);
            for (int i = 0; i < n; i++) assertEquals(want[i], got[i]);
        }
    }

    @Test
    void averageGapMatchesTheOracleAndLargeInputsRun() {
        Random rnd = new Random(2406);
        for (int round = 0; round < 3000; round++) {
            int n = 1 + rnd.nextInt(14);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(30);
            int want = EquilibriumOracle.minAverageDifferenceIndex(a);
            assertEquals(want, Equilibrium.minAverageDifferenceIndex(a));
            assertEquals(want, new MinAverageGap().minimumAverageDifference(a));
        }
        int[] big = new int[100000];
        java.util.Arrays.fill(big, 100000);
        assertEquals(0, Equilibrium.minAverageDifferenceIndex(big));
        assertEquals(0, new MinAverageGap().minimumAverageDifference(big));
    }

    @Test
    void threePartSplitsMatchTheOracleAndTheLargeCountWraps() {
        Random rnd = new Random(2407);
        for (int round = 0; round < 3000; round++) {
            int n = rnd.nextInt(14);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(8);
            int want = EquilibriumOracle.goodSplits(a);
            assertEquals(want, Equilibrium.goodSplits(a));
            assertEquals(want, new ThreePartSplits().waysToSplit(a));
        }
        int[] zeros = new int[100000];
        long ways = 99999L * 99998L / 2;
        assertEquals((int) (ways % 1_000_000_007L), Equilibrium.goodSplits(zeros));
        assertEquals((int) (ways % 1_000_000_007L), new ThreePartSplits().waysToSplit(zeros));
    }
}
