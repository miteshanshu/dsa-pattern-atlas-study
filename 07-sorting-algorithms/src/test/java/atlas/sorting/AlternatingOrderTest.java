package atlas.sorting;

import atlas.sorting.nativeadapters.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class AlternatingOrderTest {
    @Test void exhaustiveDuplicateInputsMatchPermutationFeasibility() {
        for (int n = 0; n <= 7; n++) {
            int cases = 1; for (int i = 0; i < n; i++) cases *= 3;
            for (int code = 0; code < cases; code++) {
                int[] a = new int[n]; int digits = code;
                for (int i = 0; i < n; i++) { a[i] = digits % 3 - 1; digits /= 3; }
                int[] before = a.clone();
                for (boolean peaks : new boolean[]{false, true}) {
                    int[] actual = a.clone(); AlternatingOrder.repairInPlace(actual, peaks);
                    assertTrue(valid(actual, peaks, false)); multiset(a, actual);
                    int[] sorted = AlternatingOrder.sortedWave(a, peaks);
                    assertTrue(valid(sorted, peaks, false)); multiset(a, sorted);
                }
                boolean possible = strictExists(a.clone(), 0);
                int[] baseline = a.clone(), median = a.clone();
                assertEquals(possible, AlternatingOrder.tryStrictSorted(baseline), Arrays.toString(a));
                assertEquals(possible, AlternatingOrder.tryStrictMedian(median, code), Arrays.toString(a));
                if (possible) {
                    assertTrue(valid(baseline, false, true)); assertTrue(valid(median, false, true));
                    multiset(a, baseline); multiset(a, median);
                } else { assertArrayEquals(a, baseline); assertArrayEquals(a, median); }
                assertArrayEquals(before, a);
            }
        }
    }
    private static boolean strictExists(int[] a, int from) {
        if (from == a.length) return true;
        Set<Integer> tried = new HashSet<>();
        for (int i = from; i < a.length; i++) {
            if (!tried.add(a[i])) continue;
            swap(a, from, i);
            boolean edge = from == 0 || ((from & 1) == 1 ? a[from-1] < a[from] : a[from-1] > a[from]);
            if (edge && strictExists(a, from + 1)) { swap(a, from, i); return true; }
            swap(a, from, i);
        }
        return false;
    }
    private static boolean valid(int[] a, boolean peaks, boolean strict) {
        for (int i = 0; i + 1 < a.length; i++) {
            int cmp = Integer.compare(a[i], a[i+1]);
            boolean leftPeak = ((i & 1) == 0) == peaks;
            if (strict ? (leftPeak ? cmp <= 0 : cmp >= 0) : (leftPeak ? cmp < 0 : cmp > 0)) return false;
        }
        return true;
    }
    private static void multiset(int[] a, int[] b) {
        a = a.clone(); b = b.clone(); Arrays.sort(a); Arrays.sort(b); assertArrayEquals(a, b);
    }
    private static void swap(int[] a, int i, int j) { int x=a[i];a[i]=a[j];a[j]=x; }

    @Test void randomSignedExtremesAndLargeArraysPreserveEveryValue() {
        Random random = new Random(716);
        for (int trial=0;trial<1200;trial++) {
            int n=random.nextInt(220); int[] a=random.ints(n,-20,21).toArray();
            if(n>1&&trial%7==0){a[0]=Integer.MIN_VALUE;a[1]=Integer.MAX_VALUE;}
            int[] x=a.clone(),y=a.clone();
            assertEquals(AlternatingOrder.tryStrictSorted(x),AlternatingOrder.tryStrictMedian(y,trial));
            multiset(a,x);multiset(a,y);
            for(boolean peaks:new boolean[]{false,true}) {
                int[] work=a.clone();AlternatingOrder.repairInPlace(work,peaks);
                assertTrue(valid(work,peaks,false));multiset(a,work);
            }
        }
        int[] many=new int[100000];for(int i=0;i<many.length;i++)many[i]=i;
        AlternatingOrder.repairInPlace(many,false);assertTrue(valid(many,false,true));
        assertTrue(AlternatingOrder.tryStrictMedian(many,17));assertTrue(valid(many,false,true));
    }
    @Test void virtualOrderIsBijectionEvenAtIntegerLimit() {
        for(int n=1;n<300;n++) {
            Set<Integer> seen=new HashSet<>();boolean reachedEven=false;
            for(int i=0;i<n;i++) {
                int p=AlternatingOrder.virtualIndex(i,n);assertTrue(p>=0&&p<n);assertTrue(seen.add(p));
                if((p&1)==0)reachedEven=true;else assertFalse(reachedEven);
            }
        }
        assertEquals(1,AlternatingOrder.virtualIndex(0,Integer.MAX_VALUE));
        assertEquals(Integer.MAX_VALUE-1,AlternatingOrder.virtualIndex(Integer.MAX_VALUE-1,Integer.MAX_VALUE));
        assertThrows(IllegalArgumentException.class,()->AlternatingOrder.virtualIndex(0,0));
        assertThrows(IllegalArgumentException.class,()->AlternatingOrder.virtualIndex(-1,5));
        assertThrows(IllegalArgumentException.class,()->AlternatingOrder.virtualIndex(5,5));
    }
    @Test void traceReplaysEveryLocalRepairAndOwnsSnapshots() {
        int[] source={3,5,2,1,6,4},before=source.clone();
        for(boolean peaks:new boolean[]{false,true}) {
            AlternatingOrder.Trace trace=AlternatingOrder.trace(source,peaks);int[] work=source.clone();
            assertEquals(source.length-1,trace.steps().size());
            for(AlternatingOrder.Step step:trace.steps()) {
                int i=step.right();boolean up=((i&1)==1)!=peaks;
                assertEquals(up,step.upward());boolean wrong=up?work[i-1]>work[i]:work[i-1]<work[i];
                assertEquals(wrong,step.swapped());if(wrong)swap(work,i-1,i);
                assertEquals(Arrays.stream(work).boxed().toList(),step.after());
                assertTrue(valid(Arrays.copyOf(work,i+1),peaks,false));
            }
            assertEquals(Arrays.stream(work).boxed().toList(),trace.result());
            assertThrows(UnsupportedOperationException.class,()->trace.steps().clear());
            assertThrows(UnsupportedOperationException.class,()->trace.result().clear());
            assertThrows(UnsupportedOperationException.class,()->trace.steps().get(0).after().clear());
        }
        assertArrayEquals(before,source);
        assertEquals(List.of(),AlternatingOrder.trace(new int[0],false).result());
        assertThrows(IllegalArgumentException.class,()->AlternatingOrder.trace(new int[49],false));
        assertThrows(NullPointerException.class,()->AlternatingOrder.repairInPlace(null,true));
        assertThrows(NullPointerException.class,()->AlternatingOrder.sortedWave(null,false));
        assertThrows(NullPointerException.class,()->AlternatingOrder.tryStrictSorted(null));
        assertThrows(NullPointerException.class,()->AlternatingOrder.tryStrictMedian(null,0));
        assertThrows(NullPointerException.class,()->AlternatingOrder.isAlternating(null,false,false));
    }
    @Test void officialNativeExamplesMeetTheirActualContracts() {
        WaveGfg g=new WaveGfg();int[] a={1,2,3,4,5};g.sortInWave(a);assertArrayEquals(new int[]{2,1,4,3,5},a);
        a=new int[]{2,4,7,8,9,10};g.sortInWave(a);assertArrayEquals(new int[]{4,2,8,7,10,9},a);
        a=new int[]{1};g.sortInWave(a);assertArrayEquals(new int[]{1},a);
        WaveParity922 p=new WaveParity922();for(int[] input:new int[][]{{4,2,5,7},{2,3}}){a=input.clone();assertSame(a,p.sortArrayByParityII(a));for(int i=0;i<a.length;i++)assertEquals(i&1,a[i]&1);multiset(input,a);}
        WaveAverage1968 v=new WaveAverage1968();for(int[] input:new int[][]{{1,2,3,4,5},{6,2,0,9,7}}){a=input.clone();assertSame(a,v.rearrangeArray(a));noAverage(a);multiset(input,a);}
        WaveStrict324 s=new WaveStrict324();for(int[] input:new int[][]{{1,5,1,1,6,4},{1,3,2,2,3,1}}){a=input.clone();s.wiggleSort(a);assertTrue(valid(a,false,true));multiset(input,a);}
        WaveCandy135 c=new WaveCandy135();assertEquals(5,c.candy(new int[]{1,0,2}));assertEquals(4,c.candy(new int[]{1,2,2}));
    }
    private static void noAverage(int[] a) {for(int i=1;i<a.length-1;i++)assertNotEquals(2L*a[i],(long)a[i-1]+a[i+1]);}
    @Test void nativeRandomOraclesAndCandyDirectionalConflict() {
        Random random=new Random(9716);WaveGfg g=new WaveGfg();WaveParity922 p=new WaveParity922();WaveAverage1968 v=new WaveAverage1968();WaveStrict324 s=new WaveStrict324();WaveCandy135 c=new WaveCandy135();
        for(int t=0;t<2000;t++) {
            int n=1+random.nextInt(100);int[] a=random.ints(n,-12,13).toArray(),sorted=a.clone();Arrays.sort(sorted);g.sortInWave(sorted);assertTrue(valid(sorted,true,false));multiset(a,sorted);
            int[] even=new int[2*n];for(int i=0;i<n;i++){even[2*i]=2*random.nextInt(400);even[2*i+1]=2*random.nextInt(400)+1;}shuffle(even,random);int[] copy=even.clone();p.sortArrayByParityII(even);for(int i=0;i<even.length;i++)assertEquals(i&1,even[i]&1);multiset(copy,even);
            int[] distinct=new int[n+2];for(int i=0;i<distinct.length;i++)distinct[i]=i*3-150;shuffle(distinct,random);copy=distinct.clone();v.rearrangeArray(distinct);noAverage(distinct);multiset(copy,distinct);
            int[] strict=a.clone();if(AlternatingOrder.tryStrictSorted(strict)){copy=a.clone();s.wiggleSort(copy);assertTrue(valid(copy,false,true));multiset(a,copy);}
            assertEquals(relaxCandies(a),c.candy(a));
        }
        assertEquals(11,c.candy(new int[]{1,3,4,5,2}));assertEquals(6,c.candy(new int[]{3,2,1}));
        int[] ratings=new int[50000];for(int i=0;i<ratings.length;i++)ratings[i]=i;assertEquals(1250025000,c.candy(ratings));
    }
    private static int relaxCandies(int[] ratings) {
        int[] out=new int[ratings.length];Arrays.fill(out,1);boolean changed;
        do {changed=false;for(int i=0;i<ratings.length;i++)for(int d:new int[]{-1,1}){int j=i+d;if(j>=0&&j<ratings.length&&ratings[i]>ratings[j]&&out[i]<=out[j]){out[i]=out[j]+1;changed=true;}}}while(changed);
        return Arrays.stream(out).sum();
    }
    private static void shuffle(int[] a,Random r){for(int i=a.length-1;i>0;i--)swap(a,i,r.nextInt(i+1));}
}
