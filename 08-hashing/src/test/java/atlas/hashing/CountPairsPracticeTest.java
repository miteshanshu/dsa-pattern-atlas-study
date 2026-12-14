package atlas.hashing;

import atlas.hashing.nativeadapters.DifferencePairs2006;
import atlas.hashing.nativeadapters.FourSumCount454;
import atlas.hashing.nativeadapters.AndTriples982;
import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CountPairsPracticeTest {
    private static int differenceOracle(int[] a, int k) {
        int result = 0;
        for (int i = 0; i < a.length; i++) for (int j = i + 1; j < a.length; j++) {
            if (Math.abs((long) a[i] - a[j]) == k) result++;
        }
        return result;
    }

    private static int fourOracle(int[] a, int[] b, int[] c, int[] d) {
        int count = 0;
        for (int x : a) for (int y : b) for (int z : c) for (int w : d) {
            if ((long) x + y + z + w == 0) count++;
        }
        return count;
    }

    /** Sets of one-bit positions avoid repeating the native bitwise predicate. */
    private static int tripleOracle(int[] a) {
        int count = 0;
        for (int x : a) for (int y : a) for (int z : a) {
            boolean commonOne = false;
            for (int column = 0; column < 16; column++) {
                int place = (int) Math.pow(2, column);
                if ((x / place) % 2 == 1 && (y / place) % 2 == 1 && (z / place) % 2 == 1) {
                    commonOne = true;
                    break;
                }
            }
            if (!commonOne) count++;
        }
        return count;
    }

    @Test void differencePairsAgainstAllIndexPairs() {
        var solution = new DifferencePairs2006();
        Random random = new Random(2006);
        assertEquals(4, solution.countKDifference(new int[]{1, 2, 2, 1}, 1));
        for (int trial = 0; trial < 5000; trial++) {
            int[] a = new int[1 + random.nextInt(30)];
            for (int i = 0; i < a.length; i++) a[i] = 1 + random.nextInt(100);
            int k = 1 + random.nextInt(99);
            int[] before = a.clone();
            assertEquals(differenceOracle(a, k), solution.countKDifference(a, k));
            assertArrayEquals(before, a);
        }
    }

    @Test void fourArrayTuplesAgainstFourNestedLoops() {
        var solution = new FourSumCount454();
        Random random = new Random(454);
        for (int trial = 0; trial < 3000; trial++) {
            int n = 1 + random.nextInt(5);
            int[][] a = new int[4][n];
            for (int[] row : a) for (int i = 0; i < n; i++) row[i] = random.nextInt(9) - 4;
            assertEquals(fourOracle(a[0], a[1], a[2], a[3]),
                    solution.fourSumCount(a[0], a[1], a[2], a[3]));
        }
        int m = 1 << 28;
        assertEquals(1, solution.fourSumCount(new int[]{m}, new int[]{m}, new int[]{-m}, new int[]{-m}));
        int[] zeros = new int[200];
        assertEquals(1600000000, solution.fourSumCount(zeros, zeros, zeros, zeros));
    }

    @Test void orderedTriplesIncludeRepeatedIndices() {
        var solution = new AndTriples982();
        assertEquals(12, solution.countTriplets(new int[]{2, 1, 3}));
        assertEquals(27, solution.countTriplets(new int[]{0, 0, 0}));
        for (int word = 0; word < 4096; word++) {
            int rest = word;
            int[] a = new int[4];
            for (int i = 0; i < a.length; i++) {
                a[i] = rest % 8;
                rest /= 8;
            }
            int[] before = a.clone();
            assertEquals(tripleOracle(a), solution.countTriplets(a));
            assertArrayEquals(before, a);
        }
        Random random = new Random(982);
        for (int trial = 0; trial < 1000; trial++) {
            int[] a = new int[1 + random.nextInt(8)];
            for (int i = 0; i < a.length; i++) a[i] = random.nextInt(65536);
            assertEquals(tripleOracle(a), solution.countTriplets(a));
        }
        assertEquals(1000000000, solution.countTriplets(new int[1000]));
        assertEquals(0, solution.countTriplets(new int[]{65535, 65535}));
    }
}
