package atlas.sorting;

import atlas.sorting.nativeadapters.Heights1051;
import atlas.sorting.nativeadapters.Ideal775;
import atlas.sorting.nativeadapters.Smaller315;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class InversionCounterTest {
    private long pairs(int[] a) {
        long result = 0;
        for (int j = 0; j < a.length; j++)
            for (int i = 0; i < j; i++) if (a[j] < a[i]) result++;
        return result;
    }
    private List<Integer> smaller(int[] a) {
        List<Integer> answer = new ArrayList<>();
        for (int i = 0; i < a.length; i++) {
            int count = 0;
            for (int j = a.length - 1; j > i; j--) if (a[j] < a[i]) count++;
            answer.add(count);
        }
        return answer;
    }
    private void verify(int[] a) {
        int[] before = a.clone(), sorted = a.clone(); Arrays.sort(sorted);
        long expected = pairs(a);
        assertEquals(expected, InversionCounter.count(a));
        assertEquals(expected, InversionCounter.quadratic(a));
        var result = InversionCounter.counted(a);
        assertEquals(expected, result.inversions());
        assertEquals(Arrays.stream(sorted).boxed().toList(), result.sorted());
        assertArrayEquals(before, a);
        List<Integer> parts = new Smaller315().countSmaller(a);
        assertEquals(smaller(a), parts);
        assertEquals(expected, parts.stream().mapToLong(Integer::longValue).sum());
    }
    @Test void exhaustiveDuplicateAndSignedArrays() {
        for (int n = 0; n <= 7; n++) {
            int possibilities = (int) Math.pow(3, n);
            for (int mask = 0; mask < possibilities; mask++) {
                int[] a = new int[n]; int code = mask;
                for (int i = 0; i < n; i++) { a[i] = code % 3 - 1; code /= 3; }
                verify(a);
            }
        }
        verify(new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE, 0, Integer.MAX_VALUE});
        verify(new int[]{3, -1, 3, 2, -1});
    }
    @Test void randomModelsAndTraceBatchProofs() {
        Random random = new Random(7142026);
        for (int trial = 0; trial < 5000; trial++) {
            int[] a = new int[random.nextInt(45)];
            for (int i = 0; i < a.length; i++) a[i] = trial % 5 == 0 ? random.nextInt() : random.nextInt(15)-7;
            verify(a);
            var trace = InversionCounter.trace(a); long running = 0;
            for (var batch : trace.batches()) {
                assertTrue(batch.lo() <= batch.leftStart() && batch.leftStart() < batch.mid());
                assertTrue(batch.mid() < batch.hi());
                assertEquals(batch.mid()-batch.leftStart(), batch.added());
                assertEquals(batch.added(), batch.leftSuffix().size());
                for (int value : batch.leftSuffix()) assertTrue(value > batch.rightValue());
                for (int i=1;i<batch.leftSuffix().size();i++)
                    assertTrue(batch.leftSuffix().get(i-1) <= batch.leftSuffix().get(i));
                running += batch.added(); assertEquals(running, batch.total());
                assertThrows(UnsupportedOperationException.class, () -> batch.leftSuffix().add(8));
            }
            assertEquals(pairs(a), running); assertEquals(running, trace.result().inversions());
            assertThrows(UnsupportedOperationException.class, () -> trace.batches().clear());
            assertThrows(UnsupportedOperationException.class, () -> trace.result().sorted().add(8));
        }
    }
    @Test void longCountsAndOwnershipBoundaries() {
        int n=100000; int[] descending = new int[n];
        for (int i=0;i<n;i++) descending[i]=n-i;
        long maximum = (long)n*(n-1)/2;
        assertEquals(4999950000L, maximum);
        assertEquals(maximum, InversionCounter.count(descending));
        assertEquals(n, descending[0]);
        int[] equal = new int[n]; Arrays.fill(equal, Integer.MIN_VALUE);
        assertEquals(0, InversionCounter.count(equal));
        assertThrows(NullPointerException.class, () -> InversionCounter.count(null));
        assertThrows(NullPointerException.class, () -> InversionCounter.quadratic(null));
        assertThrows(NullPointerException.class, () -> InversionCounter.counted(null));
        assertThrows(NullPointerException.class, () -> InversionCounter.trace(null));
        assertThrows(IllegalArgumentException.class, () -> InversionCounter.trace(new int[49]));
        assertEquals(0, InversionCounter.trace(new int[48]).result().inversions());
    }
    @Test void officialPracticeExamples() {
        var heights = new Heights1051();
        assertEquals(3, heights.heightChecker(new int[]{1,1,4,2,1,3}));
        assertEquals(5, heights.heightChecker(new int[]{5,1,2,3,4}));
        assertEquals(0, heights.heightChecker(new int[]{1,2,3,4,5}));
        var ideal = new Ideal775();
        assertTrue(ideal.isIdealPermutation(new int[]{1,0,2}));
        assertFalse(ideal.isIdealPermutation(new int[]{1,2,0}));
        var smaller = new Smaller315();
        assertEquals(List.of(2,1,1,0), smaller.countSmaller(new int[]{5,2,6,1}));
        assertEquals(List.of(0), smaller.countSmaller(new int[]{-1}));
        assertEquals(List.of(0,0), smaller.countSmaller(new int[]{-1,-1}));
    }
    @Test void practiceModelsAndLargeBoundaries() {
        Random random = new Random(1051775); var h = new Heights1051(); var p = new Ideal775();
        for (int trial=0;trial<4000;trial++) {
            int[] a = new int[1+random.nextInt(100)], frequency=new int[101];
            for (int i=0;i<a.length;i++) { a[i]=1+random.nextInt(100); frequency[a[i]]++; }
            int expected=0,index=0;
            for(int value=1;value<=100;value++) for(int k=0;k<frequency[value];k++)
                if(a[index++]!=value) expected++;
            int[] before=a.clone(); assertEquals(expected,h.heightChecker(a)); assertArrayEquals(before,a);
            int[] permutation=new int[1+random.nextInt(50)];
            for(int i=0;i<permutation.length;i++) permutation[i]=i;
            for(int i=permutation.length-1;i>0;i--){int j=random.nextInt(i+1),v=permutation[i];permutation[i]=permutation[j];permutation[j]=v;}
            long local=0;for(int i=1;i<permutation.length;i++) if(permutation[i-1]>permutation[i]) local++;
            before=permutation.clone();assertEquals(pairs(permutation)==local,p.isIdealPermutation(permutation));assertArrayEquals(before,permutation);
        }
        assertEquals(0,h.heightChecker(new int[]{100}));
        int[] same=new int[100];Arrays.fill(same,100);assertEquals(0,h.heightChecker(same));
        int n=100000; int[] a=new int[n];for(int i=0;i<n;i++)a[i]=i;
        assertTrue(p.isIdealPermutation(a));
        for(int i=0;i<n;i+=2){a[i]=i+1;a[i+1]=i;}
        assertTrue(p.isIdealPermutation(a));
        a[0]=n-1;a[n-1]=1;assertFalse(p.isIdealPermutation(a));
        int[] equal=new int[n];Arrays.fill(equal,-10000);
        assertEquals(Collections.nCopies(n,0),new Smaller315().countSmaller(equal));
        int[] blocks=new int[n];Arrays.fill(blocks,0,n/2,10000);Arrays.fill(blocks,n/2,n,-10000);
        List<Integer> counts=new Smaller315().countSmaller(blocks);
        for(int i=0;i<n;i++)assertEquals(i<n/2?n/2:0,counts.get(i));
        assertEquals(10000,blocks[0]);
    }
}
