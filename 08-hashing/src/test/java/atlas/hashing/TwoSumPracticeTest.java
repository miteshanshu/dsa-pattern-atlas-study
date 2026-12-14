package atlas.hashing;
import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class TwoSumPracticeTest {
    @Test void officialCasesAndDistinctIndexRules() {
        assertArrayEquals(new int[]{0,1},new TwoSum1().twoSum(new int[]{2,7,11,15},9));
        assertArrayEquals(new int[]{1,2},new TwoSum1().twoSum(new int[]{3,2,4},6));
        assertArrayEquals(new int[]{0,1},new TwoSum1().twoSum(new int[]{3,3},6));
        assertThrows(IllegalArgumentException.class,()->new TwoSum1().twoSum(new int[]{3},6));
        assertArrayEquals(new int[]{1,2},new TwoSum167().twoSum(new int[]{2,7,11,15},9));
        assertArrayEquals(new int[]{1,3},new TwoSum167().twoSum(new int[]{2,3,4},6));
        assertArrayEquals(new int[]{1,2},new TwoSum167().twoSum(new int[]{-1,0},-1));
        assertTrue(new TwoSum805().splitArraySameAverage(new int[]{1,2,3,4,5,6,7,8}));
        assertFalse(new TwoSum805().splitArraySameAverage(new int[]{3,1}));
    }
    @Test void sameAverageAgainstFullSubsetRationalOracle() {
        Random r=new Random(805805);
        for(int t=0;t<3000;t++) {
            int[] a=new int[1+r.nextInt(12)];long total=0;
            for(int i=0;i<a.length;i++){a[i]=r.nextInt(21);total+=a[i];}
            boolean expected=false;
            for(int mask=1;mask<(1<<a.length)-1;mask++) {
                long sum=0;int count=0;
                for(int i=0;i<a.length;i++)if((mask&(1<<i))!=0){sum+=a[i];count++;}
                if(sum*(a.length-count)==(total-sum)*count){expected=true;break;}
            }
            int[] before=a.clone();assertEquals(expected,new TwoSum805().splitArraySameAverage(a));assertArrayEquals(before,a);
        }
        assertFalse(new TwoSum805().splitArraySameAverage(new int[]{1}));
        assertTrue(new TwoSum805().splitArraySameAverage(new int[30]));
        assertFalse(new TwoSum805().splitArraySameAverage(new int[]{1,2}));
        assertTrue(new TwoSum805().splitArraySameAverage(new int[]{0,0}));
        assertThrows(IllegalArgumentException.class,()->new TwoSum805().splitArraySameAverage(new int[31]));
        assertThrows(NullPointerException.class,()->new TwoSum805().splitArraySameAverage(null));
    }
    @Test void pairAdaptersAgainstIndependentEnumeration() {
        Random r=new Random(1671);
        for(int t=0;t<3000;t++) {
            int[] a=new int[2+r.nextInt(25)];for(int i=0;i<a.length;i++)a[i]=r.nextInt(2001)-1000;
            int target=a[0]+a[a.length-1];int[] before=a.clone();
            int[] pair=new TwoSum1().twoSum(a,target);assertTrue(pair[0]<pair[1]);assertEquals((long)target,(long)a[pair[0]]+a[pair[1]]);assertArrayEquals(before,a);
            Arrays.sort(a);before=a.clone();pair=new TwoSum167().twoSum(a,target);assertTrue(pair[0]<pair[1]);assertEquals((long)target,(long)a[pair[0]-1]+a[pair[1]-1]);assertArrayEquals(before,a);
        }
        assertThrows(IllegalArgumentException.class,()->new TwoSum1().twoSum(new int[]{Integer.MAX_VALUE,Integer.MAX_VALUE},-2));
        assertThrows(IllegalArgumentException.class,()->new TwoSum167().twoSum(new int[]{Integer.MAX_VALUE,Integer.MAX_VALUE},-2));
        assertThrows(NullPointerException.class,()->new TwoSum1().twoSum(null,0));
        assertThrows(NullPointerException.class,()->new TwoSum167().twoSum(null,0));
    }
}
