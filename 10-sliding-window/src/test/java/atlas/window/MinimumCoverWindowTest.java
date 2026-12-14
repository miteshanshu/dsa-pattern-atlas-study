package atlas.window;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class MinimumCoverWindowTest {
    private static void check(String s, String t, int l, int r, int u, int v) {
        var want = l < 0 ? Optional.<MinimumCoverWindow.Range>empty()
                : Optional.of(new MinimumCoverWindow.Range(l,r,u,v));
        assertEquals(want, MinimumCoverWindow.shortest(s,t));
        assertEquals(want, MinimumCoverWindow.byMissingCopies(s,t));
        assertEquals(want, MinimumCoverWindow.quadratic(s,t));
    }
    @Test void examplesMultiplicityAndSurplus() {
        check("ADOBECODEBANC","ABC",9,13,9,13);
        check("AAABBC","AABC",1,6,1,6);
        check("a","aa",-1,0,0,0);
        check("a","a",0,1,0,1);
        check("xxy","z",-1,0,0,0);
    }
    @Test void emptyTargetMissingAndEarliestEqualLength() {
        check("","",0,0,0,0); check("abc","",0,0,0,0); check("","a",-1,0,0,0);
        check("abxba","ab",0,2,0,2); check("baba","ab",0,2,0,2);
    }
    @Test void codePointsAreNotCodeUnitsOrGraphemes() {
        check("\ud83d\ude00ab\ud83d\ude00","a\ud83d\ude00",0,2,0,3);
        check("\ud83dX\ude00","\ud83d\ude00",-1,0,0,0);
        check("\u00e9","e\u0301",-1,0,0,0);
        check("\ud800a","\ud800",0,1,0,1);
        // The later two-code-point cover beats the earlier three-code-point cover.
        check("a\ud83d\ude00bxxab","ab",5,7,6,8);
    }
    @Test void traceCapDoesNotChangeTheCandidatePrefix() {
        var all=MinimumCoverWindow.trace("ADOBECODEBANC","ABC",100);
        assertEquals(10,all.size());
        for(int cap:new int[]{0,1,4,100})assertEquals(all.subList(0,Math.min(cap,all.size())),MinimumCoverWindow.trace("ADOBECODEBANC","ABC",cap));
        assertThrows(UnsupportedOperationException.class,()->all.add(null));
        assertTrue(MinimumCoverWindow.trace("abc","",100).isEmpty());
        for(var c:all)assertEquals(c.requiredTypes(),c.satisfiedTypes());
    }
    @Test void nullsAndMalformedCoordinateShapesReject() {
        assertThrows(NullPointerException.class,()->MinimumCoverWindow.shortest(null,""));
        assertThrows(NullPointerException.class,()->MinimumCoverWindow.shortest("",null));
        assertThrows(IllegalArgumentException.class,()->MinimumCoverWindow.trace("","",-1));
        assertThrows(IllegalArgumentException.class,()->new MinimumCoverWindow.Range(-1,0,0,0));
        assertThrows(IllegalArgumentException.class,()->new MinimumCoverWindow.Range(0,2,0,1));
    }
    @Test void seededExhaustiveMultisetOracle() {
        Random r=new Random(1011);int[] alphabet={65,66,67,0x1f600};
        for(int trial=0;trial<3000;trial++) {
            String s=text(r,r.nextInt(11),alphabet),t=text(r,r.nextInt(6),alphabet);
            int[] a=s.codePoints().toArray(),b=t.codePoints().toArray();Arrays.sort(b);
            MinimumCoverWindow.Range want=t.isEmpty()?new MinimumCoverWindow.Range(0,0,0,0):null;
            for(int l=0;l<a.length;l++)for(int end=l+1;end<=a.length;end++) {
                int[] c=Arrays.copyOfRange(a,l,end);Arrays.sort(c);int j=0;
                for(int token:c)if(j<b.length&&token==b[j])j++;
                if(j==b.length&&(want==null||end-l<want.lengthCodePoints()))want=new MinimumCoverWindow.Range(l,end,s.offsetByCodePoints(0,l),s.offsetByCodePoints(0,end));
            }
            assertEquals(Optional.ofNullable(want),MinimumCoverWindow.shortest(s,t));
            assertEquals(Optional.ofNullable(want),MinimumCoverWindow.byMissingCopies(s,t));
            assertEquals(Optional.ofNullable(want),MinimumCoverWindow.quadratic(s,t));
        }
    }
    private static String text(Random r,int n,int[] alphabet) {StringBuilder b=new StringBuilder();for(int i=0;i<n;i++)b.appendCodePoint(alphabet[r.nextInt(alphabet.length)]);return b.toString();}
}
