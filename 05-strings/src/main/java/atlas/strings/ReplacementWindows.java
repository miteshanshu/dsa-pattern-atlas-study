package atlas.strings;

import java.util.Objects;

/** Uppercase English replacement windows. No input is modified. */
public final class ReplacementWindows {
    private ReplacementWindows() { }

    /** Half-open original string offsets. Equal lengths keep the earliest start. */
    public record Range(int start, int end) {
        public int length() { return end - start; }
    }

    private static void validate(String text, int budget) {
        Objects.requireNonNull(text, "text");
        if (budget < 0) throw new IllegalArgumentException("negative budget");
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c < 'A' || c > 'Z') throw new IllegalArgumentException("expected A through Z");
        }
    }

    private static int maximum(int[] counts) {
        int result = 0;
        for (int count : counts) result = Math.max(result, count);
        return result;
    }

    /** Exact live maximum: every scored range is a valid witness. O(26n). */
    public static Range exactRange(String text, int budget) {
        validate(text, budget);
        int[] counts = new int[26];
        int left = 0, bestStart = 0, bestLength = 0;
        for (int right = 0; right < text.length(); right++) {
            counts[text.charAt(right) - 'A']++;
            while (right - left + 1 - maximum(counts) > budget) {
                counts[text.charAt(left++) - 'A']--;
            }
            int length = right - left + 1;
            if (length > bestLength) {
                bestStart = left;
                bestLength = length;
            }
        }
        return new Range(bestStart, bestStart + bestLength);
    }

    /** Historical maximum: returns only the optimum length, not a live witness. */
    public static int historicalLength(String text, int budget) {
        validate(text, budget);
        int[] counts = new int[26];
        int left = 0, high = 0, best = 0;
        for (int right = 0; right < text.length(); right++) {
            high = Math.max(high, ++counts[text.charAt(right) - 'A']);
            if (right - left + 1 - high > budget) {
                counts[text.charAt(left++) - 'A']--;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    /** Independent O(26n²) reference, choosing each possible final letter. */
    public static Range byTargetEnumeration(String text, int budget) {
        validate(text, budget);
        int bestStart = 0, bestLength = 0;
        for (int start = 0; start < text.length(); start++) {
            for (char target = 'A'; target <= 'Z'; target++) {
                int changes = 0;
                for (int end = start; end < text.length(); end++) {
                    if (text.charAt(end) != target) changes++;
                    if (changes > budget) break;
                    int length = end - start + 1;
                    if (length > bestLength) {
                        bestStart = start;
                        bestLength = length;
                    }
                }
            }
        }
        return new Range(bestStart, bestStart + bestLength);
    }
}
