package atlas.hashing;

import atlas.hashing.nativeadapters.Duplicate217;
import atlas.hashing.nativeadapters.Duplicates442;
import atlas.hashing.nativeadapters.DuplicateRange220;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class FindDuplicatesPracticeTest {
    @Test void officialExamples() {
        assertTrue(new Duplicate217().containsDuplicate(new int[]{1,2,3,1}));
        assertFalse(new Duplicate217().containsDuplicate(new int[]{1,2,3,4}));
        int[] a={4,3,2,7,8,2,3,1}; int[] before=a.clone();
        assertEquals(List.of(2,3),new Duplicates442().findDuplicates(a));assertArrayEquals(before,a);
        assertTrue(new DuplicateRange220().containsNearbyAlmostDuplicate(new int[]{1,2,3,1},3,0));
        assertFalse(new DuplicateRange220().containsNearbyAlmostDuplicate(new int[]{1,5,9,1,5,9},2,3));
    }
    @Test void signMarkingMatchesCountsAndRestores() {
        Random r=new Random(442804);
        for(int t=0;t<3000;t++) {
            int n=1+r.nextInt(30);List<Integer> pool=new ArrayList<>();
            for(int v=1;v<=n;v++){pool.add(v);pool.add(v);}
            Collections.shuffle(pool,r);int[] a=new int[n];
            for(int i=0;i<n;i++)a[i]=pool.get(i);
            int[] before=a.clone();List<Integer> expected=new ArrayList<>(FindDuplicates.distinctRepeatedBySets(a));
            List<Integer> actual=new Duplicates442().findDuplicates(a);
            Collections.sort(expected);Collections.sort(actual);assertEquals(expected,actual);assertArrayEquals(before,a);
            assertEquals(!expected.isEmpty(),new Duplicate217().containsDuplicate(a));
        }
    }
    @Test void bucketWindowAgainstAllPairs() {
        Random r=new Random(220804);var solver=new DuplicateRange220();
        for(int t=0;t<10000;t++) {
            int[] a=new int[r.nextInt(25)];
            for(int i=0;i<a.length;i++)a[i]=r.nextInt(4)==0?r.nextInt():r.nextInt(41)-20;
            int k=r.nextInt(30);int diff=r.nextBoolean()?r.nextInt(12):Integer.MAX_VALUE;
            boolean expected=false;
            for(int i=0;i<a.length;i++)for(int j=i+1;j<a.length;j++)
                if(j-i<=k && Math.abs((long)a[j]-a[i])<=diff)expected=true;
            int[] before=a.clone();assertEquals(expected,solver.containsNearbyAlmostDuplicate(a,k,diff));
            assertArrayEquals(before,a);
        }
    }
    @Test void exactBoundaryNegativeBucketsAndWidening() {
        var s=new DuplicateRange220();
        assertTrue(s.containsNearbyAlmostDuplicate(new int[]{-4,-1},1,3));
        assertFalse(s.containsNearbyAlmostDuplicate(new int[]{-4,0},1,3));
        assertFalse(s.containsNearbyAlmostDuplicate(new int[]{Integer.MIN_VALUE,Integer.MAX_VALUE},1,Integer.MAX_VALUE));
        assertFalse(s.containsNearbyAlmostDuplicate(new int[]{1,9,1},1,0));
        assertTrue(s.containsNearbyAlmostDuplicate(new int[]{1,9,1},2,0));
        assertFalse(s.containsNearbyAlmostDuplicate(new int[]{1,1},0,0));
        assertFalse(s.containsNearbyAlmostDuplicate(new int[]{1,1},1,-1));
    }
}
