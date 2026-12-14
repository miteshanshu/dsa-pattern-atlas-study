package atlas.prefixxor;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PrefixXorTest {
    @Test
    void prefixXorsOnTheLessonArrayAndSmallCases() {
        assertArrayEquals(new int[] {0, 1, 2, 6, 14}, PrefixXor.prefixXors(new int[] {1, 3, 4, 8}));
        assertArrayEquals(new int[] {0}, PrefixXor.prefixXors(new int[0]));
        assertArrayEquals(new int[] {0, 7}, PrefixXor.prefixXors(new int[] {7}));
        assertEquals(8, PrefixXor.xorOfArray(5, 0));
        assertEquals(8, PrefixXor.xorOfArray(4, 3));
        assertEquals(3, PrefixXor.xorOfArray(1, 3));
    }

    @Test
    void nullChecksAndBadSizes() {
        assertThrows(NullPointerException.class, () -> PrefixXor.prefixXors(null));
        assertThrows(NullPointerException.class, () -> PrefixXor.rangeXorQueries(null, new int[0][]));
        assertThrows(NullPointerException.class, () -> PrefixXor.rangeXorQueries(new int[] {1}, null));
        assertThrows(NullPointerException.class, () -> PrefixXor.countTriplets(null));
        assertThrows(IllegalArgumentException.class, () -> PrefixXor.xorOfArray(0, 5));
        assertThrows(IllegalArgumentException.class, () -> PrefixXor.xorOfArray(-2, 5));
        assertEquals(0, PrefixXor.countTriplets(new int[] {5}));
        assertEquals(0, PrefixXor.countTriplets(new int[0]));
        assertArrayEquals(new int[0], PrefixXor.rangeXorQueries(new int[] {1}, new int[0][]));
    }

    @Test
    void rangeQueriesMatchTheDirectWalks() {
        Random rnd = new Random(3001);
        for (int round = 0; round < 3000; round++) {
            int n = 1 + rnd.nextInt(12);
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) arr[i] = rnd.nextInt(16);
            int q = 1 + rnd.nextInt(6);
            int[][] queries = new int[q][];
            for (int i = 0; i < q; i++) {
                int left = rnd.nextInt(n), right = left + rnd.nextInt(n - left);
                queries[i] = new int[] {left, right};
            }
            assertArrayEquals(PrefixXorOracle.rangeXorQueries(arr, queries), PrefixXor.rangeXorQueries(arr, queries));
        }
    }

    @Test
    void tripletsMatchTheDirectSplits() {
        Random rnd = new Random(3002);
        for (int round = 0; round < 3000; round++) {
            int n = 1 + rnd.nextInt(10);
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) arr[i] = 1 + rnd.nextInt(8);
            assertEquals(PrefixXorOracle.countTriplets(arr), PrefixXor.countTriplets(arr));
        }
        assertEquals(4, PrefixXor.countTriplets(new int[] {2, 3, 1, 6, 7}));
        assertEquals(10, PrefixXor.countTriplets(new int[] {1, 1, 1, 1, 1}));
    }

    @Test
    void xorOfArrayMatchesTheBuiltArray() {
        Random rnd = new Random(3003);
        for (int round = 0; round < 3000; round++) {
            int n = 1 + rnd.nextInt(20);
            int start = rnd.nextInt(50);
            assertEquals(PrefixXorOracle.xorOfArray(n, start), PrefixXor.xorOfArray(n, start));
        }
        assertEquals(PrefixXorOracle.xorOfArray(1000, 1000), PrefixXor.xorOfArray(1000, 1000));
    }

    @Test
    void largeValuesAndZeroRanges() {
        int big = 1000000000;
        assertArrayEquals(new int[] {0, big, 0, big}, PrefixXor.prefixXors(new int[] {big, big, big}));
        int[] arr = {big, 1, big};
        int[][] queries = {{0, 2}, {1, 1}, {0, 0}, {2, 2}};
        assertArrayEquals(new int[] {1, 1, big, big}, PrefixXor.rangeXorQueries(arr, queries));
        int[] all = new int[300];
        java.util.Arrays.fill(all, 7);
        assertEquals(PrefixXorOracle.countTriplets(all), PrefixXor.countTriplets(all));
    }

    @Test
    void tripletCountFormulaOnEqualRuns() {
        for (int n = 1; n <= 40; n++) {
            int[] ones = new int[n];
            java.util.Arrays.fill(ones, 1);
            assertEquals(PrefixXorOracle.countTriplets(ones), PrefixXor.countTriplets(ones), "n=" + n);
        }
    }
}
