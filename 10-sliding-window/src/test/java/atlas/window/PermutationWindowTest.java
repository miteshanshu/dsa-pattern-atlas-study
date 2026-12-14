package atlas.window;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class PermutationWindowTest {
    private static int literal(String pattern, String text) {
        char[] target = pattern.toCharArray();
        Arrays.sort(target);
        for (int left = 0; left + pattern.length() <= text.length(); left++) {
            char[] candidate = text.substring(left, left + pattern.length()).toCharArray();
            Arrays.sort(candidate);
            if (Arrays.equals(target, candidate)) return left;
        }
        return -1;
    }
    @Test void witnessesAndMultiplicity() {
        assertEquals(2, PermutationWindow.firstStart("aab", "caaabac"));
        assertFalse(PermutationWindow.contains("aab", "abbbc"));
        assertEquals(0, PermutationWindow.firstStart("aaa", "aaaaa"));
        assertEquals(1, PermutationWindow.firstStart("a", "za"));
        assertEquals(-1, PermutationWindow.firstStart("a", ""));
        assertEquals(-1, PermutationWindow.firstStart("abc", "ab"));
        assertFalse(PermutationWindow.contains("ab", "acxb"));
        assertFalse(PermutationWindow.contains("ad", "bc"));
        assertFalse(PermutationWindow.contains("aa", "bb"));
    }
    @Test void validatesWholeInputsBeforeAnyAnswer() {
        for (int method = 0; method < 3; method++) {
            final int m = method;
            assertThrows(IllegalArgumentException.class, () -> choose(m, "ab", "abZ"));
            assertThrows(IllegalArgumentException.class, () -> choose(m, "zZz", "a"));
            assertThrows(IllegalArgumentException.class, () -> choose(m, "", "abc"));
            assertThrows(IllegalArgumentException.class, () -> choose(m, "a", "\ud83d\ude00"));
            assertThrows(NullPointerException.class, () -> choose(m, null, "abc"));
            assertThrows(NullPointerException.class, () -> choose(m, "a", null));
        }
        assertThrows(IllegalArgumentException.class, () -> PermutationWindow.trace("a", "a!", 0));
        assertThrows(IllegalArgumentException.class, () -> PermutationWindow.trace("a", "a", -1));
        assertThrows(IllegalArgumentException.class, () -> PermutationWindow.trace("a", "a", 1001));
    }
    private static int choose(int m, String p, String s) {
        return m == 0 ? PermutationWindow.firstStart(p,s) : m == 1 ? PermutationWindow.comparedFirst(p,s) : PermutationWindow.sortedFirst(p,s);
    }
    @Test void settledTraceAndSameEnteringLeaving() {
        var trace = PermutationWindow.trace("aab", "caaabac", 10);
        assertEquals(List.of(false, false, true, true, false), trace.stream().map(PermutationWindow.WindowCheck::matches).toList());
        assertEquals(List.of(2, 2, 0, 0, 2), trace.stream().map(PermutationWindow.WindowCheck::unequalBins).toList());
        assertEquals(new PermutationWindow.WindowCheck(2, 5, 0, true), trace.get(2));
        assertThrows(UnsupportedOperationException.class, () -> trace.clear());
        assertEquals(2, PermutationWindow.trace("a", "aaaa", 2).size());
        assertTrue(PermutationWindow.trace("a", "a", 0).isEmpty());
        assertEquals(List.of(0, 0, 0), PermutationWindow.trace("ab", "abab", 10).stream().map(PermutationWindow.WindowCheck::unequalBins).toList());
    }
    @Test void independentRandomOracle() {
        Random random = new Random(106567L);
        for (int test = 0; test < 12000; test++) {
            String p = word(random, 1 + random.nextInt(8));
            String s = word(random, random.nextInt(24));
            int expected = literal(p, s);
            for (int m = 0; m < 3; m++) assertEquals(expected, choose(m, p, s), p + "/" + s);
            assertEquals(expected >= 0, PermutationWindow.contains(p, s));
        }
    }
    private static String word(Random r, int n) {
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < n; i++) b.append((char)('a' + r.nextInt(4)));
        return b.toString();
    }
    @Test void largeAndFinalWindow() {
        assertEquals(199998, PermutationWindow.firstStart("ab", "c".repeat(199998) + "ba"));
        assertFalse(PermutationWindow.contains("ab", "a".repeat(200000)));
        assertEquals(1000, PermutationWindow.trace("a", "a".repeat(200000), 1000).size());
    }
}
