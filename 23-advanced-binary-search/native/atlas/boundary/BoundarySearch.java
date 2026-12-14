package atlas.boundary;

import java.util.function.IntPredicate;

/**
 * The two readings of one boundary in a range of candidates.
 *
 * <p>A predicate over the candidates is monotone when every candidate on one side of the boundary answers
 * the same way and every candidate on the other side answers the other way. The boundary is then reported
 * either as the first candidate that answers true or as the last candidate that answers false, and the two
 * readings differ by exactly one. Each reading carries its own sentinel for a range that holds no such
 * candidate: one past the top for the first true, one below the bottom for the last false.
 *
 * <p>The middle is the low end plus half the difference, never the sum of the ends halved, because the sum
 * overflows once both ends are large.
 */
public final class BoundarySearch {
    private BoundarySearch() { }

    /** Smallest x in [low, high] whose predicate answers true, or high + 1 when none does. */
    public static int firstTrue(int low, int high, IntPredicate predicate) {
        int lo = low;
        int hi = high;
        int answer = high + 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (predicate.test(mid)) {
                answer = mid;
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }
        return answer;
    }

    /** Largest x in [low, high] whose predicate answers false, or low - 1 when none does. */
    public static int lastFalse(int low, int high, IntPredicate predicate) {
        int lo = low;
        int hi = high;
        int answer = low - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (predicate.test(mid)) {
                hi = mid - 1;
            } else {
                answer = mid;
                lo = mid + 1;
            }
        }
        return answer;
    }

    /** First index whose value is at least the target, or values.length when every value is smaller. */
    public static int firstAtLeast(int[] values, int target) {
        return firstTrue(0, values.length - 1, i -> values[i] >= target);
    }

    /** Last index whose value is below the target, or -1 when no value is smaller. */
    public static int lastBelow(int[] values, int target) {
        return lastFalse(0, values.length - 1, i -> values[i] >= target);
    }

    /** How many entries equal the target, read as the distance between the two boundaries. */
    public static int countEqual(int[] values, int target) {
        int first = firstAtLeast(values, target);
        int after = firstTrue(0, values.length - 1, i -> values[i] > target);
        return after - first;
    }
}
