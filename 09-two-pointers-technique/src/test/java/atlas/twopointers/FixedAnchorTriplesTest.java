package atlas.twopointers;

import java.math.BigInteger;
import java.util.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FixedAnchorTriplesTest {
    private static void check(int[] a, long target) {
        int[] before = a.clone();
        long equal = 0, below = 0, range = 0;
        for (int i=0;i<a.length;i++) for (int j=i+1;j<a.length;j++) for (int k=j+1;k<a.length;k++) {
            long sum = (long)a[i]+a[j]+a[k];
            if (sum==target) equal++;
            if (sum<target) below++;
            if (sum>=-3 && sum<=target) range++;
        }
        assertEquals(BigInteger.valueOf(equal),FixedAnchorTriples.equalByEnumeration(a,target));
        assertEquals(BigInteger.valueOf(equal),FixedAnchorTriples.equalByPointers(a,target));
        assertEquals(BigInteger.valueOf(below),FixedAnchorTriples.below(a,target));
        if(target>=-3) assertEquals(BigInteger.valueOf(range),FixedAnchorTriples.inRange(a,-3,target));
        assertArrayEquals(before,a);
    }
    private static void all(int[] a,int at) {
        if(at==a.length) { for(int target=-7;target<=7;target++)check(a,target);return; }
        for(int value:new int[]{-2,0,2}) {a[at]=value;all(a,at+1);}
    }
    @Test void exhaustiveOccurrenceTriplesAndBoundaries() {
        for(int n=0;n<=7;n++) all(new int[n],0);
    }
    @Test void seededFullIntSumsAndArbitraryLongTargets() {
        Random random=new Random(904);
        for(int trial=0;trial<20000;trial++) {
            int[] a=new int[random.nextInt(14)];
            for(int i=0;i<a.length;i++)a[i]=trial%2==0?random.nextInt():random.nextInt(11)-5;
            check(a,trial%3==0?Long.MIN_VALUE:trial%3==1?Long.MAX_VALUE:random.nextInt(21)-10);
        }
        for(long target:new long[]{3L*Integer.MIN_VALUE,3L*Integer.MAX_VALUE,-1,0,1})
            check(new int[]{Integer.MIN_VALUE,Integer.MIN_VALUE,Integer.MIN_VALUE,Integer.MAX_VALUE,Integer.MAX_VALUE,Integer.MAX_VALUE,0},target);
    }
    @Test void duplicateAnchorsRunsAndCountedBlocks() {
        assertEquals(BigInteger.valueOf(4),FixedAnchorTriples.equalByPointers(new int[4],0));
        assertEquals(BigInteger.valueOf(20),FixedAnchorTriples.equalByPointers(new int[]{1,1,2,2,3,3,4,4,5,5},8));
        assertEquals(BigInteger.valueOf(12),FixedAnchorTriples.equalByPointers(new int[]{1,1,2,2,2,2},5));
        int[] a={-1,0,1,2,-1,-4};
        assertEquals(BigInteger.valueOf(3),FixedAnchorTriples.equalByPointers(a,0));
        assertEquals(BigInteger.valueOf(12),FixedAnchorTriples.below(a,0));
        assertEquals(BigInteger.valueOf(5),FixedAnchorTriples.inRange(a,-1,0));
        assertEquals(BigInteger.ZERO,FixedAnchorTriples.inRange(new int[]{-2,-1,0,1,2},4,9));
    }
    @Test void exactLargeCountsAndFullDomainShortcut() {
        int n=10000;int[] a=new int[n];
        BigInteger choose=BigInteger.valueOf(n).multiply(BigInteger.valueOf(n-1L)).multiply(BigInteger.valueOf(n-2L)).divide(BigInteger.valueOf(6));
        assertEquals(choose,FixedAnchorTriples.equalByPointers(a,0));
        assertEquals(choose,FixedAnchorTriples.below(a,Long.MAX_VALUE));
        assertEquals(choose,FixedAnchorTriples.inRange(a,Long.MIN_VALUE,Long.MAX_VALUE));
        assertEquals(BigInteger.ZERO,FixedAnchorTriples.below(a,0));
        assertEquals(BigInteger.ZERO,FixedAnchorTriples.equalByPointers(a,Long.MIN_VALUE));
    }
    @Test void nullAndReversedIntervalContracts() {
        assertThrows(NullPointerException.class,()->FixedAnchorTriples.equalByEnumeration(null,0));
        assertThrows(NullPointerException.class,()->FixedAnchorTriples.equalByPointers(null,0));
        assertThrows(NullPointerException.class,()->FixedAnchorTriples.below(null,0));
        assertThrows(NullPointerException.class,()->FixedAnchorTriples.inRange(null,0,1));
        assertThrows(IllegalArgumentException.class,()->FixedAnchorTriples.inRange(new int[0],1,0));
        assertEquals(BigInteger.ZERO,FixedAnchorTriples.inRange(new int[0],Long.MIN_VALUE,Long.MAX_VALUE));
    }
}
