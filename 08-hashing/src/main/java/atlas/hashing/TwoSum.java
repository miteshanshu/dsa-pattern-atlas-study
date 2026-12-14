package atlas.hashing;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Original indices, distinct positions and mathematical sums, without mutation. */
public final class TwoSum {
    private TwoSum() { }
    public record Pair(int firstIndex, int secondIndex) {
        public Pair {
            if (firstIndex < 0 || firstIndex >= secondIndex) {
                throw new IllegalArgumentException("ordered distinct nonnegative indices required");
            }
        }
    }
    private record Entry(int value, int index) { }

    /** Earliest second position, then earliest first position. */
    public static Optional<Pair> byEarlierScan(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        for (int right = 0; right < values.length; right++) {
            for (int left = 0; left < right; left++) {
                if ((long) values[left] + values[right] == target) {
                    return Optional.of(new Pair(left, right));
                }
            }
        }
        return Optional.empty();
    }

    /** Same witness order as byEarlierScan. The map contains only earlier indices. */
    public static Optional<Pair> byComplement(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        Map<Integer, Integer> firstIndex = new HashMap<>();
        for (int right = 0; right < values.length; right++) {
            long needed = (long) target - values[right];
            if (needed >= Integer.MIN_VALUE && needed <= Integer.MAX_VALUE) {
                Integer left = firstIndex.get((int) needed);
                if (left != null) return Optional.of(new Pair(left, right));
            }
            firstIndex.putIfAbsent(values[right], right);
        }
        return Optional.empty();
    }

    /** Any witness. A sorted copy preserves indices but not the prefix tie policy. */
    public static Optional<Pair> bySortedCopy(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        Entry[] sorted = new Entry[values.length];
        for (int i = 0; i < values.length; i++) sorted[i] = new Entry(values[i], i);
        Arrays.sort(sorted, Comparator.comparingInt(Entry::value).thenComparingInt(Entry::index));
        int low = 0, high = sorted.length - 1;
        while (low < high) {
            long sum = (long) sorted[low].value() + sorted[high].value();
            if (sum < target) low++;
            else if (sum > target) high--;
            else {
                int a = sorted[low].index(), b = sorted[high].index();
                return Optional.of(new Pair(Math.min(a, b), Math.max(a, b)));
            }
        }
        return Optional.empty();
    }
}
