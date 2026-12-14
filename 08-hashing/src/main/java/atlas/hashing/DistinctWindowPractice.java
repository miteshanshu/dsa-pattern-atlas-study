package atlas.hashing;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.OptionalLong;

/** General input contracts; native judge wrappers narrow these contracts explicitly. */
public final class DistinctWindowPractice {
    private DistinctWindowPractice() {}

    /** Before each query, live describes at most distance previous positions. */
    public static boolean nearbyDuplicate(int[] values, int distance) {
        Objects.requireNonNull(values, "values");
        if (distance < 0) throw new IllegalArgumentException("distance must be nonnegative");
        Map<Integer, Integer> live = new HashMap<>();
        for (int right = 0; right < values.length; right++) {
            if (right > distance) {
                int outgoing = values[right - distance - 1];
                int remaining = live.get(outgoing) - 1;
                if (remaining == 0) live.remove(outgoing);
                else live.put(outgoing, remaining);
            }
            if (live.containsKey(values[right])) return true;
            live.put(values[right], 1);
        }
        return false;
    }

    /** Empty means no qualifying window; a negative maximum is still a real answer. */
    public static OptionalLong maximumDistinctSum(int[] values, int width) {
        Objects.requireNonNull(values, "values");
        if (width <= 0) throw new IllegalArgumentException("width must be positive");
        Map<Integer, Integer> live = new HashMap<>();
        long sum = 0, best = Long.MIN_VALUE;
        boolean found = false;
        for (int right = 0; right < values.length; right++) {
            if (right >= width) {
                int outgoing = values[right - width];
                sum -= outgoing;
                int remaining = live.get(outgoing) - 1;
                if (remaining == 0) live.remove(outgoing);
                else live.put(outgoing, remaining);
            }
            int incoming = values[right];
            sum += incoming;
            live.put(incoming, live.getOrDefault(incoming, 0) + 1);
            if (right >= width - 1 && live.size() == width) {
                found = true;
                best = Math.max(best, sum);
            }
        }
        return found ? OptionalLong.of(best) : OptionalLong.empty();
    }

    /** Counts nonempty ranges. Negative/zero budgets admit none. */
    public static long atMostDistinct(int[] values, int limit) {
        Objects.requireNonNull(values, "values");
        if (limit <= 0) return 0;
        Map<Integer, Integer> live = new HashMap<>();
        int left = 0;
        long total = 0;
        for (int right = 0; right < values.length; right++) {
            int incoming = values[right];
            live.put(incoming, live.getOrDefault(incoming, 0) + 1);
            while (live.size() > limit) {
                int outgoing = values[left++];
                int remaining = live.get(outgoing) - 1;
                if (remaining == 0) live.remove(outgoing);
                else live.put(outgoing, remaining);
            }
            total += (long) right - left + 1;
        }
        return total;
    }

    public static long exactlyDistinct(int[] values, int count) {
        Objects.requireNonNull(values, "values");
        if (count <= 0) return 0;
        return atMostDistinct(values, count) - atMostDistinct(values, count - 1);
    }
}
