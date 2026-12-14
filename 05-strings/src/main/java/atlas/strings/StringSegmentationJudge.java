package atlas.strings;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;

/** Checked problem-specific boundaries over the broader library contract. */
public final class StringSegmentationJudge {
    private StringSegmentationJudge() { }

    private static void check(String s, List<String> words, int n, int d, int length) {
        Objects.requireNonNull(s, "s");
        Objects.requireNonNull(words, "words");
        if (s.isEmpty() || s.length() > n || words.isEmpty() || words.size() > d)
            throw new IllegalArgumentException("problem size bound");
        HashSet<String> seen = new HashSet<>();
        for (String word : words) {
            Objects.requireNonNull(word, "word");
            if (word.isEmpty() || word.length() > length || !seen.add(word))
                throw new IllegalArgumentException("word bound or duplicate");
        }
    }

    public static boolean wordBreak(String s, List<String> wordDict) {
        check(s, wordDict, 300, 1000, 20);
        return StringSegmentation.canBreakTrie(s, wordDict);
    }

    public static int minExtraChar(String s, String[] dictionary) {
        Objects.requireNonNull(dictionary, "dictionary");
        List<String> words = java.util.Arrays.asList(dictionary);
        check(s, words, 50, 50, 50);
        return StringSegmentation.minExtraChars(s, words);
    }
}
