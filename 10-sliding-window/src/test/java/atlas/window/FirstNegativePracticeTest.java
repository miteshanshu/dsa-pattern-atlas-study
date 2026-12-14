package atlas.window;

import atlas.window.adapters.gfg.FirstNegativeGfg;
import atlas.window.adapters.p2653.SubarrayBeauty2653;
import atlas.window.adapters.p239.WindowMaximum239;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class FirstNegativePracticeTest {
    @Test void officialFirstNegativeExamples() {
        assertEquals(List.of(-8,0,-6,-6), FirstNegativeGfg.firstNegInt(new int[]{-8,2,3,-6,10},2));
        assertEquals(List.of(-1,-1,-7,-15,-15,0), FirstNegativeGfg.firstNegInt(new int[]{12,-1,-7,8,-15,30,16,28},3));
        assertEquals(List.of(0,0), FirstNegativeGfg.firstNegInt(new int[]{12,1,3,5},3));
    }
    @Test void officialBeautyExamplesRankValuesNotArrivalOrder() {
        SubarrayBeauty2653 s = new SubarrayBeauty2653();
        assertArrayEquals(new int[]{-1,-2,-2}, s.getSubarrayBeauty(new int[]{1,-1,-3,-2,3},3,2));
        assertArrayEquals(new int[]{-1,-2,-3,-4}, s.getSubarrayBeauty(new int[]{-1,-2,-3,-4,-5},2,2));
        assertArrayEquals(new int[]{-3,0,-3,-3,-3}, s.getSubarrayBeauty(new int[]{-3,1,2,-3,0,-3},2,1));
        assertArrayEquals(new int[]{-9}, s.getSubarrayBeauty(new int[]{-2,-9,4},3,1));
        assertArrayEquals(new int[]{-2}, FirstNegativeWindow.values(new int[]{-2,-9,4},3));
    }
    @Test void officialMaximumExamplesAllowBackDominanceOnlyForMaximum() {
        WindowMaximum239 s = new WindowMaximum239();
        assertArrayEquals(new int[]{3,3,5,5,6,7}, s.maxSlidingWindow(new int[]{1,3,-1,-3,5,3,6,7},3));
        assertArrayEquals(new int[]{1}, s.maxSlidingWindow(new int[]{1},1));
        assertArrayEquals(new int[]{-2,-3}, s.maxSlidingWindow(new int[]{-2,-9,-3,-3},3));
    }
    @Test void nativeAdaptersAgreeWithIndependentScanAndSort() {
        Random r = new Random(2653239);
        SubarrayBeauty2653 beauty = new SubarrayBeauty2653(); WindowMaximum239 maximum = new WindowMaximum239();
        for (int trial = 0; trial < 4000; trial++) {
            int[] a = new int[1+r.nextInt(40)]; for (int i=0;i<a.length;i++) a[i]=r.nextInt(101)-50;
            int k=1+r.nextInt(a.length), x=1+r.nextInt(k); int[] before=a.clone();
            int[] b=new int[a.length-k+1], m=new int[b.length], f=new int[b.length];
            for(int left=0;left<b.length;left++) {
                int[] sorted=Arrays.copyOfRange(a,left,left+k);Arrays.sort(sorted);
                b[left]=Math.min(0,sorted[x-1]);m[left]=sorted[k-1];
                for(int at=left;at<left+k;at++) if(a[at]<0){f[left]=a[at];break;}
            }
            assertArrayEquals(b,beauty.getSubarrayBeauty(a,k,x)); assertArrayEquals(m,maximum.maxSlidingWindow(a,k));
            assertArrayEquals(f,FirstNegativeGfg.firstNegInt(a,k).stream().mapToInt(Integer::intValue).toArray());
            assertArrayEquals(before,a);
        }
    }
}
