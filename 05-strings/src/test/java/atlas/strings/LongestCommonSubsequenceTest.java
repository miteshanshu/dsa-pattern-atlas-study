package atlas.strings;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import org.junit.jupiter.api.Test;

class LongestCommonSubsequenceTest {
    private static Set<String> subsequences(String text) {
        Set<String> result = new HashSet<>();
        for (int mask = 0; mask < (1 << text.length()); mask++) {
            StringBuilder word = new StringBuilder();
            for (int i = 0; i < text.length(); i++) if ((mask & (1 << i)) != 0) word.append(text.charAt(i));
            result.add(word.toString());
        }
        return result;
    }

    private static int oracle(String first, String second) {
        Set<String> inFirst = subsequences(first);
        int best = 0;
        for (String candidate : subsequences(second)) if (inFirst.contains(candidate)) best = Math.max(best, candidate.length());
        return best;
    }

    private static boolean isSubsequence(String candidate, String text) {
        int at = 0;
        for (int i = 0; i < text.length() && at < candidate.length(); i++) if (candidate.charAt(at) == text.charAt(i)) at++;
        return at == candidate.length();
    }

    private static void check(String a, String b, int expected) {
        assertEquals(expected, LongestCommonSubsequence.length(a, b));
        assertEquals(expected, LongestCommonSubsequence.memoizedLength(a, b));
        assertEquals(expected, LongestCommonSubsequence.prefixTable(a, b)[a.length()][b.length()]);
        String witness = LongestCommonSubsequence.oneSequence(a, b);
        assertEquals(expected, witness.length());
        assertTrue(isSubsequence(witness, a));
        assertTrue(isSubsequence(witness, b));
        assertEquals((long) a.length() + b.length() - 2L * expected, LongestCommonSubsequence.minimumDeletions(a, b));
    }

    @Test void officialLcsExamples() {
        check("abcde", "ace", 3); check("abc", "abc", 3); check("abc", "def", 0);
    }
    @Test void officialDeletionExamples() {
        assertEquals(2, new LcsJudge().minDistance("sea", "eat"));
        assertEquals(4, new LcsJudge().minDistance("leetcode", "etco"));
    }
    @Test void emptyAndSingletonInputs() {
        check("", "", 0); check("", "abc", 0); check("abc", "", 0);
        check("a", "a", 1); check("a", "b", 0);
    }
    @Test void repeatedUnitsCannotReuseOnePosition() {
        check("aaaa", "a", 1); check("a", "aaaa", 1); check("aaba", "abaa", 3);
    }
    @Test void orderDiffersFromFrequencyAndContiguity() {
        check("abc", "cba", 1); check("abcde", "ace", 3); check("ab", "ba", 1);
    }
    @Test void reconstructionTiePolicyIsDeterministicNotLexical() {
        assertEquals("b", LongestCommonSubsequence.oneSequence("ba", "ab"));
        assertEquals("a", LongestCommonSubsequence.oneSequence("ab", "ba"));
    }
    @Test void diagonalMustSurviveOneRowOverwrite() {
        check("aa", "a", 1); check("a", "aa", 1); check("abac", "baca", 3);
    }
    @Test void exhaustiveBinaryPairsThroughLengthSix() {
        List<String> words = new ArrayList<>();
        for (int n = 0; n <= 6; n++) for (int mask = 0; mask < (1 << n); mask++) {
            StringBuilder word = new StringBuilder();
            for (int i = 0; i < n; i++) word.append(((mask >>> i) & 1) == 0 ? 'a' : 'b');
            words.add(word.toString());
        }
        for (String a : words) for (String b : words) check(a, b, oracle(a, b));
    }
    @Test void randomUtf16PairsAgainstDeletionSets() {
        Random random = new Random(1143583);
        char[] units = {'a', 'b', '\u0000', '\uD83D', '\uDE00', '\uFFFF'};
        for (int trial = 0; trial < 700; trial++) {
            StringBuilder a = new StringBuilder(), b = new StringBuilder();
            for (int i = random.nextInt(9); i > 0; i--) a.append(units[random.nextInt(units.length)]);
            for (int i = random.nextInt(9); i > 0; i--) b.append(units[random.nextInt(units.length)]);
            check(a.toString(), b.toString(), oracle(a.toString(), b.toString()));
        }
    }
    @Test void tableBoundaryAndMonotonicity() {
        int[][] dp = LongestCommonSubsequence.prefixTable("banana", "atana");
        for (int i = 0; i < dp.length; i++) for (int j = 0; j < dp[i].length; j++) {
            assertTrue(dp[i][j] >= 0 && dp[i][j] <= Math.min(i, j));
            if (i > 0) assertTrue(dp[i][j] >= dp[i - 1][j] && dp[i][j] <= dp[i - 1][j] + 1);
            if (j > 0) assertTrue(dp[i][j] >= dp[i][j - 1] && dp[i][j] <= dp[i][j - 1] + 1);
        }
    }
    @Test void returnedTableDoesNotAliasAnotherCall() {
        int[][] table = LongestCommonSubsequence.prefixTable("abc", "abc");
        table[3][3] = -100;
        check("abc", "abc", 3);
    }
    @Test void nullsRejectedEvenWhenOtherStringIsEmpty() {
        assertThrows(NullPointerException.class, () -> LongestCommonSubsequence.length(null, ""));
        assertThrows(NullPointerException.class, () -> LongestCommonSubsequence.length("", null));
        assertThrows(NullPointerException.class, () -> LongestCommonSubsequence.prefixTable(null, ""));
        assertThrows(NullPointerException.class, () -> LongestCommonSubsequence.prefixTable("", null));
        assertThrows(NullPointerException.class, () -> LongestCommonSubsequence.memoizedLength(null, ""));
        assertThrows(NullPointerException.class, () -> LongestCommonSubsequence.memoizedLength("", null));
        assertThrows(NullPointerException.class, () -> LongestCommonSubsequence.oneSequence(null, ""));
        assertThrows(NullPointerException.class, () -> LongestCommonSubsequence.oneSequence("", null));
        assertThrows(NullPointerException.class, () -> LongestCommonSubsequence.minimumDeletions(null, ""));
        assertThrows(NullPointerException.class, () -> LongestCommonSubsequence.minimumDeletions("", null));
    }
    @Test void codeUnitsNotNormalizationOrCodePoints() {
        check("\uD83D\uDE00", "\uD83D", 1);
        check("é", "e\u0301", 0); check("A", "a", 0);
    }
    @Test void officialScaleIterativeMethods() {
        assertEquals(1000, LongestCommonSubsequence.length("a".repeat(1000), "a".repeat(1000)));
        assertEquals(0, LongestCommonSubsequence.length("a".repeat(1000), "b".repeat(1000)));
        assertEquals("ab".repeat(500), LongestCommonSubsequence.oneSequence("ab".repeat(500), "ab".repeat(500)));
        assertEquals(1000, LongestCommonSubsequence.minimumDeletions("a".repeat(500), "b".repeat(500)));
    }
    @Test void highlyUnequalLengthsAndWrapper() {
        assertEquals(1, LongestCommonSubsequence.length("b".repeat(10000) + "a", "a"));
        assertEquals(1, LongestCommonSubsequence.length("a", "b".repeat(10000) + "a"));
        assertEquals(3, new LcsJudge().longestCommonSubsequence("abcde", "ace"));
    }
}
