package atlas.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.TreeMap;

/** Sliding window medians with two ordered multisets, so every removal is exact and nothing is left behind. */
public final class OrderedMultisetMedian {
    private OrderedMultisetMedian() { }

    /** Every window median, plus how many elements moved between the halves and the most distinct keys held. */
    public record Trace(List<Double> medians, int moves, int maxDistinct) {
        public Trace {
            medians = List.copyOf(medians);
            if (moves < 0 || maxDistinct < 0) throw new IllegalArgumentException("trace shape");
        }
    }

    private static final class Halves {
        final TreeMap<Integer, Integer> lo = new TreeMap<>();
        final TreeMap<Integer, Integer> hi = new TreeMap<>();
        int loSize, hiSize, moves, maxDistinct;

        static void put(TreeMap<Integer, Integer> set, int num) {
            set.merge(num, 1, Integer::sum);
        }

        static void take(TreeMap<Integer, Integer> set, int num) {
            int left = set.get(num) - 1;
            if (left == 0) set.remove(num); else set.put(num, left);
        }

        void add(int num) {
            if (lo.isEmpty() || num <= lo.lastKey()) { put(lo, num); loSize++; } else { put(hi, num); hiSize++; }
            balance();
            maxDistinct = Math.max(maxDistinct, lo.size() + hi.size());
        }

        void remove(int num) {
            if (num <= lo.lastKey()) { take(lo, num); loSize--; } else { take(hi, num); hiSize--; }
            balance();
        }

        void balance() {
            if (loSize > hiSize + 1) {
                int top = lo.lastKey(); take(lo, top); put(hi, top); loSize--; hiSize++; moves++;
            } else if (loSize < hiSize) {
                int top = hi.firstKey(); take(hi, top); put(lo, top); hiSize--; loSize++; moves++;
            }
        }

        double median(int k) {
            return (k & 1) == 1 ? lo.lastKey() : ((long) lo.lastKey() + hi.firstKey()) / 2.0;
        }
    }

    /** Medians of every window of length k, with counters for the work between the halves. */
    public static Trace trace(int[] nums, int k) {
        Objects.requireNonNull(nums, "nums");
        if (k < 1 || k > nums.length) throw new IllegalArgumentException("k must be between 1 and nums.length");
        Halves h = new Halves();
        List<Double> out = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            h.add(nums[i]);
            if (i >= k) h.remove(nums[i - k]);
            if (i >= k - 1) out.add(h.median(k));
        }
        return new Trace(out, h.moves, h.maxDistinct);
    }

    public static double[] medians(int[] nums, int k) {
        return trace(nums, k).medians().stream().mapToDouble(Double::doubleValue).toArray();
    }
}
