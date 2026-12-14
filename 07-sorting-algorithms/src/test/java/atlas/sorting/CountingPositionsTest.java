package atlas.sorting;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class CountingPositionsTest {
    private static void verify(int[] keys, int min, int max, int budget) {
        int[] before = keys.clone();
        Integer[] ref = new Integer[keys.length];
        for (int i = 0; i < ref.length; i++) ref[i] = i;
        Arrays.sort(ref, Comparator.comparingInt((Integer i) -> keys[i]).thenComparingInt(i -> i));
        int[] expected = Arrays.stream(ref).mapToInt(Integer::intValue).toArray();
        assertArrayEquals(expected, CountingPositions.stableOrder(keys, min, max, budget));
        int[] sorted = keys.clone(); Arrays.sort(sorted);
        assertArrayEquals(sorted, CountingPositions.sorted(keys, min, max, budget));
        assertArrayEquals(before, keys);
        int[] counts = CountingPositions.frequencies(keys, min, max, budget);
        int[] starts = CountingPositions.starts(counts); int sum = 0;
        for (int k = 0; k < counts.length; k++) {
            assertEquals(sum, starts[k]); int amount = 0;
            for (int value : keys) if ((long) value - min == k) amount++;
            assertEquals(amount, counts[k]); sum += counts[k];
        }
        assertEquals(keys.length, sum);
    }
    @Test void exhaustiveSignedStableOccurrencesAndPrefixes() {
        for (int n = 0; n <= 8; n++) {
            int total = 1 << (2*n);
            for (int code = 0; code < total; code++) {
                int[] a = new int[n]; int x = code;
                for (int i = 0; i < n; i++) { a[i] = x % 4 - 2; x /= 4; }
                verify(a, -2, 1, 4);
            }
        }
    }
    @Test void shiftedExtremesAndSparseWideRangeRejection() {
        verify(new int[]{Integer.MIN_VALUE+1,Integer.MIN_VALUE,Integer.MIN_VALUE+1},
                Integer.MIN_VALUE,Integer.MIN_VALUE+2,3);
        verify(new int[]{Integer.MAX_VALUE,Integer.MAX_VALUE-1,Integer.MAX_VALUE},
                Integer.MAX_VALUE-2,Integer.MAX_VALUE,3);
        int[] a = {Integer.MIN_VALUE,Integer.MAX_VALUE}, before = a.clone();
        assertThrows(IllegalArgumentException.class, () -> CountingPositions.sorted(a,Integer.MIN_VALUE,Integer.MAX_VALUE,1000));
        assertArrayEquals(before,a);
        assertThrows(IllegalArgumentException.class, () -> CountingPositions.sorted(a,0,5,6));
        assertThrows(IllegalArgumentException.class, () -> CountingPositions.sorted(new int[0],3,2,4));
        assertThrows(IllegalArgumentException.class, () -> CountingPositions.sorted(new int[0],0,0,0));
        assertThrows(NullPointerException.class, () -> CountingPositions.sorted(null,0,1,2));
        assertThrows(NullPointerException.class, () -> CountingPositions.starts(null));
        assertThrows(IllegalArgumentException.class, () -> CountingPositions.starts(new int[]{1,-1}));
        assertThrows(IllegalArgumentException.class, () -> CountingPositions.starts(new int[]{Integer.MAX_VALUE,1}));
        assertArrayEquals(new int[]{0,Integer.MAX_VALUE},CountingPositions.starts(new int[]{Integer.MAX_VALUE,0}));
    }
    @Test void detachedTraceAndActualLabeledOrder() {
        int[] a = {2,-1,2,0,-1};
        CountingPositions.Trace t=CountingPositions.trace(a,-1,2,4);
        assertEquals(-1,t.minimum());assertArrayEquals(new int[]{2,1,0,2},t.counts());
        assertArrayEquals(new int[]{0,2,3,3},t.starts());
        assertArrayEquals(new int[]{1,4,3,0,2},t.order());
        assertArrayEquals(new int[]{-1,-1,0,2,2},t.sorted());
        a[0]=99;t.keys()[0]=99;t.counts()[0]=99;t.starts()[0]=99;t.order()[0]=99;t.sorted()[0]=99;
        assertArrayEquals(new int[]{2,-1,2,0,-1},t.keys());
        assertArrayEquals(new int[]{2,1,0,2},t.counts());assertArrayEquals(new int[]{0,2,3,3},t.starts());
        assertArrayEquals(new int[]{1,4,3,0,2},t.order());assertArrayEquals(new int[]{-1,-1,0,2,2},t.sorted());
        assertThrows(IllegalArgumentException.class,()->CountingPositions.trace(new int[65],0,0,1));
        assertThrows(IllegalArgumentException.class,()->CountingPositions.trace(new int[0],0,256,257));
    }
    @Test void seededDomainsAndLargeIterativeInput() {
        Random r=new Random(707);
        for(int i=0;i<1000;i++){int base=r.nextInt(10000)-5000,width=r.nextInt(40)+1;
            verify(r.ints(r.nextInt(100),base,base+width).toArray(),base,base+width-1,width);}
        int[] a=r.ints(100000,-100,101).toArray(), expected=a.clone();Arrays.sort(expected);
        assertArrayEquals(expected,CountingPositions.sorted(a,-100,100,201));
    }
}
