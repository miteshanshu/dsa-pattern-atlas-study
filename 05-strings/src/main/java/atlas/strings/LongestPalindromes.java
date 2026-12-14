package atlas.strings;

import java.util.Objects;

/** Longest contiguous palindrome. Ties use the earliest start. */
public final class LongestPalindromes {
    private LongestPalindromes() { }

    /** Half-open UTF-16 offsets, including for decoded-code-point searches. */
    public record Range(int start, int end) {
        public Range {
            if (start < 0 || end < start) throw new IllegalArgumentException("invalid range");
        }
        public int length() { return end - start; }
        public String slice(String text) { return Objects.requireNonNull(text, "text").substring(start, end); }
    }

    /** Detached radius arrays. Odd includes its centre; even centres before i. */
    public static final class Radii {
        private final int[] odd;
        private final int[] even;
        private Radii(int[] odd, int[] even) { this.odd = odd.clone(); this.even = even.clone(); }
        public int[] odd() { return odd.clone(); }
        public int[] even() { return even.clone(); }
    }

    /** Cubic baseline over exact UTF-16 units. Empty input returns [0,0). */
    public static Range bruteUnits(String text) {
        Objects.requireNonNull(text, "text");
        Range best = new Range(0, 0);
        for (int start = 0; start < text.length(); start++) {
            for (int end = start + 1; end <= text.length(); end++) {
                int left = start, right = end - 1;
                while (left < right && text.charAt(left) == text.charAt(right)) { left++; right--; }
                if (left >= right) best = better(best, start, end);
            }
        }
        return best;
    }

    /** Quadratic worst case, constant auxiliary storage. No separator symbols. */
    public static Range expandUnits(String text) {
        Objects.requireNonNull(text, "text");
        Range best = new Range(0, 0);
        for (int centre = 0; centre < text.length(); centre++) {
            for (int parity = 0; parity < 2; parity++) {
                int left = centre, right = centre + parity;
                while (left >= 0 && right < text.length() && text.charAt(left) == text.charAt(right)) {
                    best = better(best, left, right + 1);
                    left--; right++;
                }
            }
        }
        return best;
    }

    /** Linear time and linear auxiliary storage, exact UTF-16 equality. */
    public static Range manacherUnits(String text) {
        Objects.requireNonNull(text, "text");
        int[] values = new int[text.length()];
        for (int i = 0; i < values.length; i++) values[i] = text.charAt(i);
        return bestRange(calculate(values));
    }

    public static Radii radiiUnits(String text) {
        Objects.requireNonNull(text, "text");
        int[] values = new int[text.length()];
        for (int i = 0; i < values.length; i++) values[i] = text.charAt(i);
        return calculate(values);
    }

    /** Maximize decoded-code-point count, not UTF-16 length. No normalization. */
    public static Range manacherCodePoints(String text) {
        Objects.requireNonNull(text, "text");
        int[] values = text.codePoints().toArray();
        Range points = bestRange(calculate(values));
        int start = text.offsetByCodePoints(0, points.start());
        int end = text.offsetByCodePoints(start, points.length());
        return new Range(start, end);
    }

    private static Radii calculate(int[] values) {
        int n = values.length;
        int[] odd = new int[n], even = new int[n];
        // [left,right] is the processed palindrome extending farthest right.
        int left = 0, right = -1;
        for (int i = 0; i < n; i++) {
            // left + (right-i) avoids overflowing left+right.
            int radius = i > right ? 1 : Math.min(odd[left + (right - i)], right - i + 1);
            while (radius <= i && radius < n - i && values[i - radius] == values[i + radius]) radius++;
            odd[i] = radius;
            if (radius - 1 > right - i) { left = i - radius + 1; right = i + radius - 1; }
        }
        left = 0; right = -1;
        for (int i = 0; i < n; i++) {
            int radius = i > right ? 0 : Math.min(even[left + (right - i) + 1], right - i + 1);
            while (radius < i && radius < n - i && values[i - radius - 1] == values[i + radius]) radius++;
            even[i] = radius;
            if (radius - 1 > right - i) { left = i - radius; right = i + radius - 1; }
        }
        return new Radii(odd, even);
    }

    private static Range bestRange(Radii radii) {
        Range best = new Range(0, 0);
        for (int i = 0; i < radii.odd.length; i++) {
            int odd = radii.odd[i], even = radii.even[i];
            best = better(best, i - odd + 1, i + odd);
            best = better(best, i - even, i + even);
        }
        return best;
    }

    private static Range better(Range best, int start, int end) {
        int length = end - start;
        return length > best.length() || (length == best.length() && start < best.start())
                ? new Range(start, end) : best;
    }
}
