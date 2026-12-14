package atlas.strings;

import java.util.Objects;

/** Cyclic left rotation of UTF-16 code units, not grapheme clusters. */
public final class StringRotations {
    private StringRotations() { }

    private static void validate(String source, String goal) {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(goal, "goal");
    }

    /** Every offset, with no concatenation. O(n^2) work, O(1) extra space. */
    public static boolean byOffsets(String source, String goal) {
        validate(source, goal);
        int n = source.length();
        if (n != goal.length()) return false;
        if (n == 0) return true;
        for (int start = 0; start < n; start++) {
            int index = start;
            int j = 0;
            while (j < n && source.charAt(index) == goal.charAt(j)) {
                j++;
                index++;
                if (index == n) index = 0;
            }
            if (j == n) return true;
        }
        return false;
    }

    /** The reduction with a real doubled string and explicit linear matcher. */
    public static boolean byConcatenation(String source, String goal) {
        validate(source, goal);
        int n = source.length();
        if (n != goal.length()) return false;
        if (n == 0) return true;
        Math.multiplyExact(n, 2); // Reject length overflow before allocating.
        int start = SubstringSearch.kmp(source + source, goal);
        return start >= 0 && start < n;
    }

    /** Same doubled-text windows without a second text allocation. O(n) work/space. */
    public static boolean byVirtualSearch(String source, String goal) {
        validate(source, goal);
        int n = source.length();
        if (n != goal.length()) return false;
        if (n == 0) return true;
        return virtualMatch(source, goal, 0, 2L * n - 1);
    }

    /** At least two copies of one nonempty block. Empty and singleton are false. */
    public static boolean repeatedBlock(String source) {
        Objects.requireNonNull(source, "source");
        if (source.length() < 2) return false;
        return virtualMatch(source, source, 1, 2L * source.length() - 1);
    }

    private static boolean virtualMatch(String source, String pattern, long from, long to) {
        int[] border = SubstringSearch.prefixFunction(pattern);
        int matched = 0;
        int n = source.length();
        for (long position = from; position < to; position++) {
            char unit = source.charAt((int) (position % n));
            while (matched > 0 && unit != pattern.charAt(matched))
                matched = border[matched - 1];
            if (unit == pattern.charAt(matched)) matched++;
            if (matched == pattern.length()) return true;
        }
        return false;
    }
}
