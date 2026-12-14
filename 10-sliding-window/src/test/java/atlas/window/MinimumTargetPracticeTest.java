package atlas.window;

import atlas.window.practice.targetsum.*;
import java.util.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MinimumTargetPracticeTest {
    private static int shortest(int[] a, long target) {
        int best = -1;
        for (int i = 0; i < a.length; i++) {
            long sum = 0;
            for (int j = i; j < a.length; j++) {
                sum += a[j];
                if (sum >= target && (best < 0 || j - i + 1 < best)) best = j - i + 1;
            }
        }
        return best;
    }
    private static int removeEnds(int[] a, int x) {
        int best = -1;
        for (int left = 0; left <= a.length; left++) {
            for (int right = 0; left + right <= a.length; right++) {
                long sum = 0;
                for (int i = 0; i < left; i++) sum += a[i];
                for (int i = a.length - right; i < a.length; i++) sum += a[i];
                if (sum == x && (best < 0 || left + right < best)) best = left + right;
            }
        }
        return best;
    }
    @Test void positiveMinimumOfficialExamplesAndEnumeration() {
        TargetMinimum209 s = new TargetMinimum209();
        assertEquals(2, s.minSubArrayLen(7, new int[] {2, 3, 1, 2, 4, 3}));
        assertEquals(1, s.minSubArrayLen(4, new int[] {1, 4, 4}));
        assertEquals(0, s.minSubArrayLen(11, new int[] {1, 1, 1, 1, 1, 1, 1, 1}));
        Random r = new Random(20912);
        for (int z = 0; z < 1800; z++) {
            int[] a = new int[1 + r.nextInt(10)];
            for (int i = 0; i < a.length; i++) a[i] = 1 + r.nextInt(9);
            int target = 1 + r.nextInt(35), want = shortest(a, target);
            assertEquals(want < 0 ? 0 : want, s.minSubArrayLen(target, a));
        }
    }
    @Test void endRemovalExamplesAndDirectEndEnumeration() {
        TargetEndRemoval1658 s = new TargetEndRemoval1658();
        assertEquals(2, s.minOperations(new int[] {1, 1, 4, 2, 3}, 5));
        assertEquals(-1, s.minOperations(new int[] {5, 6, 7, 8, 9}, 4));
        assertEquals(5, s.minOperations(new int[] {3, 2, 20, 1, 1, 3}, 10));
        Random r = new Random(165812);
        for (int z = 0; z < 1800; z++) {
            int[] a = new int[1 + r.nextInt(9)];
            for (int i = 0; i < a.length; i++) a[i] = 1 + r.nextInt(8);
            int x = 1 + r.nextInt(40);
            assertEquals(removeEnds(a, x), s.minOperations(a, x));
        }
        assertEquals(3, s.minOperations(new int[] {1, 2, 3}, 6));
    }
    @Test void signedDequeExamplesAndIndependentRanges() {
        TargetSignedShortest862 s = new TargetSignedShortest862();
        assertEquals(1, s.shortestSubarray(new int[] {1}, 1));
        assertEquals(-1, s.shortestSubarray(new int[] {1, 2}, 4));
        assertEquals(3, s.shortestSubarray(new int[] {2, -1, 2}, 3));
        assertEquals(3, s.shortestSubarray(new int[] {84, -37, 32, 40, 95}, 167));
        Random r = new Random(86212);
        for (int z = 0; z < 2400; z++) {
            int[] a = new int[1 + r.nextInt(12)];
            for (int i = 0; i < a.length; i++) a[i] = r.nextInt(19) - 9;
            int k = 1 + r.nextInt(30);
            int[] copy = a.clone();
            assertEquals(shortest(a, k), s.shortestSubarray(a, k));
            assertArrayEquals(copy, a);
        }
        int[] large = new int[100000];
        Arrays.fill(large, 100000);
        assertEquals(10000, s.shortestSubarray(large, 1000000000));
    }
}
