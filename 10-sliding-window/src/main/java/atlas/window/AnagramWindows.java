package atlas.window;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/** Fixed-width multiset matches over lowercase English letters. */
public final class AnagramWindows {
    private AnagramWindows() {}

    /** Rejects nulls, an empty pattern, and any symbol outside a-z. */
    private static void validate(String text, String pattern) {
        Objects.requireNonNull(text, "text");
        Objects.requireNonNull(pattern, "pattern");
        if (pattern.isEmpty()) {
            throw new IllegalArgumentException("pattern must be nonempty");
        }
        letters(text);
        letters(pattern);
    }

    private static void letters(String value) {
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (c < 'a' || c > 'z') {
                throw new IllegalArgumentException("only lowercase a-z is supported");
            }
        }
    }

    /** Returns ascending, detached, immutable original start indices. */
    public static List<Integer> starts(String text, String pattern) {
        validate(text, pattern);
        int width = pattern.length();
        if (width > text.length()) return List.of();
        int[] difference = new int[26];
        int nonzero = 0;
        for (int i = 0; i < width; i++) {
            nonzero = change(difference, pattern.charAt(i) - 'a', 1, nonzero);
        }
        List<Integer> answer = new ArrayList<>();
        for (int right = 0; right < text.length(); right++) {
            nonzero = change(difference, text.charAt(right) - 'a', -1, nonzero);
            if (right >= width) {
                nonzero = change(difference, text.charAt(right - width) - 'a', 1, nonzero);
            }
            if (right >= width - 1 && nonzero == 0) answer.add(right - width + 1);
        }
        return List.copyOf(answer);
    }

    /** Counts without allocating a list proportional to the number of matches. */
    public static int count(String text, String pattern) {
        validate(text, pattern);
        int width = pattern.length();
        if (width > text.length()) return 0;
        int[] difference = new int[26];
        int nonzero = 0;
        for (int i = 0; i < width; i++) {
            nonzero = change(difference, pattern.charAt(i) - 'a', 1, nonzero);
        }
        int answer = 0;
        for (int right = 0; right < text.length(); right++) {
            nonzero = change(difference, text.charAt(right) - 'a', -1, nonzero);
            if (right >= width) {
                nonzero = change(difference, text.charAt(right - width) - 'a', 1, nonzero);
            }
            if (right >= width - 1 && nonzero == 0) answer++;
        }
        return answer;
    }

    // Remove the old zero/nonzero contribution before adding the new one.
    private static int change(int[] difference, int symbol, int amount, int nonzero) {
        if (difference[symbol] != 0) nonzero--;
        difference[symbol] += amount;
        if (difference[symbol] != 0) nonzero++;
        return nonzero;
    }

    /** Rolling two-histogram version, comparing all 26 bins per full window. */
    public static List<Integer> comparedStarts(String text, String pattern) {
        validate(text, pattern);
        int width = pattern.length();
        if (width > text.length()) return List.of();
        int[] required = new int[26];
        int[] window = new int[26];
        for (int i = 0; i < width; i++) required[pattern.charAt(i) - 'a']++;
        List<Integer> answer = new ArrayList<>();
        for (int right = 0; right < text.length(); right++) {
            window[text.charAt(right) - 'a']++;
            if (right >= width) window[text.charAt(right - width) - 'a']--;
            if (right >= width - 1 && Arrays.equals(required, window)) {
                answer.add(right - width + 1);
            }
        }
        return List.copyOf(answer);
    }

    /** Independent sorting baseline; each candidate is rebuilt and sorted. */
    public static List<Integer> sortedStarts(String text, String pattern) {
        validate(text, pattern);
        if (pattern.length() > text.length()) return List.of();
        char[] target = pattern.toCharArray();
        Arrays.sort(target);
        List<Integer> answer = new ArrayList<>();
        for (int left = 0; left <= text.length() - pattern.length(); left++) {
            char[] candidate = text.substring(left, left + pattern.length()).toCharArray();
            Arrays.sort(candidate);
            if (Arrays.equals(target, candidate)) answer.add(left);
        }
        return List.copyOf(answer);
    }
}
