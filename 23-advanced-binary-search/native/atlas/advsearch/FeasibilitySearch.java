package atlas.advsearch;

import java.util.function.IntPredicate;

/**
 * The row's own reading of binary search on the answer: one predicate over the candidates, and a
 * halving walk that finds the boundary where the predicate turns true.
 */
public final class FeasibilitySearch {

    private FeasibilitySearch() {
    }

    /**
     * The smallest x in [low, high] whose predicate is true, or high + 1 when no value is feasible.
     * The predicate must be monotone: once it is true at some x it stays true above x.
     */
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

    /**
     * The largest x in [low, high] whose predicate is true, or low - 1 when no value is feasible.
     * The predicate must be monotone: once it is false at some x it stays false above x.
     */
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

    /** The probes one search over [low, high] can make at most: one per halving of the width, plus the last one. */
    public static int probesNeeded(int low, int high) {
        int width = high - low + 1;
        int probes = 0;
        while (width > 1) {
            width = width / 2;
            probes++;
        }
        return probes + 1;
    }
}
