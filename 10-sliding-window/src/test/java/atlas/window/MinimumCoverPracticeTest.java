package atlas.window;

import atlas.window.practice.cover.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
class MinimumCoverPracticeTest {
    @Test void officialMinimumCoverAndSeededBaseline() {
        var x=new CoverMinimum76();assertEquals("BANC",x.minWindow("ADOBECODEBANC","ABC"));assertEquals("a",x.minWindow("a","a"));assertEquals("",x.minWindow("a","aa"));
        Random r=new Random(76);
        for(int trial=0;trial<2000;trial++){
            String s=text(r,r.nextInt(15)+1,"ABCx"),t=text(r,r.nextInt(5)+1,"ABC");
            var want=MinimumCoverWindow.quadratic(s,t);assertEquals(want.map(w->s.substring(w.startUtf16(),w.endUtf16())).orElse(""),x.minWindow(s,t));
        }
    }
    @Test void officialThreeCharacterCountsAndExhaustiveRanges() {
        var x=new CoverThree1358();assertEquals(10,x.numberOfSubstrings("abcabc"));assertEquals(3,x.numberOfSubstrings("aaacb"));assertEquals(1,x.numberOfSubstrings("abc"));
        Random r=new Random(1358);
        for(int trial=0;trial<2000;trial++){
            String s=text(r,r.nextInt(15)+3,"abc");int want=0;
            for(int l=0;l<s.length();l++)for(int end=l+1;end<=s.length();end++){String w=s.substring(l,end);if(w.indexOf('a')>=0&&w.indexOf('b')>=0&&w.indexOf('c')>=0)want++;}
            assertEquals(want,x.numberOfSubstrings(s));
        }
    }
    @Test void officialBalancedReplacementAndOutsideCounts() {
        var x=new CoverBalanced1234();assertEquals(0,x.balancedString("QWER"));assertEquals(1,x.balancedString("QQWE"));assertEquals(2,x.balancedString("QQQW"));
        Random r=new Random(1234);
        for(int trial=0;trial<2000;trial++){
            String s=text(r,4*(r.nextInt(4)+1),"QWER");int quota=s.length()/4,want=s.length();
            for(int l=0;l<=s.length();l++)for(int end=l;end<=s.length();end++){
                int[] outside=new int[128];for(int i=0;i<s.length();i++)if(i<l||i>=end)outside[s.charAt(i)]++;
                boolean valid=true;for(char c:new char[]{'Q','W','E','R'})if(outside[c]>quota)valid=false;
                if(valid)want=Math.min(want,end-l);
            }
            assertEquals(want,x.balancedString(s));
        }
    }
    private static String text(Random r,int n,String alphabet){StringBuilder b=new StringBuilder();for(int i=0;i<n;i++)b.append(alphabet.charAt(r.nextInt(alphabet.length())));return b.toString();}
}
