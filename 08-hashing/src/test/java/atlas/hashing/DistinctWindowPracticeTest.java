package atlas.hashing;

import static org.junit.jupiter.api.Assertions.*;
import java.util.OptionalLong;
import java.util.Random;
import org.junit.jupiter.api.Test;

class DistinctWindowPracticeTest {
    private static boolean nearby(int[] a, int k) {
        for (int i = 0; i < a.length; i++)
            for (int j = i + 1; j < a.length; j++)
                if (j - i <= k && a[i] == a[j]) return true;
        return false;
    }
    private static int distinct(int[] a, int left, int right) {
        int count = 0;
        for (int i = left; i <= right; i++) {
            int previous = left;
            while (previous < i && a[previous] != a[i]) previous++;
            if (previous == i) count++;
        }
        return count;
    }
    private static long exact(int[] a, int k) {
        long count = 0;
        for (int l = 0; l < a.length; l++)
            for (int r = l; r < a.length; r++) if (distinct(a, l, r) == k) count++;
        return count;
    }
    private static OptionalLong max(int[] a, int k) {
        boolean found = false; long best = Long.MIN_VALUE;
        for (int l = 0; l + k <= a.length; l++) {
            if (distinct(a, l, l + k - 1) != k) continue;
            long sum = 0;
            for (int at = l; at < l + k; at++) sum += a[at];
            found = true; best = Math.max(best, sum);
        }
        return found ? OptionalLong.of(best) : OptionalLong.empty();
    }
    @Test void officialExamples() {
        assertTrue(DistinctWindowPractice.nearbyDuplicate(new int[] {1,2,3,1}, 3));
        assertTrue(DistinctWindowPractice.nearbyDuplicate(new int[] {1,0,1,1}, 1));
        assertFalse(DistinctWindowPractice.nearbyDuplicate(new int[] {1,2,3,1,2,3}, 2));
        assertEquals(OptionalLong.of(15), DistinctWindowPractice.maximumDistinctSum(new int[] {1,5,4,2,9,9,9}, 3));
        assertEquals(OptionalLong.empty(), DistinctWindowPractice.maximumDistinctSum(new int[] {4,4,4}, 3));
        assertEquals(7, DistinctWindowPractice.exactlyDistinct(new int[] {1,2,1,2,3}, 2));
        assertEquals(3, DistinctWindowPractice.exactlyDistinct(new int[] {1,2,1,3,4}, 3));
    }
    @Test void randomAgainstIndependentRanges() {
        Random random = new Random(2461992);
        for (int t = 0; t < 4000; t++) {
            int[] a = new int[random.nextInt(14)];
            for (int i = 0; i < a.length; i++) a[i] = random.nextInt(9) - 4;
            int[] before = a.clone();
            int k = 1 + random.nextInt(16);
            assertEquals(nearby(a,k), DistinctWindowPractice.nearbyDuplicate(a,k));
            assertEquals(nearby(a,0), DistinctWindowPractice.nearbyDuplicate(a,0));
            assertEquals(max(a,k), DistinctWindowPractice.maximumDistinctSum(a,k));
            assertEquals(exact(a,k), DistinctWindowPractice.exactlyDistinct(a,k));
            long atMost = 0;
            for (int c = 1; c <= k; c++) atMost += exact(a,c);
            assertEquals(atMost, DistinctWindowPractice.atMostDistinct(a,k));
            assertArrayEquals(before,a);
        }
    }
    @Test void boundariesAndLongTotals() {
        assertEquals(OptionalLong.of(-3), DistinctWindowPractice.maximumDistinctSum(new int[] {-2,-1,-7},2));
        assertEquals(OptionalLong.of(4294967293L), DistinctWindowPractice.maximumDistinctSum(new int[] {Integer.MAX_VALUE,Integer.MAX_VALUE-1},2));
        assertFalse(DistinctWindowPractice.nearbyDuplicate(new int[] {1,2},Integer.MAX_VALUE));
        assertTrue(DistinctWindowPractice.nearbyDuplicate(new int[] {1,1},Integer.MAX_VALUE));
        assertEquals(0,DistinctWindowPractice.exactlyDistinct(new int[] {1},Integer.MIN_VALUE));
        assertEquals(0,DistinctWindowPractice.atMostDistinct(new int[] {1},-1));
        assertEquals(5000050000L,DistinctWindowPractice.exactlyDistinct(new int[100000],1));
        assertEquals(OptionalLong.empty(),DistinctWindowPractice.maximumDistinctSum(new int[0],1));
        assertThrows(NullPointerException.class,()->DistinctWindowPractice.nearbyDuplicate(null,1));
        assertThrows(NullPointerException.class,()->DistinctWindowPractice.maximumDistinctSum(null,1));
        assertThrows(NullPointerException.class,()->DistinctWindowPractice.exactlyDistinct(null,1));
        assertThrows(IllegalArgumentException.class,()->DistinctWindowPractice.nearbyDuplicate(new int[0],-1));
        assertThrows(IllegalArgumentException.class,()->DistinctWindowPractice.maximumDistinctSum(new int[0],0));
    }
}
