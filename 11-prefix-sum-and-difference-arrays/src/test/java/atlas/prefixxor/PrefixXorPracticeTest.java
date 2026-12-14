package atlas.prefixxor;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PrefixXorPracticeTest {
    @Test
    void officialExamples() {
        assertEquals(8, new XorOperation().xorOperation(5, 0));
        assertEquals(8, new XorOperation().xorOperation(4, 3));
        assertArrayEquals(new int[] {2, 7, 14, 8}, new XorQueries().xorQueries(new int[] {1, 3, 4, 8}, new int[][] {{0, 1}, {1, 2}, {0, 3}, {3, 3}}));
        assertArrayEquals(new int[] {8, 0, 4, 4}, new XorQueries().xorQueries(new int[] {4, 8, 2, 10}, new int[][] {{2, 3}, {1, 3}, {0, 0}, {0, 3}}));
        assertEquals(4, new TripletCounter().countTriplets(new int[] {2, 3, 1, 6, 7}));
        assertEquals(10, new TripletCounter().countTriplets(new int[] {1, 1, 1, 1, 1}));
    }

    @Test
    void xorOperationMatchTheMainClassAndLargeInputsRun() {
        Random rnd = new Random(3005);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + rnd.nextInt(20);
            int start = rnd.nextInt(50);
            int want = PrefixXorOracle.xorOfArray(n, start);
            assertEquals(want, PrefixXor.xorOfArray(n, start));
            assertEquals(want, new XorOperation().xorOperation(n, start));
        }
        int want = PrefixXor.xorOfArray(1000, 1000);
        assertEquals(want, new XorOperation().xorOperation(1000, 1000));
    }

    @Test
    void xorQueriesMatchTheMainClassAndLargeInputsRun() {
        Random rnd = new Random(3006);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + rnd.nextInt(12);
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) arr[i] = 1 + rnd.nextInt(20);
            int q = 1 + rnd.nextInt(6);
            int[][] queries = new int[q][];
            for (int i = 0; i < q; i++) {
                int left = rnd.nextInt(n), right = left + rnd.nextInt(n - left);
                queries[i] = new int[] {left, right};
            }
            int[] want = PrefixXorOracle.rangeXorQueries(arr, queries);
            assertArrayEquals(want, PrefixXor.rangeXorQueries(arr, queries));
            assertArrayEquals(want, new XorQueries().xorQueries(arr, queries));
        }
        int[] big = new int[30000];
        for (int i = 0; i < big.length; i++) big[i] = i + 1;
        int[][] qs = {{0, 29999}, {123, 4567}, {29999, 29999}};
        assertArrayEquals(PrefixXor.rangeXorQueries(big, qs), new XorQueries().xorQueries(big, qs));
    }

    @Test
    void countTripletsMatchTheMainClassAndLargeInputsRun() {
        Random rnd = new Random(3007);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + rnd.nextInt(10);
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) arr[i] = 1 + rnd.nextInt(8);
            int want = PrefixXorOracle.countTriplets(arr);
            assertEquals(want, PrefixXor.countTriplets(arr));
            assertEquals(want, new TripletCounter().countTriplets(arr));
        }
        int[] big = new int[300];
        java.util.Arrays.fill(big, 100000000);
        assertEquals(PrefixXor.countTriplets(big), new TripletCounter().countTriplets(big));
    }
}
