package atlas.sorting;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
class DistributionBucketPracticeTest {
    @Test void heightBucketsMatchIndependentSort() {
        var s = new atlas.sorting.adapters.bucketheight.Solution();
        assertEquals(3,s.heightChecker(new int[]{1,1,4,2,1,3}));assertEquals(5,s.heightChecker(new int[]{5,1,2,3,4}));assertEquals(0,s.heightChecker(new int[]{1,2,3,4,5}));
        Random r=new Random(1051709);
        for(int t=0;t<12000;t++) {
            int[] a=new int[1+r.nextInt(100)];for(int i=0;i<a.length;i++)a[i]=1+r.nextInt(100);
            int[] old=a.clone(),sorted=a.clone();Arrays.sort(sorted);int count=0;for(int i=0;i<a.length;i++)if(a[i]!=sorted[i])count++;
            assertEquals(count,s.heightChecker(a));assertArrayEquals(old,a);
        }
    }
    @Test void gapSummaryMatchesSortedNeighbors() {
        var s=new atlas.sorting.adapters.rangegap.Solution();assertEquals(3,s.maximumGap(new int[]{3,6,9,1}));assertEquals(0,s.maximumGap(new int[]{10}));
        Random r=new Random(164709);
        for(int t=0;t<15000;t++) {
            int[] a=new int[1+r.nextInt(70)];for(int i=0;i<a.length;i++)a[i]=r.nextInt(t%2==0?5:1000000001);
            int[] old=a.clone(),sorted=a.clone();Arrays.sort(sorted);int want=0;for(int i=1;i<a.length;i++)want=Math.max(want,sorted[i]-sorted[i-1]);
            assertEquals(want,s.maximumGap(a));assertArrayEquals(old,a);
        }
        assertEquals(1000000000,s.maximumGap(new int[]{0,1000000000}));
        int[] large=new int[100000];for(int i=0;i<large.length;i++)large[i]=i*10000;assertEquals(10000,s.maximumGap(large));
    }
    private boolean near(int[] a,int index,int value) {
        for(int i=0;i<a.length;i++)for(int j=Math.max(0,i-index);j<i;j++)if(Math.abs((long)a[i]-a[j])<=value)return true;return false;
    }
    @Test void activeWindowMatchesEveryPair() {
        var s=new atlas.sorting.adapters.windowbuckets.Solution();
        assertTrue(s.containsNearbyAlmostDuplicate(new int[]{1,2,3,1},3,0));assertFalse(s.containsNearbyAlmostDuplicate(new int[]{1,5,9,1,5,9},2,3));
        Random r=new Random(220709);
        for(int t=0;t<18000;t++) {
            int[] a=new int[2+r.nextInt(50)];for(int i=0;i<a.length;i++)a[i]=t%2==0?r.nextInt(31)-15:r.nextInt(2000000001)-1000000000;
            int index=1+r.nextInt(a.length),value=t%2==0?r.nextInt(9):r.nextInt(1000000001);int[] old=a.clone();
            assertEquals(near(a,index,value),s.containsNearbyAlmostDuplicate(a,index,value));assertArrayEquals(old,a);
        }
        assertFalse(s.containsNearbyAlmostDuplicate(new int[]{-1,1},1,1));
        assertTrue(s.containsNearbyAlmostDuplicate(new int[]{-3,-2},1,1));
        assertFalse(s.containsNearbyAlmostDuplicate(new int[]{-1000000000,1000000000},1,1000000000));
        int[] large=new int[100000];for(int i=0;i<large.length;i++)large[i]=i*10000;assertFalse(s.containsNearbyAlmostDuplicate(large,100000,0));
    }
}
