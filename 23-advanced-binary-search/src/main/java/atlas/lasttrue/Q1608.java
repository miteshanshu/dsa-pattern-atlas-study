package atlas.lasttrue;

import atlas.boundary.BoundarySearch;
import java.util.Arrays;

/**
 * 1608. Special Array With X Elements Greater Than or Equal X.
 *
 * <p>For a candidate x the count of entries at least x falls as x rises while x itself rises, so the count
 * minus x strictly falls and at most one x can make them equal. The largest x whose count still reaches x is
 * the only candidate worth checking, which is the last true of that predicate over the candidates nought to
 * the number of entries.
 */
public final class Q1608 {
    private Q1608() { }

    public static int specialArray(int[] nums) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int n = sorted.length;
        int x = LastTrue.lastTrue(0, n, candidate -> n - BoundarySearch.firstAtLeast(sorted, candidate) >= candidate);
        if (x < 0) {
            return -1;
        }
        return n - BoundarySearch.firstAtLeast(sorted, x) == x ? x : -1;
    }
}
