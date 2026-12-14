package atlas.searching;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class MissingPositiveSearchTest {
    private static long enumerate(int[] a, int k) {
        int index = 0, missing = 0;
        for (long value = 1; ; value++) {
            if (index < a.length && a[index] == value) index++;
            else if (++missing == k) return value;
        }
    }
    private static long gaps(int[] a, int k) {
        long rank = k, before = 0;
        for (int next : a) {
            long empty = (long) next - before - 1;
            if (rank <= empty) return before + rank;
            rank -= empty; before = next;
        }
        return before + rank;
    }
    private static void certificate(int[] a, int k, long answer) {
        assertTrue(answer > 0);
        int smaller = 0;
        for (int value : a) {
            assertNotEquals(answer, (long) value);
            if (value < answer) smaller++;
        }
        assertEquals((long) k, answer - smaller);
    }
    private static void check(int[] a, int k, long expected) {
        int[] before = a.clone();
        var owned = MissingPositiveSearch.snapshot(a);
        assertEquals(expected, MissingPositiveSearch.kthAssumingStrictPositive(a, k));
        assertEquals(expected, MissingPositiveSearch.linearAssumingStrictPositive(a, k));
        assertEquals(expected, owned.kth(k)); assertEquals(expected, owned.linear(k));
        assertEquals(expected, owned.trace(k).answer());
        assertEquals(a.length, owned.size());
        certificate(a, k, expected); assertArrayEquals(before, a);
    }
    @Test void exhaustiveSmallPositiveSubsetsUseIndependentEnumeration() {
        for (int mask = 0; mask < (1 << 12); mask++) {
            int[] a = new int[Integer.bitCount(mask)]; int at = 0;
            for (int bit = 0; bit < 12; bit++) if ((mask & (1 << bit)) != 0) a[at++] = bit + 1;
            for (int k = 1; k <= 18; k++) check(a, k, enumerate(a, k));
        }
    }
    @Test void fullIntRandomGapsAndLargeRanks() {
        Random random = new Random(6151539);
        for (int test = 0; test < 5000; test++) {
            int[] a = random.ints(1 + random.nextInt(150), 1, Integer.MAX_VALUE)
                    .sorted().distinct().toArray();
            int k = test % 3 == 0 ? Integer.MAX_VALUE : 1 + random.nextInt(Integer.MAX_VALUE);
            check(a, k, gaps(a, k));
        }
    }
    @Test void actualProbeIntervalsAndBoundaryCertificate() {
        for (int[] a : new int[][] {{}, {1}, {2}, {5,6,7}, {1,2,3,4}, {2,3,4,7,11},
                                    {1, Integer.MAX_VALUE}, {Integer.MAX_VALUE}}) {
            for (int k : new int[] {1,2,3,5,6,7,1000,Integer.MAX_VALUE}) {
                var trace = MissingPositiveSearch.traceAssumingStrictPositive(a,k);
                assertThrows(UnsupportedOperationException.class, () -> trace.probes().clear());
                int low = 0, high = a.length;
                for (var p : trace.probes()) {
                    assertEquals(low,p.low()); assertEquals(high,p.high());
                    int middle = low + (high-low)/2;
                    assertEquals(middle,p.middle()); assertEquals(a[middle],p.value());
                    long count = (long)a[middle]-middle-1;
                    assertEquals(count,p.missingBefore()); assertEquals(count>=k,p.enough());
                    int oldWidth=high-low;
                    if(count>=k) high=middle; else low=middle+1;
                    assertTrue(high-low<oldWidth);
                    for(int i=0;i<low;i++) assertTrue((long)a[i]-i-1<k);
                    for(int i=high;i<a.length;i++) assertTrue((long)a[i]-i-1>=k);
                }
                assertEquals(low,high); assertEquals(low,trace.insertionIndex());
                assertEquals((long)k+low,trace.answer());certificate(a,k,trace.answer());
                int bound=a.length==0?0:32-Integer.numberOfLeadingZeros(a.length);
                assertTrue(trace.probes().size()<=bound);
            }
        }
        var t=MissingPositiveSearch.snapshot(new int[]{2,3,4,7,11}).trace(5);
        assertEquals(List.of(2,4,3),t.probes().stream().map(MissingPositiveSearch.Probe::middle).toList());
        assertEquals(List.of(1L,6L,3L),t.probes().stream().map(MissingPositiveSearch.Probe::missingBefore).toList());
        assertEquals(4,t.insertionIndex()); assertEquals(9,t.answer());
    }
    @Test void emptySingletonPlateausAndWideAnswers() {
        check(new int[]{},Integer.MAX_VALUE,Integer.MAX_VALUE);
        check(new int[]{1},Integer.MAX_VALUE,2147483648L);
        check(new int[]{Integer.MAX_VALUE},Integer.MAX_VALUE,2147483648L);
        check(new int[]{1,Integer.MAX_VALUE},Integer.MAX_VALUE,2147483649L);
        check(new int[]{5,6,7},3,3);check(new int[]{5,6,7},4,4);check(new int[]{5,6,7},5,8);
        int[] consecutive=new int[100000];Arrays.setAll(consecutive,i->i+1);
        check(consecutive,Integer.MAX_VALUE,(long)Integer.MAX_VALUE+consecutive.length);
        check(new int[]{2,3,4,7,11},7,12);
    }
    @Test void checkedSnapshotOwnsInputAndRejectsBadContracts() {
        int[] a={2,3,4,7,11};var owned=MissingPositiveSearch.snapshot(a);
        var trace=owned.trace(5);a[0]=-100;a[4]=0;
        assertEquals(9,owned.kth(5));assertEquals(9,trace.answer());
        assertEquals(List.of(4,11,7),trace.probes().stream().map(MissingPositiveSearch.Probe::value).toList());
        assertThrows(NullPointerException.class,()->MissingPositiveSearch.snapshot(null));
        for(int[] invalid:new int[][]{{0},{-1},{2,2},{3,1},{1,0},{Integer.MIN_VALUE}})
            assertThrows(IllegalArgumentException.class,()->MissingPositiveSearch.snapshot(invalid));
        for(int k:new int[]{0,-1,Integer.MIN_VALUE}) {
            assertThrows(IllegalArgumentException.class,()->owned.kth(k));
            assertThrows(IllegalArgumentException.class,()->owned.linear(k));
            assertThrows(IllegalArgumentException.class,()->owned.trace(k));
        }
        assertThrows(NullPointerException.class,()->MissingPositiveSearch.kthAssumingStrictPositive(null,1));
        assertThrows(NullPointerException.class,()->MissingPositiveSearch.linearAssumingStrictPositive(null,1));
    }
    @Test void officialExamplesAndBoundsStayReadOnly() {
        check(new int[]{2,3,4,7,11},5,9);check(new int[]{1,2,3,4},2,6);
        int[] maximum=new int[1000];Arrays.setAll(maximum,i->i+1);check(maximum,1000,2000);
        check(new int[]{1000},1000,1001);
    }
}
