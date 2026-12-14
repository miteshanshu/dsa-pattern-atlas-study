package atlas.window;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import atlas.window.judge.Vowels1456;
import atlas.window.judge.Cards1423;
import atlas.window.judge.MaximumSumGfg;
import org.junit.jupiter.api.Test;

class MaximumSumKPracticeTest {
    @Test void officialExamples() {
        var vowels=new Vowels1456();assertEquals(3,vowels.maxVowels("abciiidef",3));assertEquals(2,vowels.maxVowels("aeiou",2));assertEquals(2,vowels.maxVowels("leetcode",3));
        var cards=new Cards1423();assertEquals(12,cards.maxScore(new int[]{1,2,3,4,5,6,1},3));assertEquals(4,cards.maxScore(new int[]{2,2,2},2));assertEquals(55,cards.maxScore(new int[]{9,7,7,9,7,7,9},7));
        var direct=new MaximumSumGfg();assertEquals(700,direct.maxSubarraySum(new int[]{100,200,300,400},2));assertEquals(39,direct.maxSubarraySum(new int[]{1,4,2,10,23,3,1,0,20},4));assertEquals(400,direct.maxSubarraySum(new int[]{100,200,300,400},1));
    }
    @Test void displayContractDiscrepancyFailsLoudly() {
        int[] a=new int[3000];java.util.Arrays.fill(a,1000000);
        assertEquals(3000000000L,MaximumSumK.maximum(a,3000).orElseThrow().sum());
        assertThrows(ArithmeticException.class,()->new MaximumSumGfg().maxSubarraySum(a,3000));
    }
    @Test void independentVowelScansAndCardSplits() {
        Random r=new Random(14561423);String alphabet="aeioubcdf";
        for(int trial=0;trial<3000;trial++) {
            int n=1+r.nextInt(15),k=1+r.nextInt(n);StringBuilder text=new StringBuilder();
            for(int i=0;i<n;i++)text.append(alphabet.charAt(r.nextInt(alphabet.length())));
            int expected=0;for(int start=0;start<=n-k;start++){int count=0;for(int i=start;i<start+k;i++)if("aeiou".indexOf(text.charAt(i))>=0)count++;expected=Math.max(expected,count);}
            assertEquals(expected,new Vowels1456().maxVowels(text.toString(),k));
            int[] a=r.ints(n,1,101).toArray(),before=a.clone();int best=0;
            for(int left=0;left<=k;left++){int score=0;for(int i=0;i<left;i++)score+=a[i];for(int i=n-(k-left);i<n;i++)score+=a[i];best=Math.max(best,score);}
            assertEquals(best,new Cards1423().maxScore(a,k));assertArrayEquals(before,a);
        }
    }
    @Test void judgeLimitsAndAllCardBoundary() {
        int[] a=new int[100000];java.util.Arrays.fill(a,10000);assertEquals(1000000000,new Cards1423().maxScore(a,a.length));
        assertEquals(0,new Vowels1456().maxVowels("bcdf",4));assertEquals(1,new Vowels1456().maxVowels("a",1));
    }
}
