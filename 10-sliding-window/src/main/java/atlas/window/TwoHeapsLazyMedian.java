package atlas.window;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;

/** Sliding window medians with a max-heap for the lower half, a min-heap for the upper half and lazy deletion. */
public final class TwoHeapsLazyMedian {
    private TwoHeapsLazyMedian() { }

    /** Every window median, plus how much lazy work the run did. */
    public record Trace(List<Double> medians, int discarded, int moves, int maxEntries) {
        public Trace {
            medians = List.copyOf(medians);
            if (discarded < 0 || moves < 0 || maxEntries < 0) throw new IllegalArgumentException("trace shape");
        }
    }

    private static final class Halves {
        final PriorityQueue<Integer> lo = new PriorityQueue<>(Collections.reverseOrder());
        final PriorityQueue<Integer> hi = new PriorityQueue<>();
        final Map<Integer, Integer> delayed = new HashMap<>();
        int loSize, hiSize, discarded, moves, maxEntries;

        void add(int num) {
            if (lo.isEmpty() || num <= lo.peek()) { lo.add(num); loSize++; } else { hi.add(num); hiSize++; }
            balance();
            maxEntries = Math.max(maxEntries, lo.size() + hi.size());
        }

        void remove(int num) {
            delayed.merge(num, 1, Integer::sum);
            if (num <= lo.peek()) {
                loSize--;
                if (num == lo.peek()) prune(lo);
            } else {
                hiSize--;
                if (num == hi.peek()) prune(hi);
            }
            balance();
        }

        void balance() {
            if (loSize > hiSize + 1) {
                hi.add(lo.poll()); loSize--; hiSize++; moves++;
                prune(lo);
            } else if (loSize < hiSize) {
                lo.add(hi.poll()); hiSize--; loSize++; moves++;
                prune(hi);
            }
        }

        void prune(PriorityQueue<Integer> heap) {
            while (!heap.isEmpty()) {
                int top = heap.peek();
                Integer owed = delayed.get(top);
                if (owed == null) break;
                heap.poll();
                discarded++;
                if (owed == 1) delayed.remove(top); else delayed.put(top, owed - 1);
            }
        }

        double median(int k) {
            return (k & 1) == 1 ? lo.peek() : ((long) lo.peek() + hi.peek()) / 2.0;
        }
    }

    /** Medians of every window of length k, with counters for the lazy work. */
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
        return new Trace(out, h.discarded, h.moves, h.maxEntries);
    }

    public static double[] medians(int[] nums, int k) {
        return trace(nums, k).medians().stream().mapToDouble(Double::doubleValue).toArray();
    }
}
