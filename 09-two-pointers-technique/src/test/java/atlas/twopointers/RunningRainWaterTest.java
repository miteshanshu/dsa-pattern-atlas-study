package atlas.twopointers;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RunningRainWaterTest {
    private static int[] oracle(int[] h) {
        int[] result = new int[h.length];
        for (int i = 0; i < h.length; i++) {
            int a = h[i], b = h[i];
            for (int j = 0; j < i; j++) if (h[j] > a) a = h[j];
            for (int j = i + 1; j < h.length; j++) if (h[j] > b) b = h[j];
            result[i] = (a < b ? a : b) - h[i];
        }
        return result;
    }
    private static void check(int[] h) {
        int[] before = h.clone(), expected = oracle(h);
        long sum = 0;
        for (int d : expected) sum += d;
        assertEquals(sum, RunningRainWater.rescan(h).volume());
        assertEquals(sum, RunningRainWater.prefixSuffix(h).volume());
        var result = RunningRainWater.twoPointers(h);
        assertEquals(sum, result.volume());
        assertEquals(h.length, result.settledColumns());
        assertEquals(2L * h.length, result.heightReads());
        assertEquals((long) h.length * (h.length + 2L), RunningRainWater.rescan(h).heightReads());
        assertEquals(3L * h.length, RunningRainWater.prefixSuffix(h).heightReads());
        var peak = RunningRainWater.splitAtPeak(h);
        assertEquals(sum, peak.volume());
        assertEquals(h.length == 0 ? 0 : 2L * h.length - 1, peak.heightReads());
        assertArrayEquals(expected, RunningRainWater.depths(h));
        assertArrayEquals(before, h);
        int[] changed = RunningRainWater.depths(h);
        if (changed.length > 0) changed[0] = -1;
        assertArrayEquals(expected, RunningRainWater.depths(h));
    }
    @Test void exhaustiveSmallTerrain() {
        for (int n = 0; n <= 8; n++) {
            int count = 1 << (2 * n);
            for (int code = 0; code < count; code++) {
                int[] h = new int[n]; int bits = code;
                for (int i = 0; i < n; i++) { h[i] = bits & 3; bits >>>= 2; }
                check(h);
            }
        }
    }
    @Test void officialAndStructuralExamples() {
        check(new int[] {0,1,0,2,1,0,1,3,2,1,2,1});
        check(new int[] {4,2,0,3,2,5});
        assertEquals(6, RunningRainWater.twoPointers(new int[] {0,1,0,2,1,0,1,3,2,1,2,1}).volume());
        assertEquals(9, RunningRainWater.twoPointers(new int[] {4,2,0,3,2,5}).volume());
        for (int[] h : new int[][] {{}, {7}, {3,0}, {3,3,3}, {1,2,3,4}, {4,3,2,1}, {0,0,0}, {3,0,3}, {5,4,1,2}, {3,1,1,3}}) check(h);
    }
    @Test void randomWithSymmetryAndTranslation() {
        Random random = new Random(911);
        for (int q = 0; q < 15000; q++) {
            int[] h = new int[random.nextInt(45)];
            for (int i = 0; i < h.length; i++) h[i] = random.nextInt(500);
            check(h);
            int[] reversed = new int[h.length], shifted = h.clone();
            for (int i = 0; i < h.length; i++) { reversed[i] = h[h.length-1-i]; shifted[i] += 37; }
            long total = RunningRainWater.twoPointers(h).volume();
            assertEquals(total, RunningRainWater.twoPointers(reversed).volume());
            assertEquals(total, RunningRainWater.twoPointers(shifted).volume());
        }
    }
    @Test void fullIntAndLargeLinearWalks() {
        check(new int[] {Integer.MAX_VALUE, 0, 0, Integer.MAX_VALUE});
        assertEquals(4294967294L, RunningRainWater.twoPointers(new int[] {Integer.MAX_VALUE, 0, 0, Integer.MAX_VALUE}).volume());
        int[] h = new int[200000]; h[0] = h[h.length-1] = Integer.MAX_VALUE;
        long expected = (h.length - 2L) * Integer.MAX_VALUE;
        assertEquals(expected, RunningRainWater.twoPointers(h).volume());
        assertEquals(expected, RunningRainWater.prefixSuffix(h).volume());
        assertEquals(expected, RunningRainWater.splitAtPeak(h).volume());
        assertEquals(h.length, RunningRainWater.twoPointers(h).settledColumns());
        Arrays.fill(h, Integer.MAX_VALUE);
        assertEquals(0, RunningRainWater.twoPointers(h).volume());
    }
    @Test void invalidInputRejectedWithoutMutation() {
        assertThrows(NullPointerException.class, () -> RunningRainWater.rescan(null));
        assertThrows(NullPointerException.class, () -> RunningRainWater.prefixSuffix(null));
        assertThrows(NullPointerException.class, () -> RunningRainWater.twoPointers(null));
        assertThrows(NullPointerException.class, () -> RunningRainWater.splitAtPeak(null));
        assertThrows(NullPointerException.class, () -> RunningRainWater.depths(null));
        int[] h = {4, -1, 5}, before = h.clone();
        assertThrows(IllegalArgumentException.class, () -> RunningRainWater.rescan(h));
        assertThrows(IllegalArgumentException.class, () -> RunningRainWater.prefixSuffix(h));
        assertThrows(IllegalArgumentException.class, () -> RunningRainWater.twoPointers(h));
        assertThrows(IllegalArgumentException.class, () -> RunningRainWater.splitAtPeak(h));
        assertThrows(IllegalArgumentException.class, () -> RunningRainWater.depths(h));
        assertArrayEquals(before, h);
    }
}
