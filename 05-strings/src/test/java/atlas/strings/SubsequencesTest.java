package atlas.strings;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class SubsequencesTest {
    private static List<String> binaryWords(int max) {
        List<String> words = new ArrayList<>();
        for (int n = 0; n <= max; n++) for (int mask = 0; mask < (1 << n); mask++) {
            StringBuilder word = new StringBuilder();
            for (int i = 0; i < n; i++) word.append(((mask >>> i) & 1) == 0 ? 'a' : 'b');
            words.add(word.toString());
        }
        return words;
    }
    // Deliberately enumerate keep/delete masks, not a second greedy scan.
    private static boolean enumerate(String candidate, String text) {
        for (int mask = 0; mask < (1 << text.length()); mask++) {
            StringBuilder kept = new StringBuilder();
            for (int i = 0; i < text.length(); i++) if ((mask & (1 << i)) != 0) kept.append(text.charAt(i));
            if (kept.toString().equals(candidate)) return true;
        }
        return false;
    }
    private static boolean tableOracle(String candidate, String text) {
        boolean[][] can = new boolean[candidate.length() + 1][text.length() + 1];
        Arrays.fill(can[0], true);
        for (int i = 1; i <= candidate.length(); i++) for (int j = 1; j <= text.length(); j++) {
            can[i][j] = can[i][j - 1] || (candidate.charAt(i - 1) == text.charAt(j - 1) && can[i - 1][j - 1]);
        }
        return can[candidate.length()][text.length()];
    }
    @Test void allBinaryPairsAgreeWithDeletionEnumeration() {
        List<String> candidates = binaryWords(4), texts = binaryWords(7);
        for (String text : texts) {
            Subsequences.Index index = new Subsequences.Index(text);
            for (String candidate : candidates) {
                boolean expected = enumerate(candidate, text);
                assertEquals(expected, Subsequences.isSubsequence(candidate, text));
                assertEquals(expected, index.contains(candidate));
                int[] witness = Subsequences.embedding(candidate, text);
                assertEquals(expected, witness != null);
                if (witness != null) {
                    assertEquals(candidate.length(), witness.length);
                    for (int i = 0; i < witness.length; i++) {
                        assertEquals(candidate.charAt(i), text.charAt(witness[i]));
                        if (i > 0) assertTrue(witness[i - 1] < witness[i]);
                    }
                }
            }
        }
    }
    @Test void greedyWitnessIsCoordinatewiseEarliest() {
        assertArrayEquals(new int[]{0, 1, 3}, Subsequences.embedding("aab", "aaababb"));
        assertArrayEquals(new int[]{0, 2, 4}, Subsequences.embedding("ace", "abcde"));
        assertNull(Subsequences.embedding("aec", "abcde"));
    }
    @Test void emptyAndRepeatedCharactersUseDistinctPositions() {
        assertTrue(Subsequences.isSubsequence("", ""));
        assertTrue(Subsequences.isSubsequence("", "abc"));
        assertFalse(Subsequences.isSubsequence("a", ""));
        assertFalse(Subsequences.isSubsequence("aa", "a"));
        assertArrayEquals(new int[0], Subsequences.embedding("", ""));
        assertFalse(new Subsequences.Index("a").contains("aa"));
    }
    @Test void orderNotFrequencyOrContiguityControlsMatching() {
        assertTrue(Subsequences.isSubsequence("ace", "abcde"));
        assertFalse(Subsequences.isSubsequence("aec", "abcde"));
        assertFalse(Subsequences.isSubsequence("ba", "ab"));
    }
    @Test void arbitraryUtf16AgreesWithIndependentBooleanTable() {
        Random random = new Random(5132026);
        for (int trial = 0; trial < 1800; trial++) {
            char[] t = new char[random.nextInt(35)], s = new char[random.nextInt(18)];
            for (int i = 0; i < t.length; i++) t[i] = (char) random.nextInt(65536);
            for (int i = 0; i < s.length; i++) s[i] = t.length > 0 && random.nextBoolean() ? t[random.nextInt(t.length)] : (char) random.nextInt(65536);
            String text = new String(t), candidate = new String(s);
            boolean expected = tableOracle(candidate, text);
            assertEquals(expected, Subsequences.isSubsequence(candidate, text));
            assertEquals(expected, new Subsequences.Index(text).contains(candidate));
        }
    }
    @Test void codeUnitsAreNotUnicodeCodePoints() {
        String face = new String(Character.toChars(0x1f600));
        assertTrue(Subsequences.isSubsequence(String.valueOf(face.charAt(1)), face));
        assertTrue(new Subsequences.Index(face).contains(String.valueOf(face.charAt(0))));
        assertTrue(Subsequences.isSubsequence("\u0000", "x\u0000y"));
    }
    @Test void queryStateAndWitnessArraysAreIndependent() {
        Subsequences.Index index = new Subsequences.Index("aba");
        assertTrue(index.contains("aa"));assertFalse(index.contains("aaa"));assertTrue(index.contains("ba"));
        int[] witness = Subsequences.embedding("aa", "aba");witness[0] = 99;
        assertArrayEquals(new int[]{0, 2}, Subsequences.embedding("aa", "aba"));
    }
    @Test void nullArgumentsAreRejected() {
        assertThrows(NullPointerException.class, () -> Subsequences.isSubsequence(null, ""));
        assertThrows(NullPointerException.class, () -> Subsequences.isSubsequence("", null));
        assertThrows(NullPointerException.class, () -> Subsequences.embedding(null, ""));
        assertThrows(NullPointerException.class, () -> Subsequences.embedding("", null));
        assertThrows(NullPointerException.class, () -> new Subsequences.Index(null));
        assertThrows(NullPointerException.class, () -> new Subsequences.Index("").contains(null));
    }
    @Test void official392Examples() {
        SubsequenceJudge judge = new SubsequenceJudge();
        assertTrue(judge.isSubsequence("abc", "ahbgdc"));assertFalse(judge.isSubsequence("axc", "ahbgdc"));
    }
    @Test void waitingBucketsFreezeCurrentGeneration() {
        assertEquals(1, MatchingSubsequences.countLowercase("a", new String[]{"a", "aa", "aaa"}));
        assertEquals(2, MatchingSubsequences.countLowercase("aa", new String[]{"a", "aa", "aaa"}));
        assertEquals(3, MatchingSubsequences.countLowercase("aaa", new String[]{"a", "aa", "aaa"}));
    }
    @Test void duplicatesAndEmptyWordsCountByArrayOccurrence() {
        assertEquals(3, MatchingSubsequences.countLowercase("a", new String[]{"a", "aa", "", "a"}));
        assertEquals(2, MatchingSubsequences.countLowercase("", new String[]{"", "", "a"}));
        assertEquals(0, MatchingSubsequences.countLowercase("abc", new String[0]));
    }
    @Test void bucketBatchAgreesWithDeletionEnumeration() {
        List<String> candidates = binaryWords(5);String[] words = candidates.toArray(String[]::new);
        for (String text : binaryWords(7)) {
            int expected = 0;for (String candidate : words) if (enumerate(candidate, text)) expected++;
            assertEquals(expected, MatchingSubsequences.countLowercase(text, words));
        }
    }
    @Test void lowercaseContractIsCheckedBeforeReturning() {
        assertThrows(IllegalArgumentException.class, () -> MatchingSubsequences.countLowercase("A", new String[0]));
        assertThrows(IllegalArgumentException.class, () -> MatchingSubsequences.countLowercase("abc", new String[]{"dA"}));
        assertThrows(NullPointerException.class, () -> MatchingSubsequences.countLowercase(null, new String[0]));
        assertThrows(NullPointerException.class, () -> MatchingSubsequences.countLowercase("", null));
        assertThrows(NullPointerException.class, () -> MatchingSubsequences.countLowercase("", new String[]{null}));
    }
    @Test void official792ExamplesAndInputsStayUnchanged() {
        SubsequenceJudge judge = new SubsequenceJudge();String[] words = {"a", "bb", "acd", "ace"}, copy = words.clone();
        assertEquals(3, judge.numMatchingSubseq("abcde", words));assertArrayEquals(copy, words);
        assertEquals(2, judge.numMatchingSubseq("dsahjpjauf", new String[]{"ahjpjau", "ja", "ahbwzgqnuk", "tnmlanowax"}));
    }
    @Test void longTextAndManyCandidatesAvoidRepeatedFullScans() {
        String text = "a".repeat(50000);String[] words = new String[5000];Arrays.fill(words, "a".repeat(50));
        assertEquals(5000, MatchingSubsequences.countLowercase(text, words));
        Subsequences.Index index = new Subsequences.Index(text);assertTrue(index.contains("a".repeat(50000)));assertFalse(index.contains("a".repeat(50001)));
    }
}
