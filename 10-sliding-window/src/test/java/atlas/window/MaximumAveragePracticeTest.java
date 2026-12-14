package atlas.window;

import atlas.window.adapters.p643.MaximumAverage643;
import atlas.window.adapters.p1343.AverageThreshold1343;
import atlas.window.adapters.p2090.RadiusAverage2090;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class MaximumAveragePracticeTest {
    @Test void officialExistingAverageExamplesRemainUnchanged() {
        var a=new MaximumAverage643();
        assertEquals(12.75,a.findMaxAverage(new int[]{1,12,-5,-6,50,3},4));
        assertEquals(5.0,a.findMaxAverage(new int[]{5},1));
        var t=new AverageThreshold1343();
        assertEquals(3,t.numOfSubarrays(new int[]{2,2,2,2,5,5,5,8},3,4));
        assertEquals(6,t.numOfSubarrays(new int[]{11,13,17,23,29,31,7,5,2,3},3,5));
    }

    @Test void allCurrentOfficialRadiusExamples() {
        var r=new RadiusAverage2090();
        assertArrayEquals(new int[]{-1,-1,-1,5,4,4,-1,-1,-1},r.getAverages(new int[]{7,4,3,9,1,8,5,2,6},3));
        assertArrayEquals(new int[]{100000},r.getAverages(new int[]{100000},0));
        assertArrayEquals(new int[]{-1},r.getAverages(new int[]{8},100000));
    }

    @Test void radiusNativeRandomIndependentDirectSumsAndOwnership() {
        var solution=new RadiusAverage2090();Random r=new Random(20901003);
        for(int trial=0;trial<3000;trial++) {
            int n=1+r.nextInt(35),k=r.nextInt(n+3);int[] a=new int[n],expected=new int[n];
            for(int i=0;i<n;i++)a[i]=r.nextInt(100001);
            Arrays.fill(expected,-1);int[] before=a.clone();
            for(int i=k;i<n-k;i++) {long sum=0;for(int j=i-k;j<=i+k;j++)sum+=a[j];expected[i]=(int)(sum/(2L*k+1));}
            int[] actual=solution.getAverages(a,k);assertArrayEquals(expected,actual);assertArrayEquals(before,a);
            assertArrayEquals(expected,MaximumAverageWindow.centeredTruncated(a,k));
            actual[0]=-7;assertArrayEquals(before,a);
        }
    }

    @Test void radiusDomainMaximumNeedsLongButReturnsIntMean() {
        int[] a=new int[100000];Arrays.fill(a,100000);
        int[] result=new RadiusAverage2090().getAverages(a,49999);
        assertEquals(100000,result[49999]);assertEquals(100000,result[50000]);
        assertEquals(-1,result[49998]);assertEquals(-1,result[50001]);
        assertArrayEquals(new int[]{-1},new RadiusAverage2090().getAverages(new int[]{8},Integer.MAX_VALUE));
    }
}
