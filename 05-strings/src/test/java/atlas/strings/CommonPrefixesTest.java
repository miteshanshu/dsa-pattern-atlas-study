package atlas.strings;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.function.Function;
import org.junit.jupiter.api.Test;

final class CommonPrefixesTest {
    private final List<Function<String[], String>> methods = List.of(
            CommonPrefixes::vertical, CommonPrefixes::horizontal,
            CommonPrefixes::sortedExtremes, CommonPrefixes::trie);

    // Enumerate complete candidate prefixes, then ask startsWith independently.
    private static String oracle(String[] words) {
        if (words.length == 0) return "";
        String answer = "";
        for (int end = 0; end <= words[0].length(); end++) {
            String candidate = words[0].substring(0, end);
            boolean fits = true;
            for (String word : words) fits &= word.startsWith(candidate);
            if (fits) answer = candidate;
        }
        return answer;
    }

    private void check(String[] words) {
        String[] before = words.clone();
        String expected = oracle(words);
        for (Function<String[], String> method : methods) {
            assertEquals(expected, method.apply(words), Arrays.toString(words));
            assertArrayEquals(before, words);
        }
    }

    @Test void officialExamples() {
        check(new String[]{"flower", "flow", "flight"});
        check(new String[]{"dog", "racecar", "car"});
        assertEquals("fl", new CommonPrefixJudge().longestCommonPrefix(
                new String[]{"flower", "flow", "flight"}));
    }
    @Test void emptyArrayAndWords() {
        check(new String[]{}); check(new String[]{""});
        check(new String[]{"", "abc"}); check(new String[]{"abc", ""});
        check(new String[]{"", "", ""});
    }
    @Test void singleAndDuplicates() {
        check(new String[]{"single"}); check(new String[]{"same", "same", "same"});
    }
    @Test void terminalMustStopTheTrie() {
        check(new String[]{"flow", "flower"}); check(new String[]{"a", "ab", "abc"});
        check(new String[]{"abcd", "abc", "ab", "a"});
    }
    @Test void branchingAndInternalMatches() {
        check(new String[]{"flower", "flow", "flight"});
        check(new String[]{"xa", "ya"}); check(new String[]{"abcd", "abxd", "abyd"});
    }
    @Test void sortingExtremesAndOriginalOrder() {
        check(new String[]{"abz", "abc", "aby", "abd"});
        check(new String[]{"prefixz", "prefix", "prefixa"});
    }
    @Test void utf16IncludingPartialSurrogates() {
        check(new String[]{"\uD83D\uDE00x", "\uD83D\uDE01y"});
        assertEquals("\uD83D", CommonPrefixes.vertical(new String[]{"\uD83D\uDE00", "\uD83D\uDE01"}));
        check(new String[]{"\u0000a", "\u0000b"});
        check(new String[]{"e\u0301", "\u00e9"});
        check(new String[]{"A", "a"}); check(new String[]{"\uffffx", "\uffffy"});
    }
    @Test void nullsAreRejectedEvenAfterAnEmptyWord() {
        for (Function<String[], String> method : methods) {
            assertThrows(NullPointerException.class, () -> method.apply(null));
            assertThrows(NullPointerException.class, () -> method.apply(new String[]{null}));
            assertThrows(NullPointerException.class, () -> method.apply(new String[]{"", null}));
            assertThrows(NullPointerException.class, () -> method.apply(new String[]{"a", "b", null}));
        }
    }
    @Test void exhaustiveBinaryTriplesThroughLengthThree() {
        List<String> words = new ArrayList<>();
        for (int n = 0; n <= 3; n++) for (int mask = 0; mask < (1 << n); mask++) {
            StringBuilder word = new StringBuilder();
            for (int i = 0; i < n; i++) word.append(((mask >> i) & 1) == 0 ? 'a' : 'b');
            words.add(word.toString());
        }
        assertEquals(15, words.size());
        for (String a : words) for (String b : words) for (String c : words)
            check(new String[]{a, b, c});
    }
    @Test void randomizedCodeUnitsAndPermutations() {
        Random random = new Random(515);
        char[] alphabet = {'a', 'b', 'c', '\u0000', '\uD83D', '\uDE00', '\uffff'};
        for (int trial = 0; trial < 1000; trial++) {
            String[] words = new String[random.nextInt(9)];
            StringBuilder shared = new StringBuilder();
            for (int i = random.nextInt(5); i > 0; i--) shared.append(alphabet[random.nextInt(alphabet.length)]);
            for (int row = 0; row < words.length; row++) {
                StringBuilder word = new StringBuilder(shared);
                for (int i = random.nextInt(9); i > 0; i--) word.append(alphabet[random.nextInt(alphabet.length)]);
                words[row] = word.toString();
            }
            check(words);
            List<String> shuffled = Arrays.asList(words.clone());
            Collections.shuffle(shuffled, random);
            String[] reordered = shuffled.toArray(String[]::new);
            assertEquals(oracle(words), oracle(reordered)); check(reordered);
        }
    }
    @Test void officialMaximumCommonAndLateMismatch() {
        String[] words = new String[200]; Arrays.fill(words, "a".repeat(200)); check(words);
        words[199] = "a".repeat(199) + "b"; check(words);
    }
    @Test void aLongTrieChainDoesNotUseRecursion() {
        String word = "x".repeat(20000);
        assertEquals(word, CommonPrefixes.trie(new String[]{word, word}));
    }
}
