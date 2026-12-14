package atlas.palindromes;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class OppositeEndComparisonTest {
    @Test
    void lessonExamples() {
        assertTrue(OppositeEndComparison.isPalindrome("abcba"));
        assertTrue(OppositeEndComparison.isPalindrome("abba"));
        assertFalse(OppositeEndComparison.isPalindrome("abca"));
        assertTrue(OppositeEndComparison.isPalindrome(""));
        assertTrue(OppositeEndComparison.isPalindrome("x"));
        assertTrue(OppositeEndComparison.isPalindrome(new int[] {1, 2, 3, 2, 1}));
        assertFalse(OppositeEndComparison.isPalindrome(new int[] {1, 2, 3, 4}));
        assertTrue(OppositeEndComparison.isPalindromeIgnoringOthers("A man, a plan, a canal: Panama"));
        assertFalse(OppositeEndComparison.isPalindromeIgnoringOthers("race a car"));
        assertTrue(OppositeEndComparison.isPalindromeIgnoringOthers(" ,. "));
        assertEquals("mismatch 1 2", OppositeEndComparison.firstMismatch("abca"));
        assertEquals("mismatch 1 3", OppositeEndComparison.firstMismatch("abcxa"));
        assertEquals("none", OppositeEndComparison.firstMismatch("abcba"));
    }

    @Test
    void badInputsAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> OppositeEndComparison.isPalindrome("x".repeat(OppositeEndComparison.MAX_LENGTH + 1)));
        assertThrows(IllegalArgumentException.class, () -> OppositeEndComparison.isPalindrome(new int[OppositeEndComparison.MAX_LENGTH + 1]));
        assertThrows(IllegalArgumentException.class, () -> OppositeEndComparison.isPalindromeIgnoringOthers("x".repeat(OppositeEndComparison.MAX_LENGTH + 1)));
        assertThrows(IllegalArgumentException.class, () -> OppositeEndComparison.firstMismatch("x".repeat(OppositeEndComparison.MAX_LENGTH + 1)));
        assertThrows(IllegalArgumentException.class, () -> OppositeEndComparison.compareTrace("x".repeat(OppositeEndComparison.MAX_LENGTH + 1)));
        assertThrows(IllegalArgumentException.class, () -> OppositeEndComparison.callCount(-1));
        assertThrows(IllegalArgumentException.class, () -> OppositeEndComparison.callCount(OppositeEndComparison.MAX_LENGTH + 1));
    }

    @Test
    void matchesThreeOraclesOnRandomTextsAndAtTheLimit() {
        Random r = new Random(1044);
        for (int rep = 0; rep < 4000; rep++) {
            int n = r.nextInt(14);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) sb.append((char) ('a' + r.nextInt(2)));
            String s = sb.toString();
            if (r.nextBoolean()) s = s + new StringBuilder(s).reverse();
            if (r.nextInt(4) == 0 && s.length() > 1) s = s.substring(0, s.length() - 1);
            assertEquals(OppositeEndOracle.byReverse(s), OppositeEndComparison.isPalindrome(s), s);
            assertEquals(OppositeEndOracle.byLoop(s), OppositeEndComparison.isPalindrome(s), s);
            assertEquals(OppositeEndOracle.byFilter(s), OppositeEndComparison.isPalindromeIgnoringOthers(s), s);
        }
        String half = "ab".repeat(500);
        String big = half + new StringBuilder(half).reverse();
        assertEquals(OppositeEndComparison.MAX_LENGTH, big.length());
        assertTrue(OppositeEndComparison.isPalindrome(big));
        assertTrue(OppositeEndComparison.isPalindromeIgnoringOthers("-".repeat(OppositeEndComparison.MAX_LENGTH)));
        assertEquals(OppositeEndComparison.MAX_LENGTH / 2, OppositeEndComparison.compareTrace(big).size());
        assertEquals(OppositeEndComparison.MAX_LENGTH / 2 + 1, OppositeEndComparison.callCount(OppositeEndComparison.MAX_LENGTH));
    }

    @Test
    void ignoringOthersMatchesTheFilterOracleOnMixedText() {
        String alphabet = "aA1 ,.bB";
        Random r = new Random(7);
        for (int rep = 0; rep < 3000; rep++) {
            int n = r.nextInt(16);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) sb.append(alphabet.charAt(r.nextInt(alphabet.length())));
            String s = sb.toString();
            assertEquals(OppositeEndOracle.byFilter(s), OppositeEndComparison.isPalindromeIgnoringOthers(s), "[" + s + "]");
        }
    }

    @Test
    void traceStopsAtTheFirstFailedComparison() {
        assertEquals(List.of("compare 0 4", "compare 1 3"), OppositeEndComparison.compareTrace("abcba"));
        assertEquals(List.of("compare 0 3", "compare 1 2"), OppositeEndComparison.compareTrace("abca"));
        assertEquals(List.of("compare 0 3"), OppositeEndComparison.compareTrace("abcd"));
        assertEquals(List.of(), OppositeEndComparison.compareTrace("x"));
        for (int n = 0; n <= 200; n++) {
            String s = "a".repeat(n);
            List<String> expected = new ArrayList<>();
            for (int i = 0; i < n / 2; i++) expected.add("compare " + i + " " + (n - 1 - i));
            assertEquals(expected, OppositeEndComparison.compareTrace(s));
            assertEquals(n / 2 + 1, OppositeEndComparison.callCount(n));
        }
    }
}
