package atlas.hashing;
import java.util.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class EqualPrefixStatesTest {
    @Test void sumOraclesAndOverflow() {
        Random random = new Random(819);
        int[] choices = {Integer.MIN_VALUE, Integer.MAX_VALUE, -3, -1, 0, 1, 3};
        for (int trial = 0; trial < 12000; trial++) {
            int[] a = new int[random.nextInt(17)];
            for (int i=0;i<a.length;i++) a[i]=choices[random.nextInt(choices.length)];
            int[] copy=a.clone(); long expected=independentZero(a);
            assertEquals(expected,EqualPrefixStates.zeroSumByExtending(a));
            assertEquals(expected,EqualPrefixStates.zeroSumByHashFrequency(a));
            assertEquals(expected,EqualPrefixStates.zeroSumByOrderedFrequency(a));
            assertArrayEquals(copy,a);
        }
        int[] zero=new int[100000];
        assertEquals(5000050000L,EqualPrefixStates.zeroSumByHashFrequency(zero));
        assertEquals(5000050000L,EqualPrefixStates.zeroSumByOrderedFrequency(zero));
        assertEquals(1,EqualPrefixStates.zeroSumByHashFrequency(new int[]{Integer.MAX_VALUE,Integer.MAX_VALUE,2,0}));
        assertThrows(NullPointerException.class,()->EqualPrefixStates.zeroSumByHashFrequency(null));
        assertThrows(NullPointerException.class,()->EqualPrefixStates.zeroSumByOrderedFrequency(null));
        assertThrows(NullPointerException.class,()->EqualPrefixStates.zeroSumByExtending(null));
    }
    private long independentZero(int[] a) {
        long count=0;
        for(int l=0;l<a.length;l++)for(int r=l;r<a.length;r++){
            java.math.BigInteger sum=java.math.BigInteger.ZERO;
            for(int i=l;i<=r;i++)sum=sum.add(java.math.BigInteger.valueOf(a[i]));
            if(sum.signum()==0)count++;
        }
        return count;
    }
    @Test void exactDifferenceStatesAgainstDirectCounts() {
        Random random=new Random(1819);
        for(int trial=0;trial<16000;trial++) {
            int[] a=new int[random.nextInt(22)];
            for(int i=0;i<a.length;i++)a[i]=random.nextInt(trial%2==0?2:3);
            long binary=0,ternary=0;
            for(int l=0;l<a.length;l++){
                int[] counts=new int[3];
                for(int r=l;r<a.length;r++){
                    counts[a[r]]++;
                    if(counts[0]==counts[1]&&counts[2]==0)binary++;
                    if(counts[0]==counts[1]&&counts[1]==counts[2])ternary++;
                }
            }
            assertEquals(ternary,EqualPrefixStates.equalTernaryCounts(a));
            if(trial%2==0)assertEquals(binary,EqualPrefixStates.equalBinaryCounts(a));
        }
        assertEquals(4,EqualPrefixStates.equalBinaryCounts(new int[]{0,1,0,1}));
        assertEquals(5,EqualPrefixStates.equalTernaryCounts(new int[]{0,1,2,0,1,2}));
        assertThrows(IllegalArgumentException.class,()->EqualPrefixStates.equalBinaryCounts(new int[]{2}));
        assertThrows(IllegalArgumentException.class,()->EqualPrefixStates.equalTernaryCounts(new int[]{-1}));
        assertThrows(NullPointerException.class,()->EqualPrefixStates.equalBinaryCounts(null));
        assertThrows(NullPointerException.class,()->EqualPrefixStates.equalTernaryCounts(null));
    }
}
