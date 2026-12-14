package atlas.twopointers;

import atlas.twopointers.adapters.triples.*;
import java.util.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FixedAnchorPracticeTest {
    @Test void allEightOfficialExamples() {
        Arithmetic2367 arithmetic=new Arithmetic2367();
        assertEquals(2,arithmetic.arithmeticTriplets(new int[]{0,1,4,6,7,10},3));
        assertEquals(2,arithmetic.arithmeticTriplets(new int[]{4,5,6,7,8,9},2));
        Multiplicity923 multi=new Multiplicity923();
        assertEquals(20,multi.threeSumMulti(new int[]{1,1,2,2,3,3,4,4,5,5},8));
        assertEquals(12,multi.threeSumMulti(new int[]{1,1,2,2,2,2},5));
        assertEquals(1,multi.threeSumMulti(new int[]{2,1,3},6));
        Partition2035 partition=new Partition2035();
        assertEquals(2,partition.minimumDifference(new int[]{3,9,7,3}));
        assertEquals(72,partition.minimumDifference(new int[]{-36,36}));
        assertEquals(0,partition.minimumDifference(new int[]{2,-1,0,4,-2,-9}));
    }
    @Test void arithmeticIndependentPositionOracle() {
        Random random=new Random(2367);Arithmetic2367 solver=new Arithmetic2367();
        for(int q=0;q<30000;q++) {
            TreeSet<Integer>set=new TreeSet<>();for(int k=0;k<random.nextInt(20);k++)set.add(random.nextInt(201));
            int[]a=set.stream().mapToInt(v->v).toArray(),before=a.clone();int diff=1+random.nextInt(50),expected=0;
            for(int i=0;i<a.length;i++)for(int j=i+1;j<a.length;j++)for(int k=j+1;k<a.length;k++)
                if(a[j]-a[i]==diff&&a[k]-a[j]==diff)expected++;
            assertEquals(expected,solver.arithmeticTriplets(a,diff));assertArrayEquals(before,a);
        }
        int[]a=new int[200];for(int i=0;i<a.length;i++)a[i]=i;
        assertEquals(198,solver.arithmeticTriplets(a,1));
    }
    @Test void multiplicityIndependentCubicOracleAndModulo() {
        Random random=new Random(923);Multiplicity923 solver=new Multiplicity923();
        for(int q=0;q<30000;q++) {
            int[]a=new int[3+random.nextInt(18)];for(int i=0;i<a.length;i++)a[i]=random.nextInt(q%2==0?101:7);
            int[]before=a.clone();int target=random.nextInt(301),expected=0;
            for(int i=0;i<a.length;i++)for(int j=i+1;j<a.length;j++)for(int k=j+1;k<a.length;k++)if(a[i]+a[j]+a[k]==target)expected++;
            assertEquals(expected,solver.threeSumMulti(a,target));assertArrayEquals(before,a);
        }
        int[]equal=new int[3000];long expected=3000L*2999*2998/6;
        assertEquals(expected%1000000007L,solver.threeSumMulti(equal,0));
    }
    private static int partitionOracle(int[]a) {
        int n=a.length/2,total=Arrays.stream(a).sum(),best=Integer.MAX_VALUE;
        for(int mask=0;mask<(1<<a.length);mask++)if(Integer.bitCount(mask)==n) {
            int sum=0;for(int i=0;i<a.length;i++)if((mask&(1<<i))!=0)sum+=a[i];
            best=Math.min(best,Math.abs(2*sum-total));
        }
        return best;
    }
    @Test void cardinalityAwarePartitionIndependentWholeMaskOracle() {
        Random random=new Random(2035);Partition2035 solver=new Partition2035();
        for(int q=0;q<12000;q++) {
            int[]a=new int[2+2*random.nextInt(7)];for(int i=0;i<a.length;i++)a[i]=q%2==0?random.nextInt(20000001)-10000000:random.nextInt(21)-10;
            int[]before=a.clone();assertEquals(partitionOracle(a),solver.minimumDifference(a));assertArrayEquals(before,a);
        }
    }
    @Test void partitionMaximumDomainAndCardinalityCounterexamples() {
        Partition2035 solver=new Partition2035();int[]a=new int[30];Arrays.fill(a,10000000);
        assertEquals(0,solver.minimumDifference(a));for(int i=0;i<15;i++)a[i]=-10000000;
        assertEquals(20000000,solver.minimumDifference(a));
        assertEquals(72,solver.minimumDifference(new int[]{-36,36}));
        assertEquals(16,solver.minimumDifference(new int[]{1,2,3,20}));
    }
}
