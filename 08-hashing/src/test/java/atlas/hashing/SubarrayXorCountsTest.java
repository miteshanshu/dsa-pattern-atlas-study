package atlas.hashing;

import org.junit.jupiter.api.Test;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class SubarrayXorCountsTest {
    @Test void examplesMultiplicityAndBoundaryOrder() {
        assertEquals(4L, SubarrayXorCounts.byEarlierFrequencies(new int[]{4,2,2,6,4},6));
        assertEquals(6L, SubarrayXorCounts.byEarlierFrequencies(new int[3],0));
        assertEquals(1L, SubarrayXorCounts.byEarlierFrequencies(new int[]{0},0));
        assertEquals(0L, SubarrayXorCounts.byEarlierFrequencies(new int[]{1},0));
        assertEquals(1L, SubarrayXorCounts.byEarlierFrequencies(new int[]{-1,-1},0));
        assertEquals(0L, SubarrayXorCounts.byEarlierFrequencies(new int[0],0));
    }
    @Test void everyAlgorithmMatchesArithmeticColumnOracle() {
        Random random = new Random(8092026);
        for (int t=0;t<4000;t++) {
            int[] a = new int[random.nextInt(10)];
            for(int i=0;i<a.length;i++) a[i]=random.nextInt();
            int target=t%2==0?random.nextInt():0;
            if(t%3==0 && a.length>0) target=a[random.nextInt(a.length)];
            int[] before=a.clone();long want=oracle(a,target);
            assertEquals(want,SubarrayXorCounts.byExtendingStarts(a,target));
            assertEquals(want,SubarrayXorCounts.byPrefixPairs(a,target));
            assertEquals(want,SubarrayXorCounts.byEarlierFrequencies(a,target));
            assertArrayEquals(before,a);
        }
        int[] edges={Integer.MIN_VALUE,-1,0,Integer.MAX_VALUE,Integer.MIN_VALUE,-1};
        for(int target:edges) assertEquals(oracle(edges,target),SubarrayXorCounts.byEarlierFrequencies(edges,target));
    }
    @Test void longAnswerAndNullContract() {
        assertEquals(5_000_050_000L,SubarrayXorCounts.byEarlierFrequencies(new int[100000],0));
        assertThrows(NullPointerException.class,()->SubarrayXorCounts.byExtendingStarts(null,0));
        assertThrows(NullPointerException.class,()->SubarrayXorCounts.byPrefixPairs(null,0));
        assertThrows(NullPointerException.class,()->SubarrayXorCounts.byEarlierFrequencies(null,0));
    }
    private static long oracle(int[] a,int target) {
        long answer=0;
        for(int l=0;l<a.length;l++) for(int r=l;r<a.length;r++) {
            boolean equal=true;long divisor=1;
            for(int bit=0;bit<32;bit++,divisor*=2) {
                int ones=0;for(int i=l;i<=r;i++) ones+=(int)((Integer.toUnsignedLong(a[i])/divisor)%2);
                if(ones%2!=(Integer.toUnsignedLong(target)/divisor)%2){equal=false;break;}
            }
            if(equal)answer++;
        }
        return answer;
    }
}
