package atlas.sorting;

import atlas.sorting.nativeadapters.QuickRank215;
import atlas.sorting.nativeadapters.QuickPoints973;
import atlas.sorting.nativeadapters.QuickFrequency347;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class RankSelectionTest {
    @Test void everyRankMatchesSortingAndPreservesMultiset() {
        Random r = new Random(715);
        for (int trial = 0; trial < 900; trial++) {
            int[] a = r.ints(1 + r.nextInt(55), -15, 16).toArray();
            if (trial % 11 == 0) { a[0] = Integer.MIN_VALUE; a[a.length-1] = Integer.MAX_VALUE; }
            int[] sorted = a.clone(), before = a.clone(); Arrays.sort(sorted);
            for (int rank = 0; rank < a.length; rank++) {
                assertEquals(sorted[rank], RankSelection.selected(a, rank, trial));
                int[] random = a.clone(), guaranteed = a.clone();
                assertEquals(sorted[rank], RankSelection.selectInPlace(random, rank, trial));
                assertEquals(sorted[rank], RankSelection.selectGuaranteedInPlace(guaranteed, rank));
                checkPartition(random, rank); checkPartition(guaranteed, rank);
                Arrays.sort(random); Arrays.sort(guaranteed);
                assertArrayEquals(sorted, random); assertArrayEquals(sorted, guaranteed);
            }
            assertArrayEquals(before, a);
        }
    }
    private static void checkPartition(int[] a, int rank) {
        for (int i=0;i<rank;i++) assertTrue(a[i]<=a[rank]);
        for (int i=rank+1;i<a.length;i++) assertTrue(a[i]>=a[rank]);
    }
    @Test void invalidInputAndCountsAreCheckedBeforeMutation() {
        assertThrows(NullPointerException.class, ()->RankSelection.selected(null,0,1));
        assertThrows(IllegalArgumentException.class, ()->RankSelection.selected(new int[0],0,1));
        int[] a={9,1,4}, before=a.clone();
        assertThrows(IllegalArgumentException.class, ()->RankSelection.selectInPlace(a,3,1));
        assertThrows(IllegalArgumentException.class, ()->RankSelection.selectGuaranteedInPlace(a,-1));
        assertArrayEquals(before,a);
        assertArrayEquals(new int[0],RankSelection.smallest(new int[0],0,1));
        assertThrows(IllegalArgumentException.class,()->RankSelection.smallest(a,4,1));
        assertThrows(IllegalArgumentException.class,()->RankSelection.trace(new int[49],0));
    }
    @Test void prefixesHaveExactlyKElementsEvenAtTies() {
        Random r=new Random(2715);
        for(int t=0;t<500;t++) {
            int[] a=r.ints(r.nextInt(55),-5,6).toArray(), before=a.clone(), sorted=a.clone();Arrays.sort(sorted);
            for(int k=0;k<=a.length;k++) {
                int[] kept=RankSelection.smallest(a,k,t);Arrays.sort(kept);
                assertArrayEquals(Arrays.copyOf(sorted,k),kept);
            }
            assertArrayEquals(before,a);
        }
    }
    @Test void traceRecordsEqualBandsAndShrinkingWindows() {
        int[] a={7,2,7,4,1,7,9}, before=a.clone();
        RankSelection.Trace trace=RankSelection.trace(a,3);
        assertEquals(7,trace.answer()); assertEquals(1,trace.steps().size());
        assertEquals(3,trace.steps().get(0).equalFrom());assertEquals(6,trace.steps().get(0).equalUntil());
        assertArrayEquals(before,a);
        for(int rank=0;rank<a.length;rank++) {
            RankSelection.Trace x=RankSelection.trace(a,rank);int lo=0,hi=a.length;
            for(RankSelection.Step step:x.steps()) {
                assertEquals(lo,step.lo());assertEquals(hi,step.hi());
                for(int i=lo;i<step.equalFrom();i++)assertTrue(step.after().get(i)<step.pivot());
                for(int i=step.equalFrom();i<step.equalUntil();i++)assertEquals(step.pivot(),step.after().get(i).intValue());
                for(int i=step.equalUntil();i<hi;i++)assertTrue(step.after().get(i)>step.pivot());
                if(step.next().equals("left"))hi=step.equalFrom();
                else if(step.next().equals("right"))lo=step.equalUntil();
                else assertEquals("done",step.next());
            }
            assertEquals(RankSelection.selected(a,rank,7),x.answer());
        }
        assertThrows(UnsupportedOperationException.class,()->trace.after().set(0,10));
        assertThrows(UnsupportedOperationException.class,()->trace.steps().clear());
        assertThrows(UnsupportedOperationException.class,()->trace.steps().get(0).after().clear());
        assertEquals(1,RankSelection.trace(new int[]{4,4,4,4},2).steps().size());
    }
    @Test void nativeOfficialExamples() {
        QuickRank215 r=new QuickRank215();
        assertEquals(5,r.findKthLargest(new int[]{3,2,1,5,6,4},2));
        assertEquals(4,r.findKthLargest(new int[]{3,2,3,1,2,4,5,5,6},4));
        QuickPoints973 p=new QuickPoints973();
        assertEquals(Set.of("[-2, 2]"),pointSet(p.kClosest(new int[][]{{1,3},{-2,2}},1)));
        assertEquals(Set.of("[3, 3]","[-2, 4]"),pointSet(p.kClosest(new int[][]{{3,3},{5,-1},{-2,4}},2)));
        QuickFrequency347 f=new QuickFrequency347();
        assertArrayEquals(new int[]{1,2}, sorted(f.topKFrequent(new int[]{1,1,1,2,2,3},2)));
        assertArrayEquals(new int[]{1}, f.topKFrequent(new int[]{1},1));
        assertArrayEquals(new int[]{1,2},sorted(f.topKFrequent(new int[]{1,2,1,2,1,2,3,1,3,2},2)));
    }
    private static Set<String> pointSet(int[][] p){Set<String>s=new HashSet<>();for(int[]a:p)s.add(Arrays.toString(a));return s;}
    private static int[] sorted(int[] a){Arrays.sort(a);return a;}
    @Test void nativeKeySelectionMatchesIndependentOracles() {
        Random r=new Random(973347);QuickRank215 rank=new QuickRank215();QuickPoints973 points=new QuickPoints973();QuickFrequency347 freq=new QuickFrequency347();
        for(int t=0;t<1500;t++) {
            int n=1+r.nextInt(65), k=1+r.nextInt(n);int[]a=r.ints(n,-20,21).toArray(),s=a.clone();Arrays.sort(s);
            assertEquals(s[n-k],rank.findKthLargest(a.clone(),k));
            int[][]p=new int[n][2];for(int[]q:p){q[0]=r.nextInt(201)-100;q[1]=r.nextInt(201)-100;}
            int[][]before=Arrays.stream(p).map(int[]::clone).toArray(int[][]::new);int[][]got=points.kClosest(p,k);
            long[]dist=Arrays.stream(p).mapToLong(q->(long)q[0]*q[0]+(long)q[1]*q[1]).sorted().toArray();
            assertEquals(k,got.length);long[]actual=Arrays.stream(got).mapToLong(q->(long)q[0]*q[0]+(long)q[1]*q[1]).sorted().toArray();assertArrayEquals(Arrays.copyOf(dist,k),actual);
            assertTrue(Arrays.deepEquals(before,p));got[0][0]=30000;assertTrue(Arrays.deepEquals(before,p));
            Map<Integer,Integer>counts=new HashMap<>();for(int v:a)counts.merge(v,1,Integer::sum);int count=1+r.nextInt(counts.size());int[]answer=freq.topKFrequent(a,count);assertEquals(count,Arrays.stream(answer).distinct().count());
            int[]expected=counts.values().stream().mapToInt(Integer::intValue).sorted().toArray(),scores=Arrays.stream(answer).map(counts::get).sorted().toArray();assertArrayEquals(Arrays.copyOfRange(expected,expected.length-count,expected.length),scores);
        }
    }
    @Test void largeAndExtremeShapesDoNotNeedRecursiveRandomSelection() {
        int n=100000;int[][]shapes=new int[4][n];
        for(int i=0;i<n;i++){shapes[0][i]=i;shapes[1][i]=n-i;shapes[2][i]=7;shapes[3][i]=(i%2==0?Integer.MIN_VALUE:Integer.MAX_VALUE);}
        for(int[]a:shapes){int[]s=a.clone();Arrays.sort(s);for(int rank:new int[]{0,n/2,n-1}){assertEquals(s[rank],RankSelection.selected(a,rank,rank));assertEquals(s[rank],RankSelection.selectGuaranteedInPlace(a.clone(),rank));}}
        int[][]p={{-10000,-10000},{10000,10000},{0,0}};assertEquals(Set.of("[0, 0]"),pointSet(new QuickPoints973().kClosest(p,1)));
        assertThrows(IllegalArgumentException.class,()->new QuickPoints973().kClosest(new int[][]{{Integer.MIN_VALUE,0}},1));
        assertThrows(IllegalArgumentException.class,()->new QuickFrequency347().topKFrequent(new int[0],1));
    }
}
