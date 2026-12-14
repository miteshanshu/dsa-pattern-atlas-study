package atlas.hashing;

import atlas.hashing.nativeadapters.Harmonious594;
import atlas.hashing.nativeadapters.DisjointStream352;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class ConsecutivePracticeTest {
    @Test void harmoniousAgainstAllSubsets() {
        Harmonious594 solution=new Harmonious594();Random r=new Random(5940810);
        for(int t=0;t<1500;t++) {
            int[] a=new int[r.nextInt(11)];for(int i=0;i<a.length;i++)a[i]=r.nextInt(8)-4;
            int best=0;
            for(int mask=1;mask<(1<<a.length);mask++) {
                int low=Integer.MAX_VALUE,high=Integer.MIN_VALUE,count=0;
                for(int i=0;i<a.length;i++)if((mask&(1<<i))!=0){low=Math.min(low,a[i]);high=Math.max(high,a[i]);count++;}
                if((long)high-low==1)best=Math.max(best,count);
            }
            assertEquals(best,solution.findLHS(a));
        }
        assertEquals(0,solution.findLHS(new int[]{Integer.MIN_VALUE,Integer.MAX_VALUE}));
        assertEquals(5,solution.findLHS(new int[]{1,3,2,2,5,2,3,7}));
        assertEquals(0,solution.findLHS(new int[]{1,1,1,1}));
        assertThrows(NullPointerException.class,()->solution.findLHS(null));
    }
    @Test void streamAgainstBooleanUniverseAfterEveryInsertion() {
        DisjointStream352 s=new DisjointStream352();boolean[] seen=new boolean[10001];Random r=new Random(3520810);
        assertEquals(0,s.getIntervals().length);
        for(int t=0;t<3000;t++) {
            int v=t%7==0?r.nextInt(10001):r.nextInt(100);s.addNum(v);seen[v]=true;
            List<int[]> expected=new ArrayList<>();
            for(int i=0;i<seen.length;i++)if(seen[i]){int start=i;while(i+1<seen.length&&seen[i+1])i++;expected.add(new int[]{start,i});}
            int[][] actual=s.getIntervals();assertEquals(expected.size(),actual.length);
            for(int i=0;i<actual.length;i++)assertArrayEquals(expected.get(i),actual[i]);
            if(actual.length>0)actual[0][0]=-100;
        }
        assertThrows(IllegalArgumentException.class,()->s.addNum(-1));
        assertThrows(IllegalArgumentException.class,()->s.addNum(10001));
    }
    @Test void streamBridgesAndExtendsWithoutDuplicates() {
        DisjointStream352 s=new DisjointStream352();
        for(int n:new int[]{1,3,7,2,6,2})s.addNum(n);
        assertArrayEquals(new int[]{1,3},s.getIntervals()[0]);assertArrayEquals(new int[]{6,7},s.getIntervals()[1]);
        s.addNum(5);s.addNum(4);assertEquals(1,s.getIntervals().length);assertArrayEquals(new int[]{1,7},s.getIntervals()[0]);
        s.addNum(0);s.addNum(10000);assertArrayEquals(new int[]{0,7},s.getIntervals()[0]);
    }
}
