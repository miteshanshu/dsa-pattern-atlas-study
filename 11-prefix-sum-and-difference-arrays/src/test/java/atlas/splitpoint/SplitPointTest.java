package atlas.splitpoint;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.Test;

class SplitPointTest {
    private static int[] randomArray(Random rnd, int n, int bound) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = rnd.nextInt(bound) - bound / 2;
        return a;
    }

    @Test
    void lessonArraysMatchTheWorkedExample() {
        int[] a = {3, -1, 4, -2, 5, -3};
        assertArrayEquals(new long[] {3, 3, 6, 6, 9, 9}, SplitPoint.prefixBestSubarray(a));
        assertArrayEquals(new long[] {9, 7, 7, 5, 5, -3}, SplitPoint.suffixBestSubarray(a));
        assertEquals(11, SplitPoint.lessonBest());
        assertEquals(3, SplitPoint.bestTwoSubarraysCut(a));
    }

    @Test
    void prefixAndSuffixBestMatchScansOnRandomArrays() {
        Random rnd = new Random(3801);
        for (int t = 0; t < 500; t++) {
            int[] a = randomArray(rnd, 1 + rnd.nextInt(14), 20);
            long[] pre = SplitPoint.prefixBestSubarray(a), suf = SplitPoint.suffixBestSubarray(a);
            for (int i = 0; i < a.length; i++) {
                assertEquals(SplitPointOracle.bestRunIn(a, 0, i), pre[i]);
                assertEquals(SplitPointOracle.bestRunIn(a, i, a.length - 1), suf[i]);
            }
        }
    }

    @Test
    void bestTwoSubarraysMatchesPairSearchOnRandomArrays() {
        Random rnd = new Random(3802);
        for (int t = 0; t < 1000; t++) {
            int[] a = randomArray(rnd, 2 + rnd.nextInt(9), 16);
            assertEquals(SplitPointOracle.bestTwoRunsByPairs(a), SplitPoint.bestTwoSubarrays(a));
            assertEquals(SplitPointOracle.bestTwoRunsByCuts(a), SplitPoint.bestTwoSubarrays(a));
        }
    }

    @Test
    void bestCutIsTheSmallestCutReachingTheBest() {
        Random rnd = new Random(3803);
        for (int t = 0; t < 500; t++) {
            int[] a = randomArray(rnd, 2 + rnd.nextInt(9), 8);
            int cut = SplitPoint.bestTwoSubarraysCut(a);
            long best = SplitPointOracle.bestTwoRunsByPairs(a);
            assertEquals(best, SplitPointOracle.bestRunIn(a, 0, cut - 1) + SplitPointOracle.bestRunIn(a, cut, a.length - 1));
            for (int k = 1; k < cut; k++) {
                assertEquals(true, SplitPointOracle.bestRunIn(a, 0, k - 1) + SplitPointOracle.bestRunIn(a, k, a.length - 1) < best);
            }
        }
    }

    @Test
    void shortAndBadInputAreRejected() {
        assertEquals(0, SplitPoint.prefixBestSubarray(new int[0]).length);
        assertEquals(0, SplitPoint.suffixBestSubarray(new int[0]).length);
        assertThrows(IllegalArgumentException.class, () -> SplitPoint.bestTwoSubarrays(new int[] {5}));
        assertThrows(IllegalArgumentException.class, () -> SplitPoint.bestAtCut(new long[] {1, 2}, new long[] {1}));
        assertThrows(NullPointerException.class, () -> SplitPoint.prefixBestSubarray(null));
        assertThrows(IllegalArgumentException.class, () -> SplitPointOracle.bestRunIn(new int[] {1, 2}, 1, 2));
    }
}
