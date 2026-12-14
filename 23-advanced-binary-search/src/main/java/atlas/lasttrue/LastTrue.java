package atlas.lasttrue;

import java.util.function.IntPredicate;

/**
 * The mirror of the previous row: a predicate that answers true and then false.
 *
 * <p>When the true candidates are a prefix of the range and the false ones are the rest, the boundary can be
 * read as the last candidate that answers true or as the first candidate that answers false, and the two
 * readings are neighbours. Each carries its own sentinel for a range that holds no such candidate: one below
 * the bottom for the last true, one past the top for the first false.
 */
public final class LastTrue {
    private LastTrue() { }

    /** Largest x in [low, high] whose predicate answers true, or low - 1 when none does. */
    public static int lastTrue(int low, int high, IntPredicate predicate) {
        int lo = low;
        int hi = high;
        int answer = low - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (predicate.test(mid)) {
                answer = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return answer;
    }

    /** Smallest x in [low, high] whose predicate answers false, or high + 1 when none does. */
    public static int firstFalse(int low, int high, IntPredicate predicate) {
        int lo = low;
        int hi = high;
        int answer = high + 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (predicate.test(mid)) {
                lo = mid + 1;
            } else {
                answer = mid;
                hi = mid - 1;
            }
        }
        return answer;
    }

    /** Last index whose value is at most the target, or -1 when every value is larger. */
    public static int lastAtMost(int[] values, int target) {
        return lastTrue(0, values.length - 1, i -> values[i] <= target);
    }

    /** How many entries are at most the target, read from that boundary. */
    public static int countAtMost(int[] values, int target) {
        return lastAtMost(values, target) + 1;
    }
}
