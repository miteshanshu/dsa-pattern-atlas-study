package atlas.window;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;
import atlas.window.practice.MinimumSum209;
import atlas.window.practice.ZeroBudget1004;
import atlas.window.practice.SignedShortest862;

class VariableWindowPracticeTest {
    private int shortest(int[] a, long target, int absent) {
        for (int size = 1; size <= a.length; size++) {
            for (int start = 0; start + size <= a.length; start++) {
                long sum = 0;
                for (int i = start; i < start + size; i++) sum += a[i];
                if (sum >= target) return size;
            }
        }
        return absent;
    }
    @Test void everyCurrentOfficialExample() {
        var a = new MinimumSum209(); var b = new ZeroBudget1004(); var c = new SignedShortest862();
        assertEquals(2,a.minSubArrayLen(7,new int[]{2,3,1,2,4,3}));
        assertEquals(1,a.minSubArrayLen(4,new int[]{1,4,4}));
        assertEquals(0,a.minSubArrayLen(11,new int[]{1,1,1,1,1,1,1,1}));
        assertEquals(6,b.longestOnes(new int[]{1,1,1,0,0,0,1,1,1,1,0},2));
        assertEquals(10,b.longestOnes(new int[]{0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1},3));
        assertEquals(1,c.shortestSubarray(new int[]{1},1));
        assertEquals(-1,c.shortestSubarray(new int[]{1,2},4));
        assertEquals(3,c.shortestSubarray(new int[]{2,-1,2},3));
    }
    @Test void positiveAndBinaryIndependentOracles() {
        Random r = new Random(2091004); var a = new MinimumSum209(); var b = new ZeroBudget1004();
        for (int trial = 0; trial < 3000; trial++) {
            int n = r.nextInt(17)+1, target = r.nextInt(120)+1, k = r.nextInt(n+1);
            int[] costs = new int[n], binary = new int[n];
            for (int i = 0; i < n; i++) {costs[i]=r.nextInt(20)+1;binary[i]=r.nextInt(2);}
            int[] before = costs.clone();
            assertEquals(shortest(costs,target,0),a.minSubArrayLen(target,costs));
            assertArrayEquals(before,costs);
            int best = 0;
            for (int l=0;l<n;l++) for (int end=l;end<n;end++) {
                int zeros=0;for(int i=l;i<=end;i++)if(binary[i]==0)zeros++;
                if(zeros<=k)best=Math.max(best,end-l+1);
            }
            before=binary.clone();assertEquals(best,b.longestOnes(binary,k));assertArrayEquals(before,binary);
        }
    }
    @Test void signedDequeIndependentOracleAndCountermodels() {
        Random r = new Random(862); var s = new SignedShortest862();
        for (int trial=0;trial<5000;trial++) {
            int[] a=new int[r.nextInt(20)+1];for(int i=0;i<a.length;i++)a[i]=r.nextInt(41)-20;
            int k=r.nextInt(80)+1;int[] before=a.clone();
            assertEquals(shortest(a,k,-1),s.shortestSubarray(a,k));assertArrayEquals(before,a);
        }
        assertEquals(1,s.shortestSubarray(new int[]{1,-1,3},3));
        assertEquals(2,s.shortestSubarray(new int[]{-4,6,8},13));
        int[] large=new int[100000];java.util.Arrays.fill(large,100000);
        assertEquals(10000,s.shortestSubarray(large,1000000000));
    }
}
