package atlas.hashing;

import atlas.hashing.adapters.windowdistinct.NearbyDuplicate219;
import atlas.hashing.adapters.windowdistinct.DistinctSum2461;
import atlas.hashing.adapters.windowdistinct.ExactDistinct992;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class WindowDistinctNativeTest {
    @Test void originalJudgeMethodsAgainstGeneralApis() {
        Random random = new Random(812219);
        var nearby = new NearbyDuplicate219();
        var sum = new DistinctSum2461();
        var exact = new ExactDistinct992();
        for (int t = 0; t < 10000; t++) {
            int n = 1 + random.nextInt(35);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = 1 + random.nextInt(n);
            int[] before = a.clone();
            int k = 1 + random.nextInt(n), distance = random.nextInt(n + 3);
            assertEquals(DistinctWindowPractice.nearbyDuplicate(a, distance), nearby.containsNearbyDuplicate(a, distance));
            assertEquals(DistinctWindowPractice.maximumDistinctSum(a, k).orElse(0), sum.maximumSubarraySum(a, k));
            assertEquals(DistinctWindowPractice.exactlyDistinct(a, k), exact.subarraysWithKDistinct(a, k));
            assertArrayEquals(before, a);
        }
    }
    @Test void officialBoundsAndRepeatedCalls() {
        var nearby = new NearbyDuplicate219();
        assertFalse(nearby.containsNearbyDuplicate(new int[] {1,1},0));
        assertTrue(nearby.containsNearbyDuplicate(new int[] {Integer.MIN_VALUE,5,Integer.MIN_VALUE},2));
        assertFalse(nearby.containsNearbyDuplicate(new int[] {1,2,3},100000));
        var sum = new DistinctSum2461();
        int[] a = new int[100000];
        for (int i = 0; i < a.length; i++) a[i] = i + 1;
        assertEquals(5000050000L,sum.maximumSubarraySum(a,100000));
        assertEquals(0,sum.maximumSubarraySum(new int[] {4,4,4},3));
        var exact = new ExactDistinct992();
        java.util.Arrays.fill(a,1);
        assertEquals(200010000,exact.subarraysWithKDistinct(java.util.Arrays.copyOf(a,20000),1));
        assertEquals(3,exact.subarraysWithKDistinct(new int[] {1,2,1,3,4},3));
        assertEquals(0,exact.subarraysWithKDistinct(new int[] {1,1},2));
    }
}
