package atlas.window;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/** Existence and earliest witnesses for lowercase fixed-width permutations. */
public final class PermutationWindow {
    private PermutationWindow() {}

    private static void validate(String pattern, String text) {
        Objects.requireNonNull(pattern, "pattern");
        Objects.requireNonNull(text, "text");
        if (pattern.isEmpty()) throw new IllegalArgumentException("pattern must be nonempty");
        letters(pattern);
        letters(text);
    }

    private static void letters(String value) {
        for (int i = 0; i < value.length(); i++) {
            if (value.charAt(i) < 'a' || value.charAt(i) > 'z') {
                throw new IllegalArgumentException("only lowercase a-z is supported");
            }
        }
    }

    /** Validates both whole inputs before an existence decision. */
    public static boolean contains(String pattern, String text) {
        return firstStart(pattern, text) >= 0;
    }

    /** Returns the earliest original start, or -1 if no full window matches. */
    public static int firstStart(String pattern, String text) {
        validate(pattern, text);
        int width = pattern.length();
        if (width > text.length()) return -1;
        int[] need = histogram(pattern);
        int[] have = new int[26];
        int unequal = 0;
        for (int value : need) if (value != 0) unequal++;
        for (int right = 0; right < text.length(); right++) {
            unequal = update(need, have, text.charAt(right) - 'a', 1, unequal);
            if (right >= width) {
                unequal = update(need, have, text.charAt(right - width) - 'a', -1, unequal);
            }
            if (right >= width - 1 && unequal == 0) return right - width + 1;
        }
        return -1;
    }

    private static int[] histogram(String pattern) {
        int[] need = new int[26];
        for (int i = 0; i < pattern.length(); i++) need[pattern.charAt(i) - 'a']++;
        return need;
    }

    private static int update(int[] need, int[] have, int letter, int delta, int unequal) {
        // Remove this bin's old contribution, then add its new contribution.
        if (need[letter] != have[letter]) unequal--;
        have[letter] += delta;
        if (need[letter] != have[letter]) unequal++;
        return unequal;
    }

    /** Simpler rolling alternative: compares all 26 bins for each full window. */
    public static int comparedFirst(String pattern, String text) {
        validate(pattern, text);
        int width = pattern.length();
        if (width > text.length()) return -1;
        int[] need = histogram(pattern);
        int[] have = new int[26];
        for (int right = 0; right < text.length(); right++) {
            have[text.charAt(right) - 'a']++;
            if (right >= width) have[text.charAt(right - width) - 'a']--;
            if (right >= width - 1 && Arrays.equals(need, have)) return right - width + 1;
        }
        return -1;
    }

    /** Independent baseline: sorts a detached copy of each width-sized candidate. */
    public static int sortedFirst(String pattern, String text) {
        validate(pattern, text);
        int width = pattern.length();
        if (width > text.length()) return -1;
        char[] target = pattern.toCharArray();
        Arrays.sort(target);
        for (int left = 0; left <= text.length() - width; left++) {
            char[] candidate = text.substring(left, left + width).toCharArray();
            Arrays.sort(candidate);
            if (Arrays.equals(target, candidate)) return left;
        }
        return -1;
    }

    /** One settled full window, after both updates. endExclusive follows String. */
    public record WindowCheck(int start, int endExclusive, int unequalBins, boolean matches) {}

    /** Immutable bounded prefix of full checks. Continues past a successful witness. */
    public static List<WindowCheck> trace(String pattern, String text, int limit) {
        validate(pattern, text);
        if (limit < 0 || limit > 1000) throw new IllegalArgumentException("limit must be 0..1000");
        int width = pattern.length();
        if (limit == 0 || width > text.length()) return List.of();
        int[] need = histogram(pattern);
        int[] have = new int[26];
        int unequal = 0;
        for (int value : need) if (value != 0) unequal++;
        List<WindowCheck> checks = new ArrayList<>();
        for (int right = 0; right < text.length() && checks.size() < limit; right++) {
            unequal = update(need, have, text.charAt(right) - 'a', 1, unequal);
            if (right >= width) {
                unequal = update(need, have, text.charAt(right - width) - 'a', -1, unequal);
            }
            if (right >= width - 1) {
                checks.add(new WindowCheck(right - width + 1, right + 1, unequal, unequal == 0));
            }
        }
        return List.copyOf(checks);
    }
}
