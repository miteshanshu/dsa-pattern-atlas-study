package atlas.strings;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class LexicographicalTest {
    private static final String ALPHABET = "abcdefghijklmnopqrstuvwxyz";

    @Test void comparisonUsesFirstDifferentUnitAndThenPrefixLength() {
        String[] words = {"", "a", "aa", "ab", "b", "A", "\u0000", "\uFFFF",
                "\uD800", "\uD83D\uDE00", "\uE000", "e\u0301", "é"};
        for (String a : words) for (String b : words)
            assertEquals(Integer.signum(a.compareTo(b)), Integer.signum(Lexicographical.compareUtf16(a,b)));
        Random random = new Random(521L);
        for (int t = 0; t < 10000; t++) {
            StringBuilder a = new StringBuilder(), b = new StringBuilder();
            for (int i = random.nextInt(20); i > 0; i--) a.append((char) random.nextInt(65536));
            for (int i = random.nextInt(20); i > 0; i--) b.append((char) random.nextInt(65536));
            assertEquals(Integer.signum(a.toString().compareTo(b.toString())),
                    Integer.signum(Lexicographical.compareUtf16(a.toString(), b.toString())));
        }
        assertThrows(NullPointerException.class, () -> Lexicographical.compareUtf16(null, ""));
        assertThrows(NullPointerException.class, () -> Lexicographical.compareUtf16("", null));
    }

    @Test void customAlphabetHandlesPrefixesEqualityAndLaterInvalidWords() {
        assertTrue(Lexicographical.isAlienSorted(new String[]{"hello","leetcode"}, "hlabcdefgijkmnopqrstuvwxyz"));
        assertFalse(Lexicographical.isAlienSorted(new String[]{"word","world","row"}, "worldabcefghijkmnpqstuvxyz"));
        assertFalse(Lexicographical.isAlienSorted(new String[]{"apple","app"}, ALPHABET));
        assertTrue(Lexicographical.isAlienSorted(new String[]{"", "a", "a", "aa"}, ALPHABET));
        assertTrue(Lexicographical.isAlienSorted(new String[0], ALPHABET));
        assertThrows(IllegalArgumentException.class, () -> Lexicographical.isAlienSorted(new String[]{"z","a","!"}, ALPHABET));
        assertThrows(IllegalArgumentException.class, () -> Lexicographical.isAlienSorted(new String[]{"a"}, "a".repeat(26)));
        assertThrows(IllegalArgumentException.class, () -> Lexicographical.isAlienSorted(new String[]{"a"}, "abc"));
        assertThrows(NullPointerException.class, () -> Lexicographical.isAlienSorted(new String[]{"z","a",null}, ALPHABET));
        assertThrows(NullPointerException.class, () -> Lexicographical.isAlienSorted(null, ALPHABET));
        assertThrows(NullPointerException.class, () -> Lexicographical.isAlienSorted(new String[0], null));
    }

    @Test void randomAlienOrdersMatchRankEncodedNaturalOrder() {
        Random r = new Random(953L);
        for (int t=0; t<3000; t++) {
            char[] order = ALPHABET.toCharArray();
            for (int i=25;i>0;i--) { int j=r.nextInt(i+1); char x=order[i];order[i]=order[j];order[j]=x; }
            int[] rank=new int[26]; for(int i=0;i<26;i++)rank[order[i]-'a']=i;
            String[] words=new String[1+r.nextInt(8)], encoded=new String[words.length];
            for(int i=0;i<words.length;i++) {
                StringBuilder a=new StringBuilder(),b=new StringBuilder();
                for(int j=r.nextInt(10);j>0;j--) {char c=(char)('a'+r.nextInt(26));a.append(c);b.append((char)('a'+rank[c-'a']));}
                words[i]=a.toString();encoded[i]=b.toString();
            }
            boolean sorted=true;for(int i=1;i<words.length;i++)if(encoded[i-1].compareTo(encoded[i])>0)sorted=false;
            assertEquals(sorted,Lexicographical.isAlienSorted(words,new String(order)));
        }
    }

    @Test void concatenationIsNotNumericOrOrdinaryStringSorting() {
        assertEquals("210",Lexicographical.largestConcatenation(new int[]{10,2}));
        assertEquals("9534330",Lexicographical.largestConcatenation(new int[]{3,30,34,5,9}));
        assertEquals("12121",Lexicographical.largestConcatenation(new int[]{121,12}));
        assertEquals("121212",Lexicographical.largestConcatenation(new int[]{12,1212}));
        assertEquals("0",Lexicographical.largestConcatenation(new int[]{0,0,0}));
        assertEquals("",Lexicographical.largestConcatenation(new int[0]));
        int[] a={Integer.MAX_VALUE,1,0};int[] before=a.clone();
        assertEquals("214748364710",Lexicographical.largestConcatenation(a));assertArrayEquals(before,a);
        assertThrows(IllegalArgumentException.class,()->Lexicographical.largestConcatenation(new int[]{1,-1}));
        assertThrows(NullPointerException.class,()->Lexicographical.largestConcatenation(null));
    }

    private static String permutationBest(int[] a,int p) {
        if(p==a.length) {StringBuilder s=new StringBuilder();for(int n:a)s.append(n);return s.toString();}
        String best="";
        for(int i=p;i<a.length;i++) {
            int x=a[p];a[p]=a[i];a[i]=x;String candidate=permutationBest(a,p+1);
            if(candidate.compareTo(best)>0)best=candidate;
            x=a[p];a[p]=a[i];a[i]=x;
        }
        return best;
    }
    @Test void concatenationMatchesExhaustivePermutationOracle() {
        int[] choices={0,1,10,12,121};
        for(int length=1;length<=5;length++) {
            int count=(int)Math.pow(choices.length,length);
            for(int code=0;code<count;code++) {
                int[] a=new int[length];int n=code;for(int j=0;j<length;j++){a[j]=choices[n%5];n/=5;}
                String expected=permutationBest(a.clone(),0);
                if(expected.chars().allMatch(c->c=='0'))expected="0";
                assertEquals(expected,Lexicographical.largestConcatenation(a),Arrays.toString(a));
            }
        }
    }

    private static String subsequenceBest(String value) {
        int required=0;for(int i=0;i<value.length();i++)required|=1<<(value.charAt(i)-'a');
        String best=null;
        for(int mask=0;mask<(1<<value.length());mask++) {
            int seen=0;boolean duplicate=false;StringBuilder s=new StringBuilder();
            for(int i=0;i<value.length();i++)if((mask&(1<<i))!=0){int bit=1<<(value.charAt(i)-'a');if((seen&bit)!=0){duplicate=true;break;}seen|=bit;s.append(value.charAt(i));}
            if(!duplicate&&seen==required&&(best==null||s.toString().compareTo(best)<0))best=s.toString();
        }
        return best;
    }
    @Test void greedyMatchesEverySubsequenceOfEveryTernaryStringThroughEight() {
        for(int length=0;length<=8;length++) {
            int count=(int)Math.pow(3,length);
            for(int code=0;code<count;code++) {
                StringBuilder s=new StringBuilder();int n=code;
                for(int i=0;i<length;i++){s.append((char)('a'+n%3));n/=3;}
                assertEquals(subsequenceBest(s.toString()),Lexicographical.smallestDistinctSubsequence(s.toString()));
            }
        }
    }
    @Test void greedyKeepsUnavailableLettersAndHandlesLongInputs() {
        assertEquals("acdb",Lexicographical.smallestDistinctSubsequence("cbacdcbc"));
        assertEquals("abc",Lexicographical.smallestDistinctSubsequence("bcabc"));
        assertEquals("bac",Lexicographical.smallestDistinctSubsequence("bbcaac"));
        assertEquals("a",Lexicographical.smallestDistinctSubsequence("a".repeat(10000)));
        assertEquals(ALPHABET,Lexicographical.smallestDistinctSubsequence(ALPHABET.repeat(384)));
        assertThrows(IllegalArgumentException.class,()->Lexicographical.smallestDistinctSubsequence("aA"));
        assertThrows(NullPointerException.class,()->Lexicographical.smallestDistinctSubsequence(null));
    }
}
