package atlas.atxor;

import java.util.HashMap;
import java.util.Map;

/** Two ways to find the value that appears once: cancelling by XOR, and counting. */
public final class XorWalk {

    private XorWalk() {
    }

    /** Every pair cancels itself, so one pass leaves the single value standing. */
    public static XorStats cancel(int[] values) {
        require(values);
        int running = 0;
        for (int value : values) {
            running ^= value;
        }
        return new XorStats(values.length, (values.length - 1) / 2, running);
    }

    /** Counting keeps the value whose count is one, which is the same value by a longer route. */
    public static XorStats byFrequency(int[] values) {
        require(values);
        Map<Integer, Integer> counts = new HashMap<>();
        for (int value : values) {
            counts.merge(value, 1, Integer::sum);
        }
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            if (entry.getValue() == 1) {
                return new XorStats(values.length, (values.length - 1) / 2, entry.getKey());
            }
        }
        throw new IllegalStateException("no value appears once");
    }

    private static void require(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("missing values");
        }
        if (values.length == 0) {
            throw new IllegalArgumentException("empty values");
        }
    }
}
