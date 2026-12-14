package atlas.window;

import org.junit.jupiter.api.Test;
import atlas.window.practice.distinctbudget.FruitBudget904;
import atlas.window.practice.distinctbudget.FrequencyCap2958;
import atlas.window.practice.distinctbudget.TwoPass992;
import java.util.Arrays;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class DistinctBudgetPracticeTest {
    @Test void allCurrentOfficialExamples() {
        var fruit=new FruitBudget904();assertEquals(3,fruit.totalFruit(new int[]{1,2,1}));assertEquals(3,fruit.totalFruit(new int[]{0,1,2,2}));assertEquals(4,fruit.totalFruit(new int[]{1,2,3,2,2}));
        var cap=new FrequencyCap2958();assertEquals(6,cap.maxSubarrayLength(new int[]{1,2,3,1,2,3,1,2},2));assertEquals(2,cap.maxSubarrayLength(new int[]{1,2,1,2,1,2,1,2},1));assertEquals(4,cap.maxSubarrayLength(new int[]{5,5,5,5,5,5,5},4));
        var exact=new TwoPass992();assertEquals(7,exact.subarraysWithKDistinct(new int[]{1,2,1,2,3},2));assertEquals(3,exact.subarraysWithKDistinct(new int[]{1,2,1,3,4},3));
    }
    @Test void fruitAgainstIndependentSortedSegments() {
        Random r=new Random(904);var solver=new FruitBudget904();
        for(int t=0;t<5000;t++){int[] a=new int[1+r.nextInt(15)];for(int i=0;i<a.length;i++)a[i]=r.nextInt(a.length);int best=0;for(int l=0;l<a.length;l++)for(int e=l+1;e<=a.length;e++){int[] b=Arrays.copyOfRange(a,l,e);Arrays.sort(b);int d=1;for(int i=1;i<b.length;i++)if(b[i]!=b[i-1])d++;if(d<=2)best=Math.max(best,b.length);}int[] before=a.clone();assertEquals(best,solver.totalFruit(a));assertArrayEquals(before,a);}
    }
    @Test void multiplicityCapAgainstSortedRunCounts() {
        Random r=new Random(2958);var solver=new FrequencyCap2958();
        for(int t=0;t<5000;t++){int[] a=new int[1+r.nextInt(15)];for(int i=0;i<a.length;i++)a[i]=1+r.nextInt(7);int k=1+r.nextInt(a.length),best=0;for(int l=0;l<a.length;l++)for(int e=l+1;e<=a.length;e++){int[] b=Arrays.copyOfRange(a,l,e);Arrays.sort(b);int run=0;boolean good=true;for(int i=0;i<b.length;i++){run=i>0&&b[i]==b[i-1]?run+1:1;if(run>k)good=false;}if(good)best=Math.max(best,b.length);}assertEquals(best,solver.maxSubarrayLength(a,k));}
    }
    @Test void twoAtMostPassesAgainstEveryExactSegment() {
        Random r=new Random(992);var solver=new TwoPass992();
        for(int t=0;t<5000;t++){int[] a=new int[1+r.nextInt(15)];for(int i=0;i<a.length;i++)a[i]=1+r.nextInt(a.length);int k=1+r.nextInt(a.length),count=0;for(int l=0;l<a.length;l++)for(int e=l+1;e<=a.length;e++){int[] b=Arrays.copyOfRange(a,l,e);Arrays.sort(b);int d=1;for(int i=1;i<b.length;i++)if(b[i]!=b[i-1])d++;if(d==k)count++;}assertEquals(count,solver.subarraysWithKDistinct(a,k));}
    }
}
