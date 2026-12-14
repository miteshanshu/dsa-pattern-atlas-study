package atlas.twopointers;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Counts nonempty contiguous ranges without writing to the input. */
public final class ValidSuffixCount {
    private ValidSuffixCount() {}

    public record Boundary(int right, int left, long sum, long added, long total) {}

    private static void nonnegative(int[] values) {
        Objects.requireNonNull(values, "values");
        for (int value : values) {
            if (value < 0) throw new IllegalArgumentException("values must be nonnegative");
        }
    }

    private static void positive(int[] values) {
        Objects.requireNonNull(values, "values");
        for (int value : values) {
            if (value <= 0) throw new IllegalArgumentException("values must be positive");
        }
    }

    public static long sumAtMost(int[] values, long budget) {
        nonnegative(values);
        return sumScan(values, budget, null);
    }

    public static long sumExactly(int[] values, long target) {
        nonnegative(values);
        if (target < 0) return 0;
        return sumScan(values, target, null) - sumScan(values, target - 1, null);
    }

    /** Independent enumeration, including zero-valued nonempty ranges. */
    public static long quadraticSumAtMost(int[] values, long budget) {
        nonnegative(values);
        long total = 0;
        for (int left = 0; left < values.length; left++) {
            long sum = 0;
            for (int right = left; right < values.length; right++) {
                sum += values[right];
                if (sum <= budget) total++;
            }
        }
        return total;
    }

    /** One detached numeric row per endpoint, no initial empty row. */
    public static List<Boundary> traceSumAtMost(int[] values, long budget) {
        nonnegative(values);
        if (values.length > 256) throw new IllegalArgumentException("trace permits at most 256 values");
        List<Boundary> rows = new ArrayList<>();
        sumScan(values, budget, rows);
        return List.copyOf(rows);
    }

    private static long sumScan(int[] values, long budget, List<Boundary> rows) {
        int left = 0;
        long sum = 0, total = 0;
        for (int right = 0; right < values.length; right++) {
            sum += values[right];
            while (left <= right && sum > budget) sum -= values[left++];
            long added = budget < 0 ? 0 : (long) right - left + 1;
            total += added;
            if (rows != null) rows.add(new Boundary(right, left, sum, added, total));
        }
        return total;
    }

    /** Positive integer factors only. The multiplication itself never overflows. */
    public static long productBelow(int[] values, long threshold) {
        positive(values);
        if (threshold <= 1) return 0;
        int left = 0;
        long product = 1, total = 0;
        for (int right = 0; right < values.length; right++) {
            int incoming = values[right];
            if (incoming >= threshold) {
                left = right + 1;
                product = 1;
                continue;
            }
            long permitted = (threshold - 1) / incoming;
            while (left < right && product > permitted) product /= values[left++];
            product *= incoming;
            total += (long) right - left + 1;
        }
        return total;
    }

    /** Positive integer values; compares score without multiplying sum by length. */
    public static long scoreBelow(int[] values, long threshold) {
        positive(values);
        if (threshold <= 0) return 0;
        int left = 0;
        long sum = 0, total = 0;
        for (int right = 0; right < values.length; right++) {
            sum += values[right];
            while (left <= right && sum > (threshold - 1) / ((long) right - left + 1)) {
                sum -= values[left++];
            }
            total += (long) right - left + 1;
        }
        return total;
    }
}
