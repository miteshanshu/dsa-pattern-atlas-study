package atlas.window;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ExactDistinctWindowTest {
    private static int distinct(int[] a, int start, int end) {
        int answer = 0;
        for (int i = start; i < end; i++) {
            boolean first = true;
            for (int j = start; j < i; j++) if (a[j] == a[i]) first = false;
            if (first) answer++;
        }
        return answer;
    }

    private static long oracle(int[] a, int k, boolean atMost) {
        long answer = 0;
        for (int l = 0; l < a.length; l++) for (int e = l + 1; e <= a.length; e++) {
            int d = distinct(a, l, e);
            if (atMost ? d <= k : d == k) answer++;
        }
        return answer;
    }

    @Test void examplesAndBoundaryTargets() {
        assertEquals(7, ExactDistinctWindow.count(new int[]{1,2,1,2,3}, 2));
        assertEquals(3, ExactDistinctWindow.twoPass(new int[]{1,2,1,3,4}, 3));
        assertEquals(6, ExactDistinctWindow.count(new int[]{9,9,9}, 1));
        for (int k : new int[]{0,1,8,Integer.MAX_VALUE}) {
            assertEquals(0, ExactDistinctWindow.count(new int[0], k));
            assertEquals(0, ExactDistinctWindow.twoPass(new int[0], k));
            assertEquals(0, ExactDistinctWindow.quadratic(new int[0], k));
        }
        assertEquals(0, ExactDistinctWindow.count(new int[]{1,2}, 0));
        assertEquals(0, ExactDistinctWindow.count(new int[]{1,2}, Integer.MAX_VALUE));
        assertEquals(3, ExactDistinctWindow.count(new int[]{Integer.MIN_VALUE,Integer.MAX_VALUE,Integer.MIN_VALUE}, 2));
    }

    @Test void independentCountsAndInputPreservation() {
        Random random = new Random(101001);
        int[] alphabet = {Integer.MIN_VALUE,-1,0,1,Integer.MAX_VALUE};
        for (int t = 0; t < 2500; t++) {
            int[] a = new int[random.nextInt(13)];
            for (int i = 0; i < a.length; i++) a[i] = alphabet[random.nextInt(alphabet.length)];
            int k = random.nextInt(8); int[] before = a.clone();
            long want = oracle(a,k,false);
            assertEquals(want, ExactDistinctWindow.count(a,k));
            assertEquals(want, ExactDistinctWindow.twoPass(a,k));
            assertEquals(want, ExactDistinctWindow.quadratic(a,k));
            assertEquals(oracle(a,k,true), ExactDistinctWindow.countAtMost(a,k));
            assertArrayEquals(before,a);
        }
    }

    @Test void everyTraceBandIsExactlyTheSetOfQualifyingStarts() {
        Random random = new Random(101002);
        for (int t = 0; t < 700; t++) {
            int[] a = new int[random.nextInt(15)];
            for (int i = 0; i < a.length; i++) a[i] = random.nextInt(5);
            int k = random.nextInt(7); long total = 0;
            List<ExactDistinctWindow.Step> steps = ExactDistinctWindow.trace(a,k,a.length);
            assertEquals(a.length, steps.size());
            for (var step : steps) {
                int matches = 0;
                for (int start = 0; start <= step.right(); start++) {
                    boolean valid = distinct(a,start,step.right()+1)==k;
                    assertEquals(valid,start>=step.leftK() && start<step.leftFewer());
                    if (valid) matches++;
                }
                total += matches;
                assertEquals(matches,step.contribution());
                assertEquals(total,step.total());
            }
            assertEquals(ExactDistinctWindow.count(a,k),total);
        }
    }

    @Test void traceCapImmutabilityAndSnapshot() {
        int[] a={1,2,1,2,3};
        var full=ExactDistinctWindow.trace(a,2,20);
        var capped=ExactDistinctWindow.trace(a,2,2);
        assertEquals(full.subList(0,2),capped);
        assertEquals(List.of(),ExactDistinctWindow.trace(a,2,0));
        a[0]=99; assertEquals(1,full.get(0).token());
        assertThrows(UnsupportedOperationException.class,()->full.clear());
        assertEquals(7,full.get(4).total());
        assertThrows(IllegalArgumentException.class,()->new ExactDistinctWindow.Step(1,1,2,1,0,0));
    }

    @Test void rejectionAndWideTotals() {
        assertThrows(NullPointerException.class,()->ExactDistinctWindow.count(null,1));
        assertThrows(NullPointerException.class,()->ExactDistinctWindow.twoPass(null,1));
        assertThrows(NullPointerException.class,()->ExactDistinctWindow.quadratic(null,1));
        assertThrows(NullPointerException.class,()->ExactDistinctWindow.countAtMost(null,1));
        assertThrows(NullPointerException.class,()->ExactDistinctWindow.trace(null,0,0));
        assertThrows(IllegalArgumentException.class,()->ExactDistinctWindow.count(new int[0],-1));
        assertThrows(IllegalArgumentException.class,()->ExactDistinctWindow.twoPass(new int[0],-1));
        assertThrows(IllegalArgumentException.class,()->ExactDistinctWindow.quadratic(new int[0],-1));
        assertThrows(IllegalArgumentException.class,()->ExactDistinctWindow.countAtMost(new int[0],-1));
        assertThrows(IllegalArgumentException.class,()->ExactDistinctWindow.trace(new int[0],1,-1));
        int n=70000; long want=(long)n*(n+1)/2;
        assertEquals(want,ExactDistinctWindow.count(new int[n],1));
        assertEquals(want,ExactDistinctWindow.twoPass(new int[n],1));
        assertEquals(want,ExactDistinctWindow.countAtMost(new int[n],1));
    }
}
