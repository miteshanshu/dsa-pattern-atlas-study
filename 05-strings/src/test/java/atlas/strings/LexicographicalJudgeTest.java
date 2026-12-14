package atlas.strings;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class LexicographicalJudgeTest {
    private static final String ORDER="abcdefghijklmnopqrstuvwxyz";
    @Test void officialExamplesAndMaximumBoundaries() {
        assertEquals("210",LexicographicalJudge.largestNumber(new int[]{10,2}));
        assertEquals("9534330",LexicographicalJudge.largestNumber(new int[]{3,30,34,5,9}));
        assertEquals("1000000000",LexicographicalJudge.largestNumber(new int[]{1000000000}));
        assertEquals("0",LexicographicalJudge.largestNumber(new int[100]));
        assertEquals("a",LexicographicalJudge.removeDuplicateLetters("a".repeat(10000)));
        assertEquals("abc",LexicographicalJudge.removeDuplicateLetters("bcabc"));
        assertEquals("acdb",LexicographicalJudge.removeDuplicateLetters("cbacdcbc"));
        String[] words=new String[100];java.util.Arrays.fill(words,"z".repeat(20));
        assertTrue(LexicographicalJudge.isAlienSorted(words,ORDER));
    }
    @Test void stricterContractsRejectWithoutMutating() {
        for(int[] a:new int[][]{new int[0],new int[101],{Integer.MAX_VALUE},{-1}}){int[] before=a.clone();assertThrows(IllegalArgumentException.class,()->LexicographicalJudge.largestNumber(a));assertArrayEquals(before,a);}
        for(String s:new String[]{"","a".repeat(10001),"aA","é"})assertThrows(IllegalArgumentException.class,()->LexicographicalJudge.removeDuplicateLetters(s));
        for(String[] a:new String[][]{new String[0],new String[101],{""},{"a".repeat(21)},{"!"}})assertThrows(IllegalArgumentException.class,()->LexicographicalJudge.isAlienSorted(a,ORDER));
        assertThrows(NullPointerException.class,()->LexicographicalJudge.largestNumber(null));
        assertThrows(NullPointerException.class,()->LexicographicalJudge.removeDuplicateLetters(null));
        assertThrows(NullPointerException.class,()->LexicographicalJudge.isAlienSorted(null,ORDER));
    }
}
