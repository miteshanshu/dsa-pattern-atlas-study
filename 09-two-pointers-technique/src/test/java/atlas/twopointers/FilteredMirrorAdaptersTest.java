package atlas.twopointers;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import atlas.twopointers.adapters.mirrors.FirstPalindrome2108;
import atlas.twopointers.adapters.mirrors.SplicePalindrome1616;
import java.util.Random;

class FilteredMirrorAdaptersTest {
    private boolean exact(String s) {
        for (int i = 0; i < s.length() / 2; i++) if (s.charAt(i) != s.charAt(s.length() - 1 - i)) return false;
        return true;
    }
    @Test void firstWordOfficialExamplesAndNoMutation() {
        var q = new FirstPalindrome2108();
        assertEquals("ada", q.firstPalindrome(new String[]{"abc", "car", "ada", "racecar", "cool"}));
        assertEquals("racecar", q.firstPalindrome(new String[]{"notapalindrome", "racecar"}));
        assertEquals("", q.firstPalindrome(new String[]{"def", "ghi"}));
        String a = new String("aba"), b = new String("aa");String[] words = {"abc", a, b};
        assertSame(a, q.firstPalindrome(words));assertArrayEquals(new String[]{"abc", a, b}, words);
    }
    @Test void firstWordRandomOracle() {
        var q = new FirstPalindrome2108();Random r = new Random(2108);
        for (int t = 0; t < 5000; t++) {
            String[] words = new String[1 + r.nextInt(10)];String expected = "";
            for (int i = 0; i < words.length; i++) {
                char[] c = new char[1 + r.nextInt(20)];for (int j = 0; j < c.length; j++) c[j] = (char) ('a' + r.nextInt(4));
                words[i] = new String(c);if (expected.isEmpty() && exact(words[i])) expected = words[i];
            }
            String[] before = words.clone();assertEquals(expected, q.firstPalindrome(words));assertArrayEquals(before, words);
        }
    }
    @Test void spliceOfficialExamplesAndBothOrientations() {
        var q = new SplicePalindrome1616();
        assertTrue(q.checkPalindromeFormation("x", "y"));assertFalse(q.checkPalindromeFormation("xbdef", "xecab"));
        assertTrue(q.checkPalindromeFormation("ulacfd", "jizalu"));assertTrue(q.checkPalindromeFormation("jizalu", "ulacfd"));
    }
    @Test void spliceRandomExactJoinOracle() {
        var q = new SplicePalindrome1616();Random r = new Random(9009);
        for (int t = 0; t < 5000; t++) {
            int n = 1 + r.nextInt(30);char[] x = new char[n], y = new char[n];
            for (int i = 0; i < n; i++) { x[i] = (char) ('a' + r.nextInt(3));y[i] = (char) ('a' + r.nextInt(3)); }
            String a = new String(x), b = new String(y);boolean expected = false;
            for (int cut = 0; cut <= n; cut++) expected |= exact(a.substring(0, cut) + b.substring(cut)) || exact(b.substring(0, cut) + a.substring(cut));
            assertEquals(expected, q.checkPalindromeFormation(a, b));
        }
        assertTrue(q.checkPalindromeFormation("a".repeat(100000), "b".repeat(100000)));
    }
}
