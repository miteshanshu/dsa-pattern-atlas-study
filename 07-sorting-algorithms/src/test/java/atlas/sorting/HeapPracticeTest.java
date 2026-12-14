package atlas.sorting;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class HeapPracticeTest {
    @Test void stoneHeapMatchesRepeatedIndependentFullSorting() {
        var s = new atlas.sorting.adapters.stonereduction.Solution(); Random r = new Random(1046);
        for (int t = 0; t < 10000; t++) {
            int[] a = r.ints(1 + r.nextInt(30), 1, 1001).toArray(), before = a.clone();
            List<Integer> slow = new ArrayList<>(); for (int x : a) slow.add(x);
            while (slow.size() > 1) {
                Collections.sort(slow); int big = slow.remove(slow.size() - 1), small = slow.remove(slow.size() - 1);
                if (big != small) slow.add(big - small);
            }
            assertEquals(slow.isEmpty() ? 0 : slow.get(0), s.lastStoneWeight(a)); assertArrayEquals(before, a);
        }
        assertEquals(1, s.lastStoneWeight(new int[]{2,7,4,1,8,1})); assertEquals(1, s.lastStoneWeight(new int[]{1}));
        assertThrows(IllegalArgumentException.class, () -> s.lastStoneWeight(new int[]{0}));
    }
    @Test void boundedHeapMatchesSortedRankWithDuplicatesAndMaximumInput() {
        var s = new atlas.sorting.adapters.boundedselection.Solution(); Random r = new Random(215);
        for (int n = 1; n <= 100; n++) for (int t = 0; t < 100; t++) {
            int[] a = r.ints(n, -10000, 10001).toArray(), sorted = a.clone(), before = a.clone(); Arrays.sort(sorted);
            for (int k = 1; k <= n; k++) assertEquals(sorted[n-k], s.findKthLargest(a,k));
            assertArrayEquals(before,a);
        }
        int[] large = r.ints(100000,-10000,10001).toArray(), sorted = large.clone(); Arrays.sort(sorted);
        for (int k : new int[]{1,50000,100000}) assertEquals(sorted[100000-k],s.findKthLargest(large,k));
        assertEquals(5,s.findKthLargest(new int[]{3,2,1,5,6,4},2));
        assertEquals(4,s.findKthLargest(new int[]{3,2,3,1,2,4,5,5,6},4));
        assertThrows(IllegalArgumentException.class, () -> s.findKthLargest(new int[0],1));
    }
    private static long explore(int k, long w, int[] p, int[] c, int used) {
        long best=w; if(k==0)return best;
        for(int i=0;i<p.length;i++)if((used&(1<<i))==0&&c[i]<=w)
            best=Math.max(best,explore(k-1,w+p[i],p,c,used|(1<<i)));
        return best;
    }
    @Test void capitalGreedyMatchesAllFeasibleSchedules() {
        var s = new atlas.sorting.adapters.capitalfrontier.Solution(); Random r = new Random(502);
        for(int t=0;t<6000;t++) {
            int n=r.nextInt(8), k=r.nextInt(9), w=r.nextInt(7);
            int[] p=r.ints(n,0,7).toArray(), c=r.ints(n,0,15).toArray(), oldP=p.clone(),oldC=c.clone();
            assertEquals(explore(k,w,p,c,0),s.findMaximizedCapital(k,w,p,c));
            assertArrayEquals(oldP,p);assertArrayEquals(oldC,c);
        }
        assertEquals(4,s.findMaximizedCapital(2,0,new int[]{1,2,3},new int[]{0,1,1}));
        assertEquals(6,s.findMaximizedCapital(3,0,new int[]{1,2,3},new int[]{0,1,2}));
        int[] p=new int[100000],c=new int[100000];Arrays.fill(p,10000);
        assertEquals(2000000000,s.findMaximizedCapital(100000,1000000000,p,c));
        assertThrows(ArithmeticException.class,()->s.findMaximizedCapital(1,Integer.MAX_VALUE,new int[]{1},new int[]{0}));
        assertThrows(IllegalArgumentException.class,()->s.findMaximizedCapital(1,0,new int[]{-1},new int[]{0}));
    }
}
