package atlas.strings;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class StringSegmentationTest {
    // Enumerate every partition, with unmatched singleton pieces counted separately.
    private static int oracle(String s, List<String> dictionary) {
        if (s.isEmpty()) return 0;
        int best = s.length();
        for (int mask = 0; mask < (1 << (s.length() - 1)); mask++) {
            int from = 0, cost = 0;
            for (int to = 1; to <= s.length(); to++) {
                if (to == s.length() || (mask & (1 << (to - 1))) != 0) {
                    String piece = s.substring(from, to);
                    if (!dictionary.contains(piece)) cost += piece.length();
                    from = to;
                }
            }
            best = Math.min(best, cost);
        }
        return best;
    }

    private static void check(String s, List<String> words) {
        int expected = oracle(s, words);
        assertEquals(expected == 0, StringSegmentation.canBreakWords(s, words));
        assertEquals(expected == 0, StringSegmentation.canBreakTrie(s, words));
        assertEquals(expected == 0, StringSegmentation.canBreakBrute(s, words));
        assertEquals(expected, StringSegmentation.minExtraChars(s, words));
        var split = StringSegmentation.splitTrie(s, words);
        assertEquals(expected == 0, split.possible());
        if (split.possible()) {
            assertEquals(s, String.join("", split.words()));
            assertTrue(split.words().stream().allMatch(words::contains));
        } else assertTrue(split.words().isEmpty());
    }

    @Test void examplesAndGreedyTraps() {
        check("leetcode", List.of("leet", "code"));
        check("applepenapple", List.of("apple", "pen"));
        check("catsandog", List.of("cats", "dog", "sand", "and", "cat"));
        check("abcd", List.of("abc", "ab", "cd"));
        check("abcd", List.of("a", "ab", "cd"));
        check("leetscode", List.of("leet", "code", "leetcode"));
        check("sayhelloworld", List.of("hello", "world"));
    }

    @Test void exhaustiveBinaryStringsAndDictionarySubsets() {
        List<String> pool = List.of("a", "b", "aa", "ab", "ba", "bb");
        for (int dictionaryMask = 0; dictionaryMask < 64; dictionaryMask++) {
            List<String> words = new ArrayList<>();
            for (int i = 0; i < pool.size(); i++)
                if ((dictionaryMask & (1 << i)) != 0) words.add(pool.get(i));
            for (int length = 0; length <= 7; length++) {
                for (int mask = 0; mask < (1 << length); mask++) {
                    StringBuilder s = new StringBuilder();
                    for (int i = 0; i < length; i++) s.append((mask & (1 << i)) == 0 ? 'a' : 'b');
                    check(s.toString(), words);
                }
            }
        }
    }

    @Test void randomThreeLetterCases() {
        Random random = new Random(523);
        for (int trial = 0; trial < 500; trial++) {
            StringBuilder source = new StringBuilder();
            for (int i = random.nextInt(10); i > 0; i--) source.append((char) ('a' + random.nextInt(3)));
            List<String> words = new ArrayList<>();
            for (int i = random.nextInt(12); i > 0; i--) {
                StringBuilder word = new StringBuilder();
                for (int j = 1 + random.nextInt(5); j > 0; j--) word.append((char) ('a' + random.nextInt(3)));
                words.add(word.toString());
            }
            check(source.toString(), words);
        }
    }

    @Test void emptyDuplicateAndTerminalWithChildren() {
        check("", List.of()); check("a", List.of());
        check("aaaa", List.of("a", "a", "aa", "aaa"));
        assertTrue(StringSegmentation.canBreakTrie("abcd", List.of("a", "ab", "cd")));
        assertFalse(StringSegmentation.canBreakTrie("ab", List.of("abc")));
        assertThrows(UnsupportedOperationException.class,
            () -> StringSegmentation.splitTrie("a", List.of("a")).words().add("b"));
    }

    @Test void boundsAndInputOwnership() {
        List<String> words = new ArrayList<>(List.of("a", "aa", "a"));
        List<String> before = List.copyOf(words);
        assertTrue(StringSegmentation.canBreakWords("a".repeat(1000), words));
        assertTrue(StringSegmentation.canBreakTrie("a".repeat(1000), words));
        assertEquals(0, StringSegmentation.minExtraChars("a".repeat(1000), words));
        assertEquals(1000, StringSegmentation.minExtraChars("b".repeat(1000), words));
        assertEquals(before, words);
        List<String> many = new ArrayList<>();
        for (int i = 0; i < 1000; i++) many.add("a".repeat(100));
        assertTrue(StringSegmentation.canBreakWords("a".repeat(1000), many));
        assertTrue(StringSegmentation.canBreakTrie("a".repeat(1000), many));
        assertEquals(0, StringSegmentation.minExtraChars("a".repeat(1000), many));
        assertThrows(IllegalArgumentException.class, () -> StringSegmentation.canBreakBrute("a".repeat(17), words));
        assertThrows(IllegalArgumentException.class, () -> StringSegmentation.canBreakTrie("a".repeat(1001), words));
        assertThrows(IllegalArgumentException.class, () -> StringSegmentation.canBreakWords("a", java.util.Collections.nCopies(1001, "a")));
        assertThrows(IllegalArgumentException.class, () -> StringSegmentation.minExtraChars("a", List.of("a".repeat(101))));
    }

    @Test void validationBeforeAnyEarlyAnswer() {
        assertThrows(NullPointerException.class, () -> StringSegmentation.canBreakTrie(null, List.of()));
        assertThrows(NullPointerException.class, () -> StringSegmentation.canBreakWords("", null));
        assertThrows(NullPointerException.class, () -> StringSegmentation.splitTrie("", Arrays.asList("a", null)));
        assertThrows(IllegalArgumentException.class, () -> StringSegmentation.canBreakWords("a", List.of("a", "B")));
        assertThrows(IllegalArgumentException.class, () -> StringSegmentation.canBreakTrie("", List.of("")));
        assertThrows(IllegalArgumentException.class, () -> StringSegmentation.minExtraChars("😀", List.of("a")));
    }
}
