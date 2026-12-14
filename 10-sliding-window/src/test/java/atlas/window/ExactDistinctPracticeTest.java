package atlas.window;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;
import atlas.window.practice.exactdistinct.RedundantPrefix992;
import atlas.window.practice.exactdistinct.OddSubarrays1248;
import atlas.window.practice.exactdistinct.BinarySum930;

class ExactDistinctPracticeTest {
    @Test void exact992ExamplesAndIndependentEnumeration() {
        var s=new RedundantPrefix992();
        assertEquals(7,s.subarraysWithKDistinct(new int[]{1,2,1,2,3},2));
        assertEquals(3,s.subarraysWithKDistinct(new int[]{1,2,1,3,4},3));
        Random r=new Random(1010992);
        for(int t=0;t<1800;t++) {
            int n=1+r.nextInt(13),k=1+r.nextInt(n),want=0;int[]a=new int[n];
            for(int i=0;i<n;i++)a[i]=1+r.nextInt(n);
            int[] before=a.clone();
            for(int l=0;l<n;l++)for(int e=l+1;e<=n;e++) {
                boolean[]seen=new boolean[n+1];int d=0;
                for(int j=l;j<e;j++)if(!seen[a[j]]){seen[a[j]]=true;d++;}
                if(d==k)want++;
            }
            assertEquals(want,s.subarraysWithKDistinct(a,k));assertArrayEquals(before,a);
        }
    }

    @Test void niceExamplesAndIndependentEnumeration() {
        var s=new OddSubarrays1248();
        assertEquals(2,s.numberOfSubarrays(new int[]{1,1,2,1,1},3));
        assertEquals(0,s.numberOfSubarrays(new int[]{2,4,6},1));
        assertEquals(16,s.numberOfSubarrays(new int[]{2,2,2,1,2,2,1,2,2,2},2));
        Random r=new Random(1011248);
        for(int t=0;t<1800;t++) {
            int n=1+r.nextInt(14),k=1+r.nextInt(n),want=0;int[]a=new int[n];
            for(int i=0;i<n;i++)a[i]=1+r.nextInt(100000);
            int[]before=a.clone();
            for(int l=0;l<n;l++)for(int e=l+1;e<=n;e++) {
                int odd=0;for(int j=l;j<e;j++)if(a[j]%2!=0)odd++;
                if(odd==k)want++;
            }
            assertEquals(want,s.numberOfSubarrays(a,k));assertArrayEquals(before,a);
        }
    }

    @Test void binaryExamplesZerosAndIndependentEnumeration() {
        var s=new BinarySum930();
        assertEquals(4,s.numSubarraysWithSum(new int[]{1,0,1,0,1},2));
        assertEquals(15,s.numSubarraysWithSum(new int[5],0));
        assertEquals(450015000,s.numSubarraysWithSum(new int[30000],0));
        Random r=new Random(1010930);
        for(int t=0;t<1800;t++) {
            int n=1+r.nextInt(14),goal=r.nextInt(n+1),want=0;int[]a=new int[n];
            for(int i=0;i<n;i++)a[i]=r.nextInt(2);
            int[]before=a.clone();
            for(int l=0;l<n;l++)for(int e=l+1;e<=n;e++) {
                int sum=0;for(int j=l;j<e;j++)sum+=a[j];if(sum==goal)want++;
            }
            assertEquals(want,s.numSubarraysWithSum(a,goal));assertArrayEquals(before,a);
        }
    }
}
