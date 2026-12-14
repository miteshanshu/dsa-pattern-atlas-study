package atlas.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Longest binary range made all ones by flipping at most budget individual zeros. */
public final class OnesAfterFlips {
    private OnesAfterFlips() { }

    /** Half-open witness. Empty has the canonical shape [0,0) with zero flips. */
    public record Range(int start, int end, int zeros) {
        public Range {
            if (start < 0 || end < start || zeros < 0 || zeros > end - start
                    || (start == end && (start != 0 || zeros != 0))) {
                throw new IllegalArgumentException("Invalid range shape");
            }
        }
        public int length() { return end - start; }
    }
    public record Step(int right, int left, int zeros, int removed, Range best) {
        public Step {
            Objects.requireNonNull(best, "best");
            if (right < 0 || left < 0 || (long) left > (long) right + 1
                    || zeros < 0 || zeros > (long) right + 1 - left || removed < 0) {
                throw new IllegalArgumentException("Invalid step shape");
            }
        }
    }
    public record Trace(Range best, List<Step> steps, int inspected) {
        public Trace {
            Objects.requireNonNull(best, "best");
            steps = List.copyOf(Objects.requireNonNull(steps, "steps"));
            if (inspected < steps.size()) throw new IllegalArgumentException("Invalid inspected count");
        }
        public boolean truncated() { return steps.size() < inspected; }
    }
    /** Shape checks do not authenticate the positions against a source array. */
    public record Plan(Range range, List<Integer> flipIndices) {
        public Plan {
            Objects.requireNonNull(range, "range");
            flipIndices = List.copyOf(Objects.requireNonNull(flipIndices, "flipIndices"));
            if (flipIndices.size() != range.zeros) throw new IllegalArgumentException("Wrong flip count");
            int previous = -1;
            for (int index : flipIndices) {
                if (index <= previous || index < range.start || index >= range.end) {
                    throw new IllegalArgumentException("Invalid flip positions");
                }
                previous = index;
            }
        }
    }
    private static Range empty() { return new Range(0, 0, 0); }
    private static int[] checked(int[] input, int budget) {
        if (budget < 0) throw new IllegalArgumentException("Negative budget");
        int[] copy = Objects.requireNonNull(input, "input").clone();
        for (int bit : copy) if (bit != 0 && bit != 1) {
            throw new IllegalArgumentException("Expected binary values");
        }
        return copy;
    }
    private static Range choose(Range best, int start, int end, int zeros) {
        int length = end - start;
        if (length > best.length() || (length > 0 && length == best.length() && start < best.start)) {
            return new Range(start, end, zeros);
        }
        return best;
    }
    /** Every nonempty range is enumerated, even after an invalid prefix. */
    public static Range quadratic(int[] input, int budget) {
        int[] a = checked(input, budget);
        Range best = empty();
        for (int start = 0; start < a.length; start++) {
            int zeros = 0;
            for (int end = start; end < a.length; end++) {
                if (a[end] == 0) zeros++;
                if (zeros <= budget) best = choose(best, start, end + 1, zeros);
            }
        }
        return best;
    }
    /** For each start, binary search its farthest affordable exclusive end. */
    public static Range prefixSearch(int[] input, int budget) {
        int[] a = checked(input, budget);
        int[] prefix = new int[Math.addExact(a.length, 1)];
        for (int i = 0; i < a.length; i++) prefix[i + 1] = prefix[i] + (a[i] == 0 ? 1 : 0);
        Range best = empty();
        for (int start = 0; start < a.length; start++) {
            int lo = start, hi = a.length;
            while (lo < hi) {
                int distance = hi - lo;
                int mid = lo + distance / 2 + distance % 2;
                if (prefix[mid] - prefix[start] <= budget) lo = mid;
                else hi = mid - 1;
            }
            best = choose(best, start, lo, prefix[lo] - prefix[start]);
        }
        return best;
    }
    /** Each maximal affordable range lies between two excluded zero positions. */
    public static Range zeroBlocks(int[] input, int budget) {
        int[] a = checked(input, budget);
        int[] positions = new int[a.length];
        int count = 0;
        for (int i = 0; i < a.length; i++) if (a[i] == 0) positions[count++] = i;
        if (budget >= count) return a.length == 0 ? empty() : new Range(0, a.length, count);
        Range best = empty();
        // budget < count, so no budget+1 or budget+count arithmetic is needed.
        for (int first = 0; first <= count - budget; first++) {
            int start = first == 0 ? 0 : positions[first - 1] + 1;
            int end = first + budget == count ? a.length : positions[first + budget];
            best = choose(best, start, end, budget);
        }
        return best;
    }
    public static Range sliding(int[] input, int budget) {
        return scan(checked(input, budget), budget, 0).best;
    }
    public static Trace trace(int[] input, int budget, int cap) {
        if (cap < 0) throw new IllegalArgumentException("Negative diagnostic cap");
        return scan(checked(input, budget), budget, cap);
    }
    private static Trace scan(int[] a, int budget, int cap) {
        int left = 0, zeros = 0;
        Range best = empty();
        List<Step> steps = new ArrayList<>();
        for (int right = 0; right < a.length; right++) {
            if (a[right] == 0) zeros++;
            int before = left;
            while (zeros > budget) {
                if (a[left] == 0) zeros--;
                left++;
            }
            best = choose(best, left, right + 1, zeros);
            if (steps.size() < cap) steps.add(new Step(right, left, zeros, left - before, best));
        }
        return new Trace(best, steps, a.length);
    }
    /** Length only. The final conceptual window need not be a feasible witness. */
    public static int lazyLength(int[] input, int budget) {
        int[] a = checked(input, budget);
        int left = 0, zeros = 0;
        for (int right = 0; right < a.length; right++) {
            if (a[right] == 0) zeros++;
            if (zeros > budget) {
                if (a[left] == 0) zeros--;
                left++;
            }
        }
        return a.length - left;
    }
    public static Plan plan(int[] input, int budget) {
        int[] a = checked(input, budget);
        Range range = scan(a, budget, 0).best;
        List<Integer> indices = new ArrayList<>();
        for (int i = range.start; i < range.end; i++) if (a[i] == 0) indices.add(i);
        return new Plan(range, indices);
    }
}
