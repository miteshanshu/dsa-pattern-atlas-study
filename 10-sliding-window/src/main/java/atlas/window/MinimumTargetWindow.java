package atlas.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** Shortest nonempty range whose nonnegative int sum reaches a nonnegative long target. */
public final class MinimumTargetWindow {
    private MinimumTargetWindow() { }

    /** Half-open coordinates and sum. Shape is checked, not provenance against a source. */
    public record Range(int start, int end, long sum) {
        public Range {
            if (start < 0 || end <= start || sum < 0) {
                throw new IllegalArgumentException("Need a nonempty nonnegative range");
            }
        }
        public int length() { return end - start; }
    }

    public record Candidate(int start, int end, long sum, boolean improves) { }

    public record Trace(Optional<Range> best, List<Candidate> candidates,
                        int inspected, int candidateCount) {
        public Trace {
            Objects.requireNonNull(best, "best");
            candidates = List.copyOf(Objects.requireNonNull(candidates, "candidates"));
            if (inspected < 0 || candidateCount < candidates.size() || candidateCount > inspected) {
                throw new IllegalArgumentException("Invalid trace shape");
            }
        }
        public boolean truncated() { return candidates.size() < candidateCount; }
    }

    private static int[] checked(int[] input, long target) {
        Objects.requireNonNull(input, "input");
        if (target < 0) throw new IllegalArgumentException("Negative target");
        int[] copy = input.clone();
        for (int value : copy) {
            if (value < 0) throw new IllegalArgumentException("Negative value");
        }
        return copy;
    }

    private static boolean improves(Range best, int start, int end) {
        return best == null || end - start < best.length()
                || (end - start == best.length() && start < best.start());
    }

    /** Includes validation and snapshot cost, then a linear two-pointer scan. */
    public static Optional<Range> shortest(int[] input, long target) {
        int[] a = checked(input, target);
        Range best = null;
        long sum = 0;
        int left = 0;
        for (int right = 0; right < a.length; right++) {
            sum += a[right];
            while (left <= right && sum >= target) {
                if (improves(best, left, right + 1)) best = new Range(left, right + 1, sum);
                sum -= a[left++];
            }
        }
        return Optional.ofNullable(best);
    }

    /** Visits every nonempty pair. No early break, even after reaching the target. */
    public static Optional<Range> quadratic(int[] input, long target) {
        int[] a = checked(input, target);
        Range best = null;
        for (int start = 0; start < a.length; start++) {
            long sum = 0;
            for (int end = start; end < a.length; end++) {
                sum += a[end];
                if (sum >= target && improves(best, start, end + 1)) {
                    best = new Range(start, end + 1, sum);
                }
            }
        }
        return Optional.ofNullable(best);
    }

    /** Nondecreasing prefixes permit lower-bound search, including repeated zero prefixes. */
    public static Optional<Range> prefixBinary(int[] input, long target) {
        int[] a = checked(input, target);
        long[] prefix = new long[a.length + 1];
        for (int i = 0; i < a.length; i++) prefix[i + 1] = prefix[i] + a[i];
        Range best = null;
        for (int start = 0; start < a.length; start++) {
            int lo = start + 1, hi = a.length;
            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                // Compare actual differences. prefix[start] + target could overflow.
                if (prefix[mid] - prefix[start] >= target) hi = mid;
                else lo = mid + 1;
            }
            long sum = prefix[lo] - prefix[start];
            if (sum >= target && improves(best, start, lo)) best = new Range(start, lo, sum);
        }
        return Optional.ofNullable(best);
    }

    private static Range firstOfLength(int[] a, long target, int width) {
        long sum = 0;
        for (int i = 0; i < width; i++) sum += a[i];
        if (sum >= target) return new Range(0, width, sum);
        for (int end = width; end < a.length; end++) {
            sum += a[end];
            sum -= a[end - width];
            if (sum >= target) return new Range(end - width + 1, end + 1, sum);
        }
        return null;
    }

    /** Binary searches width, using fixed-length sum feasibility. Not the direct window. */
    public static Optional<Range> lengthBinary(int[] input, long target) {
        int[] a = checked(input, target);
        if (a.length == 0 || firstOfLength(a, target, a.length) == null) return Optional.empty();
        int lo = 1, hi = a.length;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (firstOfLength(a, target, mid) != null) hi = mid;
            else lo = mid + 1;
        }
        return Optional.of(firstOfLength(a, target, lo));
    }

    /** Cap bounds stored candidates, not validation, scanning, or total candidate counting. */
    public static Trace trace(int[] input, long target, int cap) {
        if (cap < 0) throw new IllegalArgumentException("Negative cap");
        int[] a = checked(input, target);
        List<Candidate> out = new ArrayList<>();
        Range best = null;
        long sum = 0;
        int left = 0, count = 0;
        for (int right = 0; right < a.length; right++) {
            sum += a[right];
            while (left <= right && sum >= target) {
                boolean better = improves(best, left, right + 1);
                if (out.size() < cap) out.add(new Candidate(left, right + 1, sum, better));
                count++;
                if (better) best = new Range(left, right + 1, sum);
                sum -= a[left++];
            }
        }
        return new Trace(Optional.ofNullable(best), out, a.length, count);
    }
}
