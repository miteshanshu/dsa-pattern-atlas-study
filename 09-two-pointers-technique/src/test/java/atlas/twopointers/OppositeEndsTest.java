package atlas.twopointers;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
class OppositeEndsTest {
    static void check(int[] a) {
        int[] original = a.clone(), expected = new int[a.length];
        boolean palindrome = true;
        for (int i = 0; i < a.length; i++) {
            expected[i] = a[a.length - 1 - i];
            if (a[i] != a[a.length - 1 - i]) palindrome = false;
        }
        assertArrayEquals(expected, OppositeEnds.reversedCopy(a));
        assertEquals(palindrome, OppositeEnds.isPalindrome(a));
        assertArrayEquals(original, a);
        OppositeEnds.reverseInPlace(a); assertArrayEquals(expected, a);
        OppositeEnds.reverseInPlace(a); assertArrayEquals(original, a);
        int[] sorted = a.clone(); Arrays.sort(sorted);
        for (long target = -7; target <= 7; target++) {
            boolean found = false;
            for (int i = 0; i < sorted.length; i++)
                for (int j = i + 1; j < sorted.length; j++)
                    if ((long) sorted[i] + sorted[j] == target) found = true;
            OppositeEnds.Pair p = OppositeEnds.sortedPair(sorted, target);
            assertEquals(found, p != null);
            assertEquals(found, OppositeEnds.sortedPairByEnumeration(sorted, target) != null);
            if (p != null) {
                assertTrue(p.left() >= 0 && p.left() < p.right() && p.right() < sorted.length);
                assertEquals(target, (long) sorted[p.left()] + sorted[p.right()]);
            }
        }
    }
    @Test void allSmallArraysAndReversalLaws() {
        int count = 0;
        for (int n = 0; n <= 6; n++) {
            int cases = (int) Math.pow(5,n);
            for (int mask = 0; mask < cases; mask++) {
                int[] a = new int[n]; int x = mask;
                for (int i = 0; i < n; i++) { a[i] = x % 5 - 2; x /= 5; }
                check(a); count++;
            }
        }
        assertEquals(19531,count);
    }
    @Test void randomFullIntValuesAndLongTargets() {
        Random r = new Random(901);
        for (int t = 0; t < 5000; t++) {
            int[] a = new int[r.nextInt(30)];
            for (int i = 0; i < a.length; i++) a[i] = r.nextInt();
            check(a); Arrays.sort(a);
            if (a.length >= 2) {
                long target = (long)a[0] + a[a.length-1];
                assertNotNull(OppositeEnds.sortedPair(a,target));
            }
        }
        assertNotNull(OppositeEnds.sortedPair(new int[]{Integer.MAX_VALUE,Integer.MAX_VALUE},4294967294L));
        assertNull(OppositeEnds.sortedPair(new int[]{Integer.MIN_VALUE,Integer.MAX_VALUE},Long.MAX_VALUE));
    }
    @Test void everySmallContainerAgainstAllPairs() {
        for (int n = 0; n <= 8; n++) for (int mask = 0; mask < (1 << (2*n)); mask++) {
            int[] a = new int[n];int x=mask;
            for(int i=0;i<n;i++){a[i]=x&3;x>>>=2;}
            long expected=0;
            for(int i=0;i<n;i++)for(int j=i+1;j<n;j++)
                expected=Math.max(expected,(long)Math.min(a[i],a[j])*(j-i));
            int[] before=a.clone();
            assertEquals(expected,OppositeEnds.containerByEnumeration(a));
            assertEquals(expected,OppositeEnds.container(a));
            assertArrayEquals(before,a);
        }
    }
    @Test void contractsAndOverflowAndLargeInputs() {
        assertThrows(NullPointerException.class,()->OppositeEnds.reverseInPlace(null));
        assertThrows(NullPointerException.class,()->OppositeEnds.reversedCopy(null));
        assertThrows(NullPointerException.class,()->OppositeEnds.isPalindrome(null));
        assertThrows(NullPointerException.class,()->OppositeEnds.sortedPair(null,0));
        assertThrows(NullPointerException.class,()->OppositeEnds.container(null));
        assertThrows(IllegalArgumentException.class,()->OppositeEnds.sortedPair(new int[]{3,1,2},3));
        assertThrows(IllegalArgumentException.class,()->OppositeEnds.container(new int[]{1,-1,3}));
        assertEquals(4294967294L,OppositeEnds.container(new int[]{Integer.MAX_VALUE,0,Integer.MAX_VALUE}));
        int[] a=new int[200000];Arrays.fill(a,Integer.MAX_VALUE);
        assertEquals((long)Integer.MAX_VALUE*199999,OppositeEnds.container(a));
        assertTrue(OppositeEnds.isPalindrome(a));OppositeEnds.reverseInPlace(a);
        assertNotNull(OppositeEnds.sortedPair(a,4294967294L));
    }
}
