package atlas.strings;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class SubstringSearchTest {
    private void check(String text, String pattern) {
        int expected = text.indexOf(pattern);
        assertEquals(expected, SubstringSearch.bruteForce(text, pattern));
        assertEquals(expected, SubstringSearch.kmp(text, pattern));
        assertEquals(expected, SubstringSearch.zSearch(text, pattern));
        assertEquals(expected, SubstringSearch.rabinKarp(text, pattern));
        assertEquals(expected, SubstringSearch.rabinKarpWithModulus(text, pattern, 2));
    }
    private String binary(int mask, int size) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < size; i++) out.append((mask & (1 << i)) == 0 ? 'a' : 'b');
        return out.toString();
    }
    @Test void allSmallBinaryPairs() {
        for (int n = 0; n <= 8; n++) for (int t = 0; t < (1 << n); t++)
            for (int m = 0; m <= 5; m++) for (int p = 0; p < (1 << m); p++)
                check(binary(t,n), binary(p,m));
    }
    @Test void randomUtf16IncludingSurrogatesAndDelimiters() {
        Random r = new Random(5122026);
        for (int trial = 0; trial < 2500; trial++) {
            char[] a = new char[r.nextInt(65)], b = new char[r.nextInt(20)];
            for (int i = 0; i < a.length; i++) a[i] = (char)r.nextInt(65536);
            for (int i = 0; i < b.length; i++) b[i] = (char)r.nextInt(65536);
            String text = new String(a);
            check(text, new String(b));
            int from = r.nextInt(a.length + 1), to = from + r.nextInt(a.length - from + 1);
            check(text, text.substring(from,to));
        }
    }
    @Test void officialExamples() { check("sadbutsad","sad");check("leetcode","leeto"); }
    @Test void emptyAndLongerPattern() {check("","");check("abc","");check("","x");check("a","aa");}
    @Test void overlappingAndFinalMatch() {check("aaaaa","aaa");check("abababac","ababac");check("abc","c");}
    @Test void realDelimiterAndZeroUnits() {check("#a\u0000#b", "\u0000#");check("$$##", "##");}
    @Test void forcedCollisionsDoNotCreateMatches() {
        assertEquals(-1,SubstringSearch.rabinKarpWithModulus("aa", "cc",2));
        assertEquals(2,SubstringSearch.rabinKarpWithModulus("aacc", "cc",2));
    }
    @Test void prefixAndZDefinitionsAgainstDirectLoops() {
        for (int n = 0; n <= 10; n++) for (int bits = 0; bits < (1 << n); bits++) {
            String s = binary(bits,n);int[] p = new int[n], z = new int[n];
            for (int end = 0; end < n; end++) for (int len = 1; len <= end; len++)
                if (s.substring(0,len).equals(s.substring(end-len+1,end+1))) p[end] = len;
            for (int start = 1; start < n; start++)
                while (start + z[start] < n && s.charAt(z[start]) == s.charAt(start+z[start])) z[start]++;
            assertArrayEquals(p,SubstringSearch.prefixFunction(s));
            assertArrayEquals(z,SubstringSearch.zFunction(s));
        }
    }
    @Test void knownFallbackTables() {
        assertArrayEquals(new int[]{0,0,1,2,3,0},SubstringSearch.prefixFunction("ababac"));
        assertArrayEquals(new int[]{0,0,3,0,1,0},SubstringSearch.zFunction("ababac"));
    }
    @Test void longAdversarialFallback() {
        String text="a".repeat(100000)+"b", pattern="a".repeat(1000)+"b";
        assertEquals(99000,SubstringSearch.kmp(text,pattern));
        assertEquals(99000,SubstringSearch.zSearch(text,pattern));
    }
    @Test void nullContracts() {
        assertThrows(NullPointerException.class,()->SubstringSearch.bruteForce(null,""));
        assertThrows(NullPointerException.class,()->SubstringSearch.kmp("",null));
        assertThrows(NullPointerException.class,()->SubstringSearch.zSearch(null,""));
        assertThrows(NullPointerException.class,()->SubstringSearch.rabinKarp("",null));
        assertThrows(NullPointerException.class,()->SubstringSearch.prefixFunction(null));
        assertThrows(NullPointerException.class,()->SubstringSearch.zFunction(null));
    }
    @Test void judgeAndFreshTables() {
        assertEquals(0,new SubstringSearchJudge().strStr("sadbutsad","sad"));
        int[] a=SubstringSearch.prefixFunction("aaa");a[1]=99;
        assertArrayEquals(new int[]{0,1,2},SubstringSearch.prefixFunction("aaa"));
        assertThrows(IllegalArgumentException.class,()->SubstringSearch.rabinKarpWithModulus("a","a",1));
    }
}
