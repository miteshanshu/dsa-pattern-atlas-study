package atlas.window;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.Random;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class MaximumSumKTest {
    @Test void signedExamplesAndEarliestTies() {
        assertEquals(new MaximumSumK.Range(1, 4, 10), MaximumSumK.maximum(new int[]{-5,4,-1,7,-8,7},3).orElseThrow());
        assertEquals(new MaximumSumK.Range(1,3,-7),MaximumSumK.maximum(new int[]{-8,-2,-5},2).orElseThrow());
        assertEquals(new MaximumSumK.Range(0,2,4),MaximumSumK.maximum(new int[]{2,2,2},2).orElseThrow());
        assertEquals(new MaximumSumK.Range(0,1,0),MaximumSumK.maximum(new int[]{0,0},1).orElseThrow());
    }
    @Test void validationAndNoCompleteCandidate() {
        assertThrows(NullPointerException.class,()->MaximumSumK.maximum(null,1));
        for (int k : new int[]{0,-1,Integer.MIN_VALUE}) {
            assertThrows(IllegalArgumentException.class,()->MaximumSumK.maximum(new int[0],k));
            assertThrows(IllegalArgumentException.class,()->MaximumSumK.recomputedMaximum(new int[0],k));
            assertThrows(IllegalArgumentException.class,()->MaximumSumK.prefixMaximum(new int[0],k));
        }
        assertEquals(Optional.empty(),MaximumSumK.maximum(new int[0],1));
        assertEquals(Optional.empty(),MaximumSumK.maximum(new int[]{1},2));
        assertEquals(Optional.empty(),MaximumSumK.maximum(new int[]{1},Integer.MAX_VALUE));
    }
    @Test void fullIntAndWholeArrayBounds() {
        assertEquals(4294967294L,MaximumSumK.maximum(new int[]{Integer.MAX_VALUE,Integer.MAX_VALUE},2).orElseThrow().sum());
        assertEquals(-4294967296L,MaximumSumK.maximum(new int[]{Integer.MIN_VALUE,Integer.MIN_VALUE},2).orElseThrow().sum());
        int[] a={Integer.MIN_VALUE,Integer.MAX_VALUE,Integer.MAX_VALUE};
        assertEquals(new MaximumSumK.Range(1,3,4294967294L),MaximumSumK.maximum(a,2).orElseThrow());
        assertEquals(new MaximumSumK.Range(0,3,2147483646L),MaximumSumK.maximum(a,3).orElseThrow());
    }
    @Test void independentEnumerationAndUnchangedInput() {
        Random random=new Random(10002);
        for (int trial=0;trial<4000;trial++) {
            int[] a=random.ints(random.nextInt(15),-20,21).toArray();int[] before=a.clone();
            for(int k=1;k<=a.length+1;k++) {
                var expected=MaximumSumK.recomputedMaximum(a,k);
                assertEquals(expected,MaximumSumK.maximum(a,k),Arrays.toString(a)+" k="+k);
                assertEquals(expected,MaximumSumK.prefixMaximum(a,k));
                expected.ifPresent(r->{long sum=0;for(int i=r.start();i<r.endExclusive();i++)sum+=a[i];assertEquals(r.sum(),sum);});
            }
            assertArrayEquals(before,a);
        }
    }
}
