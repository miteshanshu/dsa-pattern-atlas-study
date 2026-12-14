package atlas.window;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class DistinctBudgetWindowTest {
    private static DistinctBudgetWindow.Range oracle(int[] a, int k) {
        int start = 0, length = 0;
        for (int l = 0; l < a.length; l++) for (int r = l + 1; r <= a.length; r++) {
            int[] copy = Arrays.copyOfRange(a, l, r); Arrays.sort(copy);
            int distinct = 0;
            for (int i = 0; i < copy.length; i++) if (i == 0 || copy[i] != copy[i-1]) distinct++;
            if (distinct <= k && r-l > length) { start=l;length=r-l; }
        }
        return new DistinctBudgetWindow.Range(start,start+length);
    }
    private static long count(int[] a,int k) {
        long out=0;
        for(int l=0;l<a.length;l++) for(int r=l+1;r<=a.length;r++) {
            int[] b=Arrays.copyOfRange(a,l,r);Arrays.sort(b);int d=0;
            for(int i=0;i<b.length;i++)if(i==0||b[i]!=b[i-1])d++;
            if(d<=k)out++;
        }
        return out;
    }
    private static void check(int[] a,int k) {
        int[] before=a.clone();var expected=oracle(a,k);
        assertEquals(expected,DistinctBudgetWindow.longest(a,k));
        assertEquals(expected,DistinctBudgetWindow.quadratic(a,k));
        assertEquals(expected,DistinctBudgetWindow.binarySearch(a,k));
        assertEquals(count(a,k),DistinctBudgetWindow.countAtMost(a,k));assertArrayEquals(before,a);
        var trace=DistinctBudgetWindow.trace(a,k,100);
        for(var s:trace) {
            int[] prefix=Arrays.copyOf(a,s.right()+1);assertEquals(oracle(prefix,k),s.best());
            assertEquals(count(prefix,k),s.count());assertTrue(s.distinct()<=k);
            if(s.left()>0) {
                int[] b=Arrays.copyOfRange(a,s.left()-1,s.right()+1);assertTrue(Arrays.stream(b).distinct().count()>k);
            }
        }
    }
    @Test void exhaustiveSmallTokensAndBudgets() {
        for(int n=0;n<=6;n++) {
            int bound=1;for(int i=0;i<n;i++)bound*=3;
            for(int bits=0;bits<bound;bits++) {int x=bits;int[] a=new int[n];for(int i=0;i<n;i++){a[i]=x%3-1;x/=3;}
                for(int k=0;k<=4;k++)check(a,k);
            }
        }
    }
    @Test void seededSignedFullIntCasesAndLargeCounts() {
        Random random=new Random(1009);
        for(int trial=0;trial<2000;trial++) {int[] a=new int[random.nextInt(15)];for(int i=0;i<a.length;i++)a[i]=random.nextInt(5)==0?random.nextInt():random.nextInt(5);check(a,random.nextInt(7));}
        int[] a=new int[100000];Arrays.fill(a,Integer.MIN_VALUE);
        assertEquals(5000050000L,DistinctBudgetWindow.countAtMost(a,1));assertEquals(new DistinctBudgetWindow.Range(0,100000),DistinctBudgetWindow.longest(a,Integer.MAX_VALUE));
        check(new int[]{Integer.MIN_VALUE,Integer.MAX_VALUE,Integer.MIN_VALUE},2);
    }
    @Test void traceRepeatedRemovalAndEmptyBudget() {
        int[] a={1,2,1,3,3,2,2,4};var full=DistinctBudgetWindow.trace(a,2,99);
        assertEquals(8,full.size());assertEquals(2,full.get(3).left());assertEquals(3,full.get(5).left());assertEquals(5,full.get(7).left());
        assertEquals(new DistinctBudgetWindow.Range(3,7),full.get(7).best());
        assertEquals(full.subList(0,2),DistinctBudgetWindow.trace(a,2,2));assertEquals(List.of(),DistinctBudgetWindow.trace(a,2,0));
        assertThrows(UnsupportedOperationException.class,()->full.clear());
        var zeros=DistinctBudgetWindow.trace(a,0,99);for(var s:zeros){assertEquals(s.right()+1,s.left());assertEquals(0,s.distinct());assertEquals(0,s.count());}
        assertThrows(NullPointerException.class,()->DistinctBudgetWindow.longest(null,0));
        assertThrows(IllegalArgumentException.class,()->DistinctBudgetWindow.longest(a,-1));
        assertThrows(IllegalArgumentException.class,()->DistinctBudgetWindow.trace(a,1,-1));
        assertThrows(IllegalArgumentException.class,()->new DistinctBudgetWindow.Range(2,1));
    }
    @Test void scalarBoundariesMalformedTextAndEarliestTies() {
        var out=DistinctBudgetWindow.longestScalars("a\uD83D\uDE42a\uD83D\uDE42b",2);
        assertEquals(new DistinctBudgetWindow.Range(0,4),out.tokens());assertEquals(new DistinctBudgetWindow.Range(0,6),out.utf16());
        assertEquals(new DistinctBudgetWindow.TextRange(new DistinctBudgetWindow.Range(0,0),new DistinctBudgetWindow.Range(0,0)),DistinctBudgetWindow.longestScalars("",0));
        for(String s:new String[]{"\uD800","a\uDC00","\uD800x"})assertThrows(IllegalArgumentException.class,()->DistinctBudgetWindow.longestScalars(s,0));
        assertThrows(NullPointerException.class,()->DistinctBudgetWindow.longestScalars(null,0));
        assertEquals(new DistinctBudgetWindow.Range(0,2),DistinctBudgetWindow.longest(new int[]{1,1,2,2},1));
        Random r=new Random(340);int[] alphabet={97,98,0x1f642,0x301};
        for(int t=0;t<1000;t++){int[] a=new int[r.nextInt(10)];StringBuilder text=new StringBuilder();int[] offsets=new int[a.length+1];for(int i=0;i<a.length;i++){offsets[i]=text.length();a[i]=alphabet[r.nextInt(alphabet.length)];text.appendCodePoint(a[i]);}offsets[a.length]=text.length();int k=r.nextInt(5);var expected=oracle(a,k);var actual=DistinctBudgetWindow.longestScalars(text.toString(),k);assertEquals(expected,actual.tokens());assertEquals(new DistinctBudgetWindow.Range(offsets[expected.start()],offsets[expected.end()]),actual.utf16());}
    }
}
