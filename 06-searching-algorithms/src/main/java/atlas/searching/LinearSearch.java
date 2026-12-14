package atlas.searching;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/** Sequential scans over original positions, plus explicitly sorted-rank tasks. */
public final class LinearSearch {
    private LinearSearch() { }

    public record FirstMatch(int index, int comparisons) {
        public FirstMatch {
            if (index < -1 || comparisons < 0 || (index >= 0 && comparisons != index + 1))
                throw new IllegalArgumentException("invalid first-match observation");
        }
    }

    /** Comparisons count only equality tests against target. */
    public static FirstMatch inspectFirst(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        for (int i = 0; i < values.length; i++) {
            if (values[i] == target) return new FirstMatch(i, i + 1);
        }
        return new FirstMatch(-1, values.length);
    }

    public static int firstIndex(int[] values, int target) {
        return inspectFirst(values, target).index();
    }

    public static int lastIndex(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        for (int i = values.length - 1; i >= 0; i--) {
            if (values[i] == target) return i;
        }
        return -1;
    }

    public static List<Integer> allIndices(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        List<Integer> answer = new ArrayList<>();
        for (int i = 0; i < values.length; i++) {
            if (values[i] == target) answer.add(i);
        }
        return List.copyOf(answer);
    }

    public static int count(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        int answer = 0;
        for (int value : values) if (value == target) answer++;
        return answer;
    }

    /** Baseline for a different contract: positions AFTER sorting, not source indices. */
    public static List<Integer> sortedTargetIndicesBySorting(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        int[] sorted = values.clone();
        Arrays.sort(sorted);
        return allIndices(sorted, target);
    }

    /** Sorted equal values occupy the rank interval [less, less + equal). */
    public static List<Integer> sortedTargetIndicesByCounting(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        int less = 0, equal = 0;
        for (int value : values) {
            if (value < target) less++;
            else if (value == target) equal++;
        }
        List<Integer> answer = new ArrayList<>();
        for (int i = less; i < less + equal; i++) answer.add(i);
        return List.copyOf(answer);
    }

    /** Generic UTF-16-unit membership. Empty words and empty arrays are allowed. */
    public static List<Integer> wordsContaining(String[] words, char target) {
        Objects.requireNonNull(words, "words");
        for (String word : words) Objects.requireNonNull(word, "word");
        List<Integer> answer = new ArrayList<>();
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            for (int j = 0; j < word.length(); j++) {
                if (word.charAt(j) == target) {
                    answer.add(i);
                    break;
                }
            }
        }
        return List.copyOf(answer);
    }
}
