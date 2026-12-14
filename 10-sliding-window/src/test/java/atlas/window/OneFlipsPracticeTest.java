package atlas.window;

import atlas.window.practice.flips.*;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OneFlipsPracticeTest {
    @Test void officialExamples() {
        var run=new FlipRun485();assertEquals(3,run.findMaxConsecutiveOnes(new int[]{1,1,0,1,1,1}));assertEquals(2,run.findMaxConsecutiveOnes(new int[]{1,0,1,1,0,1}));
        var budget=new FlipBudget1004();assertEquals(6,budget.longestOnes(new int[]{1,1,1,0,0,0,1,1,1,1,0},2));assertEquals(10,budget.longestOnes(new int[]{0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1},3));
        var parity=new FlipParity995();assertEquals(2,parity.minKBitFlips(new int[]{0,1,0},1));assertEquals(-1,parity.minKBitFlips(new int[]{1,1,0},2));assertEquals(3,parity.minKBitFlips(new int[]{0,0,0,1,0,1,1,0},3));
    }
    @Test void independentBudgetEnumeration() {
        Random r=new Random(1004485);var run=new FlipRun485();var budget=new FlipBudget1004();
        for(int trial=0;trial<2000;trial++){
            int[] a=new int[1+r.nextInt(16)];for(int i=0;i<a.length;i++)a[i]=r.nextInt(2);int k=r.nextInt(a.length+1),best=0,plain=0;
            for(int l=0;l<a.length;l++)for(int e=l+1;e<=a.length;e++){int z=0;for(int i=l;i<e;i++)z+=1-a[i];if(z<=k)best=Math.max(best,e-l);if(z==0)plain=Math.max(plain,e-l);}
            assertEquals(best,budget.longestOnes(a,k));assertEquals(plain,run.findMaxConsecutiveOnes(a));
        }
    }
    @Test void independentShortestPathFixedFlipOracle() {
        var solver=new FlipParity995();
        for(int n=1;n<=8;n++)for(int k=1;k<=n;k++){
            int goal=(1<<n)-1;int[] distance=new int[1<<n];Arrays.fill(distance,-1);distance[goal]=0;ArrayDeque<Integer> q=new ArrayDeque<>();q.add(goal);
            while(!q.isEmpty()){int state=q.remove();for(int l=0;l+k<=n;l++){int next=state^(((1<<k)-1)<<l);if(distance[next]<0){distance[next]=distance[state]+1;q.add(next);}}}
            for(int state=0;state<=goal;state++){int[] a=new int[n];for(int i=0;i<n;i++)a[i]=(state>>i)&1;int[] copy=a.clone();assertEquals(distance[state],solver.minKBitFlips(a,k));assertArrayEquals(copy,a);}
        }
    }
}
