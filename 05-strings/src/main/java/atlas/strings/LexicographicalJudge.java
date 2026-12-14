package atlas.strings;

import java.util.Objects;

/** Official problem limits, separate from the wider library contracts. */
public final class LexicographicalJudge {
    private LexicographicalJudge() { }
    public static String largestNumber(int[] numbers) {
        Objects.requireNonNull(numbers, "numbers");
        if (numbers.length < 1 || numbers.length > 100)
            throw new IllegalArgumentException("unsupported official length");
        for (int n : numbers) if (n < 0 || n > 1_000_000_000)
            throw new IllegalArgumentException("unsupported official number");
        return Lexicographical.largestConcatenation(numbers);
    }
    public static String removeDuplicateLetters(String value) {
        Lexicographical.lowercase(value);
        if (value.isEmpty() || value.length() > 10000)
            throw new IllegalArgumentException("unsupported official length");
        return Lexicographical.smallestDistinctSubsequence(value);
    }
    public static boolean isAlienSorted(String[] words, String order) {
        Objects.requireNonNull(words, "words");
        if (words.length < 1 || words.length > 100)
            throw new IllegalArgumentException("unsupported official sequence length");
        for (String word : words) {
            Lexicographical.lowercase(word);
            if (word.isEmpty() || word.length() > 20)
                throw new IllegalArgumentException("unsupported official word length");
        }
        return Lexicographical.isAlienSorted(words, order);
    }
}
