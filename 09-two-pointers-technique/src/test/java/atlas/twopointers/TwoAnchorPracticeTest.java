package atlas.twopointers;

import atlas.twopointers.adapters.quadruples.SpecialQuadruplets1995;
import atlas.twopointers.adapters.quadruples.IncreasingQuadruplets2552;
import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TwoAnchorPracticeTest {
    private static int special(int[] a) {
        int count = 0;
        for (int i=0;i<a.length;i++) for(int j=i+1;j<a.length;j++)
            for(int k=j+1;k<a.length;k++) for(int l=k+1;l<a.length;l++)
                if(a[i]+a[j]+a[k]==a[l]) count++;
        return count;
    }
    private static long increasing(int[] a) {
        long count=0;
        for(int i=0;i<a.length;i++) for(int j=i+1;j<a.length;j++)
            for(int k=j+1;k<a.length;k++) for(int l=k+1;l<a.length;l++)
                if(a[i]<a[k]&&a[k]<a[j]&&a[j]<a[l]) count++;
        return count;
    }
    @Test void specialDifferenceBoundaryAndOfficialExamples() {
        SpecialQuadruplets1995 s = new SpecialQuadruplets1995();
        assertEquals(1,s.countQuadruplets(new int[]{1,2,3,6}));
        assertEquals(0,s.countQuadruplets(new int[]{3,3,6,4,5}));
        assertEquals(4,s.countQuadruplets(new int[]{1,1,1,3,5}));
        Random r=new Random(1995);
        for(int q=0;q<10000;q++) {
            int[]a=new int[4+r.nextInt(18)];for(int i=0;i<a.length;i++)a[i]=1+r.nextInt(q%2==0?100:7);
            int[]copy=a.clone();assertEquals(special(a),s.countQuadruplets(a));assertArrayEquals(copy,a);
        }
        int[]a=new int[50];Arrays.fill(a,1);for(int i=25;i<50;i++)a[i]=3;
        assertEquals(special(a),s.countQuadruplets(a));
    }
    private static void permutations(int[]a,int at,IncreasingQuadruplets2552 s) {
        if(at==a.length){assertEquals(increasing(a),s.countQuadruplets(a));return;}
        for(int j=at;j<a.length;j++){int t=a[at];a[at]=a[j];a[j]=t;permutations(a,at+1,s);t=a[at];a[at]=a[j];a[j]=t;}
    }
    @Test void increasingStatesAllSmallPermutationsAndOfficialExamples() {
        IncreasingQuadruplets2552 s = new IncreasingQuadruplets2552();
        assertEquals(2,s.countQuadruplets(new int[]{1,3,2,4,5}));
        assertEquals(0,s.countQuadruplets(new int[]{1,2,3,4}));
        for(int n=4;n<=8;n++){int[]a=new int[n];for(int i=0;i<n;i++)a[i]=i+1;permutations(a,0,s);}
        Random r=new Random(2552);
        for(int q=0;q<4000;q++){
            int[]a=new int[4+r.nextInt(16)];for(int i=0;i<a.length;i++)a[i]=i+1;
            for(int i=a.length-1;i>0;i--){int j=r.nextInt(i+1),t=a[i];a[i]=a[j];a[j]=t;}
            int[]copy=a.clone();assertEquals(increasing(a),s.countQuadruplets(a));assertArrayEquals(copy,a);
        }
    }
    @Test void increasingFullDomainLongCountAndRepeatedCalls() {
        IncreasingQuadruplets2552 s = new IncreasingQuadruplets2552();
        int[] a = new int[4000];
        for(int i=0;i<1000;i++){a[i]=i+1;a[1000+i]=2001+i;a[2000+i]=1001+i;a[3000+i]=3001+i;}
        assertEquals(1000000000000L,s.countQuadruplets(a));
        for(int i=0;i<a.length;i++)a[i]=i+1;assertEquals(0,s.countQuadruplets(a));
        for(int i=0;i<a.length;i++)a[i]=a.length-i;assertEquals(0,s.countQuadruplets(a));
        assertEquals(2,s.countQuadruplets(new int[]{1,3,2,4,5}));
    }
}
