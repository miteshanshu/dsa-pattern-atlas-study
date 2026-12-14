package atlas.twopointers.adapters.forward;

import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import org.junit.jupiter.api.Test;

class ForwardPracticeTest {
    private static String encoding(char[] a) {
        StringBuilder b=new StringBuilder();for(int i=0;i<a.length;){int j=i+1;while(j<a.length&&a[j]==a[i])j++;b.append(a[i]);if(j-i>1)b.append(j-i);i=j;}return b.toString();
    }
    private static String windowOracle(String s,String t) {
        if(t.isEmpty())return "";String best="";
        int[] need=new int[128];for(char c:t.toCharArray())need[c]++;
        for(int start=0;start<s.length();start++) {
            int[] have=new int[128];
            for(int end=start;end<s.length();end++) {
                have[s.charAt(end)]++;boolean ok=true;
                for(int c=0;c<128;c++)if(have[c]<need[c]){ok=false;break;}
                if(ok){String q=s.substring(start,end+1);if(best.isEmpty()||q.length()<best.length())best=q;break;}
            }
        }
        return best;
    }
    @Test void thirtyThousandIndependentQueriesEach() {
        Random r=new Random(2744376);Remove27 remove=new Remove27();Compress443 compress=new Compress443();Window76 window=new Window76();
        char[] alphabet={'a','B','1','?'};
        for(int trial=0;trial<30000;trial++) {
            int[] a=new int[r.nextInt(50)];for(int i=0;i<a.length;i++)a[i]=r.nextInt(7)-3;int value=r.nextInt(7)-3;
            int[] expected=Arrays.stream(a).filter(x->x!=value).toArray();int size=remove.removeElement(a,value);assertArrayEquals(expected,Arrays.copyOf(a,size));
            char[] b=new char[r.nextInt(60)];for(int i=0;i<b.length;i++)b[i]=alphabet[r.nextInt(4)];String expectedEncoding=encoding(b);size=compress.compress(b);assertEquals(expectedEncoding,new String(b,0,size));
            StringBuilder s=new StringBuilder(),t=new StringBuilder();for(int i=r.nextInt(13);i>0;i--)s.append(alphabet[r.nextInt(4)]);for(int i=r.nextInt(6);i>0;i--)t.append(alphabet[r.nextInt(4)]);
            assertEquals(windowOracle(s.toString(),t.toString()),window.minWindow(s.toString(),t.toString()));
        }
    }
    @Test void allEightOfficialExamplesAndRepeatedDeficits() {
        Remove27 r=new Remove27();int[] a={3,2,2,3};assertEquals(2,r.removeElement(a,3));assertArrayEquals(new int[]{2,2},Arrays.copyOf(a,2));
        a=new int[]{0,1,2,2,3,0,4,2};assertEquals(5,r.removeElement(a,2));assertArrayEquals(new int[]{0,1,3,0,4},Arrays.copyOf(a,5));
        Compress443 c=new Compress443();
        for(String[] pair:new String[][]{{"aabbccc","a2b2c3"},{"a","a"},{"abbbbbbbbbbbb","ab12"}}){char[] b=pair[0].toCharArray();int size=c.compress(b);assertEquals(pair[1],new String(b,0,size));}
        Window76 w=new Window76();assertEquals("BANC",w.minWindow("ADOBECODEBANC","ABC"));assertEquals("a",w.minWindow("a","a"));assertEquals("",w.minWindow("a","aa"));
        assertEquals("ABA",w.minWindow("ABAACBAB","AAB"));assertEquals("a",w.minWindow("aA","a"));assertEquals("",w.minWindow("abc",""));
    }
    @Test void longRunsAndLargeWindow() {
        char[] a=new char[200000];Arrays.fill(a,'9');int n=new Compress443().compress(a);assertEquals("9200000",new String(a,0,n));
        String s="a".repeat(100000)+"B";assertEquals("aB",new Window76().minWindow(s,"aB"));
        int[] all=new int[200000];assertEquals(0,new Remove27().removeElement(all,0));
    }
}
