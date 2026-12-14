package atlas.twopointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/** Unordered absolute differences; inputs are never modified. */
public final class PairDifferences {
    private PairDifferences() { }

    public record ValuePair(int lower, int upper) { }
    public record Step(int left, int right, int lower, int upper,
                       long gap, int comparison, int distinctSoFar) { }

    public static int distinctCount(int[] values, long distance) {
        return scan(sorted(values, distance), distance, null, null);
    }

    public static List<ValuePair> distinctPairs(int[] values, long distance) {
        int[] a = sorted(values, distance);
        List<ValuePair> pairs = new ArrayList<>();
        scan(a, distance, pairs, null);
        return List.copyOf(pairs);
    }

    /** One row per inspected pair, before its move. No initial/final rows. */
    public static List<Step> traceDistinct(int[] values, long distance) {
        Objects.requireNonNull(values, "values");
        requireDistance(distance);
        if (values.length > 64) {
            throw new IllegalArgumentException("trace supports at most 64 values");
        }
        int[] a = values.clone();
        Arrays.sort(a);
        List<Step> steps = new ArrayList<>();
        scan(a, distance, null, steps);
        return List.copyOf(steps);
    }

    private static int scan(int[] a, long distance, List<ValuePair> pairs,
                            List<Step> steps) {
        int left = 0;
        int right = 1;
        int count = 0;
        while (right < a.length) {
            if (right <= left) {
                right = left + 1;
                continue;
            }
            long gap = (long) a[right] - a[left];
            int comparison = Long.compare(gap, distance);
            if (comparison == 0) {
                count++;
                if (pairs != null) pairs.add(new ValuePair(a[left], a[right]));
            }
            if (steps != null) {
                steps.add(new Step(left, right, a[left], a[right],
                        gap, comparison, count));
            }
            if (comparison < 0) {
                right++;
            } else {
                // This lower value is either too small or already counted.
                int old = a[left];
                while (left < a.length && a[left] == old) left++;
            }
        }
        return count;
    }

    public static long indexPairCount(int[] values, long distance) {
        int[] a = sorted(values, distance);
        if (distance == 0) {
            long count = 0;
            for (int start = 0; start < a.length;) {
                int end = runEnd(a, start);
                long length = end - start;
                count += length * (length - 1) / 2;
                start = end;
            }
            return count;
        }
        long count = 0;
        int left = 0;
        int right = 1;
        while (right < a.length) {
            if (right <= left) {
                right = left + 1;
                continue;
            }
            long gap = (long) a[right] - a[left];
            if (gap < distance) {
                right = runEnd(a, right);
            } else if (gap > distance) {
                left = runEnd(a, left);
            } else {
                int nextLeft = runEnd(a, left);
                int nextRight = runEnd(a, right);
                count += (long) (nextLeft - left) * (nextRight - right);
                left = nextLeft;
                right = nextRight;
            }
        }
        return count;
    }

    public static long quadraticIndexPairCount(int[] values, long distance) {
        Objects.requireNonNull(values, "values");
        requireDistance(distance);
        long count = 0;
        for (int i = 0; i < values.length; i++) {
            for (int j = i + 1; j < values.length; j++) {
                if (Math.abs((long) values[i] - values[j]) == distance) count++;
            }
        }
        return count;
    }

    public static int quadraticDistinctCount(int[] values, long distance) {
        Objects.requireNonNull(values, "values");
        requireDistance(distance);
        Set<ValuePair> found = new HashSet<>();
        for (int i = 0; i < values.length; i++) {
            for (int j = i + 1; j < values.length; j++) {
                if (Math.abs((long) values[i] - values[j]) == distance) {
                    found.add(new ValuePair(Math.min(values[i], values[j]),
                            Math.max(values[i], values[j])));
                }
            }
        }
        return found.size();
    }

    public static long atMostCount(int[] values, long distance) {
        return countAtMostSorted(sorted(values, distance), distance);
    }

    /** Rank is one-based over index pairs, including duplicate distances. */
    public static long kthDistance(int[] values, long rank) {
        Objects.requireNonNull(values, "values");
        long total = (long) values.length * (values.length - 1) / 2;
        if (rank < 1 || rank > total) {
            throw new IllegalArgumentException("rank must identify an index pair");
        }
        int[] a = values.clone();
        Arrays.sort(a);
        long low = 0;
        long high = (long) a[a.length - 1] - a[0];
        while (low < high) {
            long middle = low + (high - low) / 2;
            if (countAtMostSorted(a, middle) >= rank) high = middle;
            else low = middle + 1;
        }
        return low;
    }

    private static long countAtMostSorted(int[] a, long distance) {
        int left = 0;
        long count = 0;
        for (int right = 0; right < a.length; right++) {
            while ((long) a[right] - a[left] > distance) left++;
            count += right - left;
        }
        return count;
    }

    private static int runEnd(int[] a, int start) {
        int end = start + 1;
        while (end < a.length && a[end] == a[start]) end++;
        return end;
    }

    private static int[] sorted(int[] values, long distance) {
        Objects.requireNonNull(values, "values");
        requireDistance(distance);
        int[] a = values.clone();
        Arrays.sort(a);
        return a;
    }

    private static void requireDistance(long distance) {
        if (distance < 0) throw new IllegalArgumentException("negative distance");
    }
}
