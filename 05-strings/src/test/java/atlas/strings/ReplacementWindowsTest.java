package atlas.strings;

import org.junit.jupiter.api.Test;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class ReplacementWindowsTest {
    private static void agree(String text, int k) {
        var expected = ReplacementWindows.byTargetEnumeration(text, k);
        var actual = ReplacementWindows.exactRange(text, k);
        assertEquals(expected, actual, () -> text + ":" + k);
        assertEquals(expected.length(), ReplacementWindows.historicalLength(text, k));
        int[] counts = new int[26];
        int max = 0;
        for (int i = actual.start(); i < actual.end(); i++)
            max = Math.max(max, ++counts[text.charAt(i) - 'A']);
        assertTrue(actual.length() - max <= k);
    }

    @Test void officialExamples() {
        assertEquals(4, new ReplacementWindowJudge().characterReplacement("ABAB", 2));
        assertEquals(4, new ReplacementWindowJudge().characterReplacement("AABABBA", 1));
        agree("ABAB", 2); agree("AABABBA", 1);
    }

    @Test void boundariesAndTies() {
        for (String s : new String[]{"", "A", "AAAA", "ABAB", "ABAA", "ABCABC", "ZAZZ"})
            for (int k = 0; k <= s.length() + 2; k++) agree(s, k);
        assertEquals(new ReplacementWindows.Range(0, 4), ReplacementWindows.exactRange("AABABBA", 1));
        assertEquals(new ReplacementWindows.Range(2, 4), ReplacementWindows.exactRange("ABAA", 0));
    }

    @Test void exhaustiveTernaryStringsAndBudgets() {
        int count = 0;
        for (int n = 0, power = 1; n <= 7; n++, power *= 3) {
            for (int mask = 0; mask < power; mask++) {
                char[] a = new char[n]; int value = mask;
                for (int i = 0; i < n; i++) { a[i] = (char) ('A' + value % 3); value /= 3; }
                for (int k = 0; k <= n + 1; k++) agree(new String(a), k);
                count++;
            }
        }
        assertEquals(3280, count);
    }

    @Test void randomFullAlphabet() {
        Random random = new Random(4240511);
        for (int trial = 0; trial < 1200; trial++) {
            char[] a = new char[random.nextInt(25)];
            for (int i = 0; i < a.length; i++) a[i] = (char) ('A' + random.nextInt(26));
            agree(new String(a), random.nextInt(a.length + 3));
        }
    }

    @Test void validatesTheWholeInputBeforeAnyShortcut() {
        for (String bad : new String[]{"a", "A!", "A Z", "A\u0000", "A\ud800", "Aé"}) {
            assertThrows(IllegalArgumentException.class, () -> ReplacementWindows.exactRange(bad, Integer.MAX_VALUE));
            assertThrows(IllegalArgumentException.class, () -> ReplacementWindows.historicalLength(bad, Integer.MAX_VALUE));
            assertThrows(IllegalArgumentException.class, () -> ReplacementWindows.byTargetEnumeration(bad, Integer.MAX_VALUE));
        }
    }

    @Test void nullAndNegativeBudget() {
        assertThrows(NullPointerException.class, () -> ReplacementWindows.exactRange(null, 0));
        assertThrows(NullPointerException.class, () -> ReplacementWindows.historicalLength(null, 0));
        assertThrows(NullPointerException.class, () -> ReplacementWindows.byTargetEnumeration(null, 0));
        assertThrows(IllegalArgumentException.class, () -> ReplacementWindows.exactRange("", -1));
        assertThrows(IllegalArgumentException.class, () -> ReplacementWindows.historicalLength("A", -1));
        assertThrows(IllegalArgumentException.class, () -> ReplacementWindows.byTargetEnumeration("A", -1));
    }

    @Test void largeAndMaximumBudget() {
        String equal = "A".repeat(100000), alternating = "AB".repeat(50000);
        assertEquals(100000, ReplacementWindows.historicalLength(equal, 0));
        assertEquals(100000, ReplacementWindows.exactRange(equal, 0).length());
        assertEquals(3, ReplacementWindows.historicalLength(alternating, 1));
        assertEquals(3, ReplacementWindows.exactRange(alternating, 1).length());
        assertEquals(100000, ReplacementWindows.historicalLength(alternating, Integer.MAX_VALUE));
        assertEquals(new ReplacementWindows.Range(0, 100000), ReplacementWindows.exactRange(alternating, Integer.MAX_VALUE));
    }

    @Test void historicalBoundDoesNotNeedAValidFinalWindow() {
        agree("AABABBA", 1); agree("AAAAABCDE", 1); agree("ABBBACCCD", 1);
        String text = "AABABBA";
        assertEquals("AABABBA", text);
        assertEquals(4, ReplacementWindows.historicalLength(text, 1));
    }
}
