package atlas.strings;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class MinimumWindowsTest {
    // Independent oracle: candidate lengths first, repeated direct character scans, no maps.
    private static Optional<MinimumWindows.Range> oracle(String source, String target) {
        if (target.isEmpty()) return Optional.of(new MinimumWindows.Range(0, 0));
        for (int size = 1; size <= source.length(); size++) {
            for (int left = 0; left + size <= source.length(); left++) {
                boolean valid = true;
                for (char c : target.toCharArray()) {
                    int needed = 0, present = 0;
                    for (int i = 0; i < target.length(); i++) if (target.charAt(i) == c) needed++;
                    for (int i = left; i < left + size; i++) if (source.charAt(i) == c) present++;
                    if (present < needed) { valid = false; break; }
                }
                if (valid) return Optional.of(new MinimumWindows.Range(left, left + size));
            }
        }
        return Optional.empty();
    }
    private static List<String> words(int maximum) {
        List<String> all = new ArrayList<>(); all.add("");
        List<String> layer = List.of("");
        for (int n = 1; n <= maximum; n++) {
            List<String> next = new ArrayList<>();
            for (String prefix : layer) for (char c : new char[]{'a','b','c'}) next.add(prefix + c);
            all.addAll(next); layer = next;
        }
        return all;
    }
    @Test void officialAndMultiplicityExamples() {
        assertEquals("BANC", MinimumWindows.minimumSubstring("ADOBECODEBANC", "ABC"));
        assertEquals("a", MinimumWindows.minimumSubstring("a", "a"));
        assertEquals("", MinimumWindows.minimumSubstring("a", "aa"));
        assertEquals("AABBC", MinimumWindows.minimumSubstring("AAABBC", "AABC"));
        assertEquals(new MinimumWindows.Range(0,2), MinimumWindows.byDeficitMap("abxba", "ab").orElseThrow());
        assertEquals("AB", MinimumWindows.minimumSubstring("aaAB", "AB"));
    }
    @Test void exhaustiveSmallInputsMatchIndependentOracle() {
        for (String source : words(4)) for (String target : words(3)) {
            var expected = oracle(source, target);
            assertEquals(expected, MinimumWindows.byDeficitMap(source, target), source + "/" + target);
            assertEquals(expected, MinimumWindows.byRestarting(source, target), source + "/" + target);
        }
    }
    @Test void seededMixedUtf16InputsMatchOracle() {
        Random random = new Random(52076);
        char[] alphabet = {'a','A','b','\u0000','\u03bb','\ud83d','\ude00','\ud83e'};
        for (int trial = 0; trial < 800; trial++) {
            StringBuilder s = new StringBuilder(), t = new StringBuilder();
            int n = random.nextInt(10), m = random.nextInt(5);
            for (int i = 0; i < n; i++) s.append(alphabet[random.nextInt(alphabet.length)]);
            for (int i = 0; i < m; i++) t.append(alphabet[random.nextInt(alphabet.length)]);
            var expected = oracle(s.toString(), t.toString());
            assertEquals(expected, MinimumWindows.byDeficitMap(s.toString(), t.toString()));
            assertEquals(expected, MinimumWindows.byRestarting(s.toString(), t.toString()));
        }
    }
    @Test void emptyMissingAndNullContracts() {
        assertEquals(Optional.of(new MinimumWindows.Range(0,0)), MinimumWindows.byDeficitMap("abc", ""));
        assertEquals(Optional.of(new MinimumWindows.Range(0,0)), MinimumWindows.byRestarting("", ""));
        assertTrue(MinimumWindows.byDeficitMap("", "a").isEmpty());
        assertTrue(MinimumWindows.byDeficitMap("aaaa", "b").isEmpty());
        assertThrows(NullPointerException.class, () -> MinimumWindows.byDeficitMap(null,""));
        assertThrows(NullPointerException.class, () -> MinimumWindows.byRestarting("",null));
        assertThrows(NullPointerException.class, () -> MinimumWindows.covers(null,""));
        assertThrows(NullPointerException.class, () -> MinimumWindows.covers("",null));
        assertThrows(IllegalArgumentException.class, () -> new MinimumWindows.Range(-1,0));
        assertThrows(IllegalArgumentException.class, () -> new MinimumWindows.Range(2,1));
    }
    @Test void codeUnitsAreNotCodePointsOrGraphemes() {
        String source = "\ud83dX\ude00";
        assertEquals(source, MinimumWindows.minimumSubstring(source, "\ud83d\ude00"));
        // The target surrogate units exist separately, but the source has no such emoji code point.
        assertFalse(source.codePoints().anyMatch(p -> p == 0x1f600));
        assertEquals(new MinimumWindows.Range(0,1), MinimumWindows.byDeficitMap("\ud83d\ude00", "\ud83d").orElseThrow());
        assertTrue(MinimumWindows.byDeficitMap("e\u0301", "\u00e9").isEmpty());
    }
    @Test void linearMethodHandlesLargeSurplusAndMissingCases() {
        String source = "a".repeat(99999) + "b";
        assertEquals(new MinimumWindows.Range(99998,100000), MinimumWindows.byDeficitMap(source,"ab").orElseThrow());
        assertEquals(source, MinimumWindows.minimumSubstring(source, source));
        assertTrue(MinimumWindows.byDeficitMap("a".repeat(100000),"ab").isEmpty());
        assertEquals("A".repeat(100000), MinimumWindows.minimumSubstring("A".repeat(100000),"A".repeat(100000)));
    }
    @Test void multisetCoverIgnoresOrderButNotCopies() {
        assertTrue(MinimumWindows.covers("aab","aa"));
        assertFalse(MinimumWindows.covers("ab","aa"));
        assertTrue(MinimumWindows.covers("ba","ab"));
        assertTrue(MinimumWindows.covers("",""));
        assertFalse(MinimumWindows.covers("","x"));
    }
}
