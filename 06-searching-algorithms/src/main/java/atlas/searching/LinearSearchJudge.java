package atlas.searching;

import java.util.List;
import java.util.Objects;

/** Checked domains for official2089 and2942, separate from generic scan contracts. */
public final class LinearSearchJudge {
    public List<Integer> targetIndices(int[] nums, int target) {
        Objects.requireNonNull(nums, "nums");
        if (nums.length < 1 || nums.length > 100 || target < 1 || target > 100)
            throw new IllegalArgumentException("official domain");
        for (int value : nums) if (value < 1 || value > 100)
            throw new IllegalArgumentException("value1..100");
        return LinearSearch.sortedTargetIndicesByCounting(nums, target);
    }

    public List<Integer> findWordsContaining(String[] words, char x) {
        Objects.requireNonNull(words, "words");
        if (words.length < 1 || words.length > 50 || x < 'a' || x > 'z')
            throw new IllegalArgumentException("official domain");
        for (String word : words) {
            Objects.requireNonNull(word, "word");
            if (word.length() < 1 || word.length() > 50)
                throw new IllegalArgumentException("word length1..50");
            for (int i = 0; i < word.length(); i++) if (word.charAt(i) < 'a' || word.charAt(i) > 'z')
                throw new IllegalArgumentException("lowercase English");
        }
        return LinearSearch.wordsContaining(words, x);
    }
}
