package atlas.twopointers;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TwoAnchorQuadruplesTest {
    private static void check(int[] a, long target) {
        long equal = 0, below = 0;
        int[] before = a.clone();
        for (int i = 0; i < a.length; i++) for (int j = i+1; j < a.length; j++)
            for (int k = j+1; k < a.length; k++) for (int l = k+1; l < a.length; l++) {
                long sum = (long) a[i] + a[j] + a[k] + a[l];
                if (sum == target) equal++;
                if (sum < target) below++;
            }
        assertEquals(BigInteger.valueOf(equal), TwoAnchorQuadruples.equalByEnumeration(a, target));
        assertEquals(BigInteger.valueOf(equal), TwoAnchorQuadruples.equalByPointers(a, target));
        assertEquals(BigInteger.valueOf(equal), TwoAnchorQuadruples.equalByPairPrefix(a, target));
        assertEquals(BigInteger.valueOf(below), TwoAnchorQuadruples.below(a, target));
        assertEquals(BigInteger.valueOf(equal), TwoAnchorQuadruples.inRange(a, target, target));
        assertArrayEquals(before, a);
    }
    private static void all(int[] a, int at) {
        if (at == a.length) { for (long t = -8; t <= 8; t++) check(a, t); return; }
        for (int x : new int[]{-2, 0, 2}) { a[at] = x; all(a, at+1); }
    }
    @Test void exhaustiveIncreasingPositionSelections() {
        for (int n = 0; n <= 7; n++) all(new int[n], 0);
    }
    @Test void fullIntInputsAndLongTargets() {
        Random r = new Random(905);
        for (int q = 0; q < 12000; q++) {
            int[] a = new int[r.nextInt(14)];
            for (int i = 0; i < a.length; i++) a[i] = q%2 == 0 ? r.nextInt() : r.nextInt(11)-5;
            check(a, q%3 == 0 ? Long.MIN_VALUE : q%3 == 1 ? Long.MAX_VALUE : r.nextInt(25)-12);
        }
        for (long target : new long[]{4L*Integer.MAX_VALUE,4L*Integer.MIN_VALUE,-2,0,-294967296L})
            check(new int[]{Integer.MIN_VALUE,Integer.MIN_VALUE,Integer.MIN_VALUE,Integer.MIN_VALUE,
                    Integer.MAX_VALUE,Integer.MAX_VALUE,Integer.MAX_VALUE,Integer.MAX_VALUE},target);
    }
    @Test void duplicateAnchorOwnershipAndPairRuns() {
        assertEquals(BigInteger.valueOf(5),TwoAnchorQuadruples.equalByPointers(new int[5],0));
        assertEquals(BigInteger.valueOf(3),TwoAnchorQuadruples.equalByPointers(new int[]{1,0,-1,0,-2,2},0));
        check(new int[]{-2,-2,0,0,0,2,2},0);
        check(new int[]{1,1,1,2,2,2,3,3},7);
    }
    @Test void inclusiveIntervalsWithoutSubtractingOne() {
        int[] a = {1,0,-1,0,-2,2};
        assertEquals(BigInteger.valueOf(9),TwoAnchorQuadruples.inRange(a,-1,1));
        assertEquals(BigInteger.valueOf(15),TwoAnchorQuadruples.inRange(a,Long.MIN_VALUE,Long.MAX_VALUE));
        assertEquals(BigInteger.ZERO,TwoAnchorQuadruples.inRange(a,Long.MIN_VALUE,Long.MIN_VALUE));
        assertEquals(BigInteger.ZERO,TwoAnchorQuadruples.inRange(a,Long.MAX_VALUE,Long.MAX_VALUE));
        assertEquals(BigInteger.valueOf(6),TwoAnchorQuadruples.below(a,0));
    }
    @Test void exactCountBeyondLongAndLargeBoundaryShortcuts() {
        int[] a = new int[200000];
        BigInteger n = BigInteger.valueOf(a.length);
        BigInteger count = n.multiply(n.subtract(BigInteger.ONE)).multiply(n.subtract(BigInteger.TWO))
                .multiply(n.subtract(BigInteger.valueOf(3))).divide(BigInteger.valueOf(24));
        assertTrue(count.bitLength()>63);
        assertEquals(count,TwoAnchorQuadruples.equalByPointers(a,0));
        assertEquals(count,TwoAnchorQuadruples.below(a,1));
        assertEquals(count,TwoAnchorQuadruples.inRange(a,Long.MIN_VALUE,Long.MAX_VALUE));
        assertEquals(BigInteger.ZERO,TwoAnchorQuadruples.equalByPointers(a,1));
    }
    @Test void pairPrefixCannotReuseAnIndexAndContractsFailClearly() {
        assertEquals(BigInteger.ZERO,TwoAnchorQuadruples.equalByPairPrefix(new int[]{1,2,4,8},6));
        assertEquals(BigInteger.ONE,TwoAnchorQuadruples.equalByPairPrefix(new int[]{1,2,4,8},15));
        assertEquals(BigInteger.valueOf(210),TwoAnchorQuadruples.equalByPairPrefix(new int[10],0));
        assertThrows(NullPointerException.class,()->TwoAnchorQuadruples.equalByEnumeration(null,0));
        assertThrows(NullPointerException.class,()->TwoAnchorQuadruples.equalByPointers(null,0));
        assertThrows(NullPointerException.class,()->TwoAnchorQuadruples.equalByPairPrefix(null,0));
        assertThrows(NullPointerException.class,()->TwoAnchorQuadruples.below(null,0));
        assertThrows(NullPointerException.class,()->TwoAnchorQuadruples.inRange(null,0,1));
        assertThrows(IllegalArgumentException.class,()->TwoAnchorQuadruples.inRange(new int[0],1,0));
    }
}
