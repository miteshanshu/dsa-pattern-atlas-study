package atlas.sorting;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class CountingPracticeTest {
    @Test void heightCountsMatchSortingAndPreserveInput() {
        var solution=new atlas.sorting.heightmismatch.Solution();
        assertEquals(3,solution.heightChecker(new int[]{1,1,4,2,1,3}));
        assertEquals(5,solution.heightChecker(new int[]{5,1,2,3,4}));
        assertEquals(0,solution.heightChecker(new int[]{1,2,3,4,5}));
        for(int n=0;n<=8;n++){int total=(int)Math.pow(3,n);
            for(int code=0;code<total;code++){int x=code;int[] a=new int[n];for(int i=0;i<n;i++){a[i]=x%3+1;x/=3;}
                int[] before=a.clone(),s=a.clone();Arrays.sort(s);int expected=0;for(int i=0;i<n;i++)if(a[i]!=s[i])expected++;
                assertEquals(expected,solution.heightChecker(a));assertArrayEquals(before,a);}}
        assertEquals(0,solution.heightChecker(new int[0]));
        assertThrows(NullPointerException.class,()->solution.heightChecker(null));
        assertThrows(IllegalArgumentException.class,()->solution.heightChecker(new int[]{0}));
        assertThrows(IllegalArgumentException.class,()->solution.heightChecker(new int[]{101}));
    }
    @Test void cappedCitationCountsMatchDirectThresholdOracle() {
        var solution=new atlas.sorting.cappedcitations.Solution();
        assertEquals(3,solution.hIndex(new int[]{3,0,6,1,5}));assertEquals(1,solution.hIndex(new int[]{1,3,1}));
        Random r=new Random(274707);
        for(int repeat=0;repeat<12000;repeat++){int[] a=r.ints(r.nextInt(50),0,1001).toArray(),before=a.clone();int expected=0;
            for(int h=0;h<=a.length;h++){int count=0;for(int value:a)if(value>=h)count++;if(count>=h)expected=h;}
            assertEquals(expected,solution.hIndex(a));assertArrayEquals(before,a);}
        int[] max=new int[5000];Arrays.fill(max,1000);assertEquals(1000,solution.hIndex(max));
        assertEquals(2,solution.hIndex(new int[]{Integer.MAX_VALUE,Integer.MAX_VALUE}));
        assertThrows(IllegalArgumentException.class,()->solution.hIndex(new int[]{-1}));
        assertThrows(NullPointerException.class,()->solution.hIndex(null));
    }
    @Test void occupancyCyclesMatchMembershipAcrossDuplicatesAndExtremes() {
        var solution=new atlas.sorting.positiveoccupancy.Solution();
        assertEquals(3,solution.firstMissingPositive(new int[]{1,2,0}));assertEquals(2,solution.firstMissingPositive(new int[]{3,4,-1,1}));
        assertEquals(1,solution.firstMissingPositive(new int[]{7,8,9,11,12}));
        for(int n=0;n<=7;n++){int total=(int)Math.pow(5,n);
            for(int code=0;code<total;code++){int x=code;int[] a=new int[n];Set<Integer> seen=new HashSet<>();
                for(int i=0;i<n;i++){a[i]=x%5-1;x/=5;seen.add(a[i]);}int expected=1;while(seen.contains(expected))expected++;
                assertEquals(expected,solution.firstMissingPositive(a));}}
        assertEquals(2,solution.firstMissingPositive(new int[]{Integer.MIN_VALUE,1,Integer.MAX_VALUE,1}));
        int[] wide=new int[100000];for(int i=0;i<wide.length;i++)wide[i]=wide.length-i;
        assertEquals(100001,solution.firstMissingPositive(wide));
        assertThrows(NullPointerException.class,()->solution.firstMissingPositive(null));
    }
}
