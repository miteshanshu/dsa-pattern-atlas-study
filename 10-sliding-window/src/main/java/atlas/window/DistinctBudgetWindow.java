package atlas.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Contiguous full-int token ranges with a cap on distinct support. */
public final class DistinctBudgetWindow {
    private DistinctBudgetWindow() { }

    public record Range(int start, int end) {
        public Range {
            if (start < 0 || end < start) throw new IllegalArgumentException("Invalid range");
        }
        public int length() { return end - start; }
    }

    /** Settled valid suffix and cumulative nonempty at-most count. */
    public record Step(int right, int token, int beforeLeft, int left,
                       int distinct, Range best, long count) {
        public Step {
            Objects.requireNonNull(best, "best");
            if (right < 0 || beforeLeft < 0 || left < beforeLeft || left > right + 1
                    || distinct < 0 || count < 0) throw new IllegalArgumentException("Invalid step");
        }
    }

    public record TextRange(Range tokens, Range utf16) {
        public TextRange {
            Objects.requireNonNull(tokens, "tokens");
            Objects.requireNonNull(utf16, "utf16");
        }
    }

    private record Scan(Range best, long count, List<Step> steps) { }

    private static void check(int[] values, int k) {
        Objects.requireNonNull(values, "values");
        if (k < 0) throw new IllegalArgumentException("Negative distinct budget");
    }

    public static Range longest(int[] values, int k) {
        check(values, k);
        return scan(values, k, 0).best;
    }

    public static long countAtMost(int[] values, int k) {
        check(values, k);
        return scan(values, k, 0).count;
    }

    /** Copies input before scanning; cap limits retained events, not work. */
    public static List<Step> trace(int[] values, int k, int cap) {
        check(values, k);
        if (cap < 0) throw new IllegalArgumentException("Negative trace cap");
        return scan(values.clone(), k, cap).steps;
    }

    private static Scan scan(int[] a, int k, int cap) {
        Map<Integer,Integer> counts = new HashMap<>();
        List<Step> steps = new ArrayList<>();
        int left = 0;
        Range best = new Range(0, 0);
        long total = 0;
        for (int right = 0; right < a.length; right++) {
            int before = left;
            counts.put(a[right], counts.getOrDefault(a[right], 0) + 1);
            while (counts.size() > k) {
                int old = a[left++], next = counts.get(old) - 1;
                if (next == 0) counts.remove(old);
                else counts.put(old, next);
            }
            int length = right - left + 1;
            if (length > best.length()) best = new Range(left, right + 1);
            total += length;
            if (steps.size() < cap) steps.add(new Step(right, a[right], before,
                    left, counts.size(), best, total));
        }
        return new Scan(best, total, List.copyOf(steps));
    }

    /** Independent maintained-per-start reference, expected quadratic time. */
    public static Range quadratic(int[] values, int k) {
        check(values, k);
        Range best = new Range(0, 0);
        for (int start = 0; start < values.length; start++) {
            Map<Integer,Integer> counts = new HashMap<>();
            for (int end = start; end < values.length; end++) {
                counts.put(values[end], counts.getOrDefault(values[end], 0) + 1);
                if (counts.size() > k) break;
                if (end + 1 - start > best.length()) best = new Range(start, end + 1);
            }
        }
        return best;
    }

    /** Slower comparison: binary-search feasible lengths, then earliest witness. */
    public static Range binarySearch(int[] values, int k) {
        check(values, k);
        int lo = 0, hi = values.length;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2 + 1;
            if (firstFixed(values, k, mid) >= 0) lo = mid;
            else hi = mid - 1;
        }
        int start = firstFixed(values, k, lo);
        return new Range(start, start + lo);
    }

    private static int firstFixed(int[] a, int k, int width) {
        if (width == 0) return 0;
        Map<Integer,Integer> counts = new HashMap<>();
        for (int right = 0; right < a.length; right++) {
            counts.put(a[right], counts.getOrDefault(a[right], 0) + 1);
            if (right >= width) {
                int old = a[right - width], next = counts.get(old) - 1;
                if (next == 0) counts.remove(old);
                else counts.put(old, next);
            }
            if (right + 1 >= width && counts.size() <= k) return right + 1 - width;
        }
        return -1;
    }

    /** Valid Unicode scalar tokens with original UTF-16 offsets, not graphemes. */
    public static TextRange longestScalars(String text, int k) {
        Objects.requireNonNull(text, "text");
        if (k < 0) throw new IllegalArgumentException("Negative distinct budget");
        int size = 0;
        for (int i = 0; i < text.length(); i++, size++) {
            char c = text.charAt(i);
            if (Character.isHighSurrogate(c)) {
                if (i + 1 == text.length() || !Character.isLowSurrogate(text.charAt(i + 1)))
                    throw new IllegalArgumentException("Unpaired high surrogate");
                i++;
            } else if (Character.isLowSurrogate(c)) {
                throw new IllegalArgumentException("Unpaired low surrogate");
            }
        }
        int[] tokens = new int[size], offsets = new int[size + 1];
        for (int i = 0, p = 0; i < text.length(); p++) {
            offsets[p] = i;
            int value = text.codePointAt(i);
            tokens[p] = value;
            i += Character.charCount(value);
        }
        offsets[size] = text.length();
        Range r = longest(tokens, k);
        return new TextRange(r, new Range(offsets[r.start], offsets[r.end]));
    }
}
