package atlas.strings;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class SubstringReductionsTest {
    private String binary(int bits,int n) {
        StringBuilder s=new StringBuilder();
        for(int i=0;i<n;i++)s.append((bits&(1<<i))==0?'a':'b');
        return s.toString();
    }
    private boolean palindrome(String s,int length) {
        for(int l=0,r=length-1;l<r;l++,r--)if(s.charAt(l)!=s.charAt(r))return false;
        return true;
    }
    @Test void allShortRepeatedInputsAgainstMaterializedText() {
        for(int n=1;n<=5;n++)for(int a=0;a<(1<<n);a++)
            for(int m=1;m<=7;m++)for(int b=0;b<(1<<m);b++) {
                String base=binary(a,n),target=binary(b,m),built="";int expected=-1;
                for(int copies=1;copies<=m+1;copies++) {
                    built+=base;if(built.contains(target)){expected=copies;break;}
                }
                assertEquals(expected,SubstringReductions.repeatedStringMatch(base,target));
            }
    }
    @Test void allShortPalindromesAgainstDirectPrefixScan() {
        for(int n=0;n<=12;n++)for(int bits=0;bits<(1<<n);bits++) {
            String s=binary(bits,n);int length=n;
            while(!palindrome(s,length))length--;
            String expected=new StringBuilder(s.substring(length)).reverse().append(s).toString();
            String actual=SubstringReductions.shortestPalindrome(s);
            assertEquals(expected,actual);assertTrue(palindrome(actual,actual.length()));assertTrue(actual.endsWith(s));
        }
    }
    @Test void allFourOfficialReductionExamples() {
        assertEquals(3,SubstringReductions.repeatedStringMatch("abcd","cdabcdab"));
        assertEquals(2,SubstringReductions.repeatedStringMatch("a","aa"));
        assertEquals("aaacecaaa",SubstringReductions.shortestPalindrome("aacecaaa"));
        assertEquals("dcbabcd",SubstringReductions.shortestPalindrome("abcd"));
    }
    @Test void boundaryCrossingAndImpossibleAlphabet() {
        assertEquals(2,SubstringReductions.repeatedStringMatch("abc","cab"));
        assertEquals(1,SubstringReductions.repeatedStringMatch("abc","b"));
        assertEquals(-1,SubstringReductions.repeatedStringMatch("ab","ac"));
        assertEquals("",SubstringReductions.shortestPalindrome(""));
        assertEquals("a",SubstringReductions.shortestPalindrome("a"));
        assertEquals("abba",SubstringReductions.shortestPalindrome("abba"));
    }
    @Test void linearSizeAdversarialInputs() {
        assertEquals(10000,SubstringReductions.repeatedStringMatch("a","a".repeat(10000)));
        String s="a".repeat(49999)+"b";
        assertEquals("b"+s,SubstringReductions.shortestPalindrome(s));
    }
    @Test void contracts() {
        assertThrows(NullPointerException.class,()->SubstringReductions.repeatedStringMatch(null,"a"));
        assertThrows(NullPointerException.class,()->SubstringReductions.shortestPalindrome(null));
        assertThrows(IllegalArgumentException.class,()->SubstringReductions.repeatedStringMatch("","a"));
        assertThrows(IllegalArgumentException.class,()->SubstringReductions.repeatedStringMatch("a",""));
        assertThrows(IllegalArgumentException.class,()->SubstringReductions.repeatedStringMatch("A","a"));
        assertThrows(IllegalArgumentException.class,()->SubstringReductions.shortestPalindrome("#"));
    }
}
