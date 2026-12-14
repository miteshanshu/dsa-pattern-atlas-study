package atlas.hashing;

import java.util.Optional;
import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TwoSumTest {
    @Test void distinctIndicesAndFirstOccurrencePolicy() {
        assertTrue(TwoSum.byComplement(new int[]{3}, 6).isEmpty());
        assertEquals(Optional.of(new TwoSum.Pair(0, 1)), TwoSum.byComplement(new int[]{3, 3}, 6));
        assertEquals(Optional.of(new TwoSum.Pair(0, 2)), TwoSum.byComplement(new int[]{1, 1, 5}, 6));
        assertEquals(Optional.of(new TwoSum.Pair(1, 2)), TwoSum.byComplement(new int[]{2, 3, 3, 4}, 6));
        assertEquals(Optional.of(new TwoSum.Pair(0, 3)), TwoSum.bySortedCopy(new int[]{2, 3, 3, 4}, 6));
    }
    @Test void extremesNeverBecomeWrappedMatches() {
        int m = Integer.MAX_VALUE, n = Integer.MIN_VALUE;
        for (int[] a : new int[][]{{m,m}, {n,n}, {}, {0}}) {
            int target = a.length > 0 && a[0] == m ? -2 : 0;
            assertTrue(TwoSum.byComplement(a, target).isEmpty());
            assertTrue(TwoSum.bySortedCopy(a, target).isEmpty());
            assertTrue(TwoSum.byEarlierScan(a, target).isEmpty());
        }
        assertEquals(Optional.of(new TwoSum.Pair(0,1)), TwoSum.byComplement(new int[]{n,m}, -1));
        assertEquals(Optional.of(new TwoSum.Pair(0,1)), TwoSum.byComplement(new int[]{n,0}, n));
    }
    @Test void nullAndResultValidation() {
        assertThrows(NullPointerException.class, () -> TwoSum.byComplement(null, 0));
        assertThrows(NullPointerException.class, () -> TwoSum.byEarlierScan(null, 0));
        assertThrows(NullPointerException.class, () -> TwoSum.bySortedCopy(null, 0));
        assertThrows(IllegalArgumentException.class, () -> new TwoSum.Pair(1,1));
        assertThrows(IllegalArgumentException.class, () -> new TwoSum.Pair(-1,1));
        assertThrows(IllegalArgumentException.class, () -> new TwoSum.Pair(2,1));
        int[] a = {8,-2}; var answer = TwoSum.byComplement(a,6); a[0] = 9;
        assertEquals(Optional.of(new TwoSum.Pair(0,1)), answer);
    }
    @Test void exhaustiveSmallArraysAndIndependentLongSumOracle() {
        for (int length = 0; length <= 6; length++) {
            int combinations = (int) Math.pow(5, length);
            for (int code = 0; code < combinations; code++) {
                int[] a = new int[length]; int remaining = code;
                for (int i=0;i<length;i++) { a[i] = remaining % 5 - 2; remaining /= 5; }
                for (int target=-5;target<=5;target++) compare(a,target);
            }
        }
    }
    @Test void fullSignedRandomInputsAndUnchangedArrays() {
        Random r = new Random(805);
        for (int trial=0;trial<5000;trial++) {
            int[] a = new int[r.nextInt(30)];
            for (int i=0;i<a.length;i++) a[i] = r.nextBoolean() ? r.nextInt() : r.nextInt(21)-10;
            compare(a,r.nextInt());
            if (a.length>=2) {
                long sum = (long)a[0] + a[a.length-1];
                if (sum>=Integer.MIN_VALUE && sum<=Integer.MAX_VALUE) compare(a,(int)sum);
            }
        }
    }
    private static void compare(int[] a, int target) {
        int[] before = a.clone();
        TwoSum.Pair expected = null;
        // Enumerate all witnesses, then choose by the explicitly stated order.
        for (int i=0;i<a.length;i++) for (int j=i+1;j<a.length;j++) {
            if ((long)a[i]+a[j] == target && (expected==null || j<expected.secondIndex()
                    || (j==expected.secondIndex() && i<expected.firstIndex()))) expected = new TwoSum.Pair(i,j);
        }
        assertEquals(Optional.ofNullable(expected), TwoSum.byComplement(a,target));
        assertEquals(Optional.ofNullable(expected), TwoSum.byEarlierScan(a,target));
        var sorted = TwoSum.bySortedCopy(a,target);
        assertEquals(expected!=null, sorted.isPresent());
        sorted.ifPresent(p -> assertEquals((long)target, (long)a[p.firstIndex()]+a[p.secondIndex()]));
        assertArrayEquals(before,a);
    }
}
