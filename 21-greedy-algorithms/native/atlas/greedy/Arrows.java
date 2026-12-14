package atlas.greedy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Finds the fewest arrows that burst a set of balloons, where a balloon is the closed interval it covers.
 *
 * <p>Sorting the balloons by their right end makes the greedy choice forced. The balloon that ends first has to be
 * hit somewhere inside it, and shooting at its right end hits every balloon that starts no later than that end, so
 * no other point inside it can do better. That one shot removes all of those balloons, and the same argument
 * applies to what is left.</p>
 *
 * <p>The second reading counts instead of choosing. Balloons that share no point cannot share an arrow, so any set
 * of pairwise disjoint balloons needs one arrow each, and the largest such set has exactly as many members as the
 * number of arrows needed, which is the same number the scan returns. Counting that set is a second end-sorted
 * pass. The search over every set of points is the check.</p>
 */
public final class Arrows {

    private Arrows() {
    }

    /** The fewest arrows that burst every balloon, from the end-sorted scan. */
    public static int minArrows(int[][] points) {
        int[][] sorted = copy(points);
        Arrays.sort(sorted, (a, b) -> a[1] != b[1] ? Integer.compare(a[1], b[1]) : Integer.compare(a[0], b[0]));
        int arrows = 0;
        long lastShot = Long.MIN_VALUE;
        for (int[] balloon : sorted) {
            if (balloon[0] > lastShot) {
                arrows++;
                lastShot = balloon[1];
            }
        }
        return arrows;
    }

    /** The x positions the end-sorted scan shoots at, in order. */
    public static List<Integer> shotPoints(int[][] points) {
        int[][] sorted = copy(points);
        Arrays.sort(sorted, (a, b) -> a[1] != b[1] ? Integer.compare(a[1], b[1]) : Integer.compare(a[0], b[0]));
        List<Integer> shots = new ArrayList<>();
        long lastShot = Long.MIN_VALUE;
        for (int[] balloon : sorted) {
            if (balloon[0] > lastShot) {
                lastShot = balloon[1];
                shots.add(balloon[1]);
            }
        }
        return shots;
    }

    /** The same count, as the longest chain of balloons that share no point, from a table over the sorted ends. */
    public static int minArrowsByChain(int[][] points) {
        int[][] sorted = copy(points);
        Arrays.sort(sorted, (a, b) -> a[1] != b[1] ? Integer.compare(a[1], b[1]) : Integer.compare(a[0], b[0]));
        int n = sorted.length;
        int[] best = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            int start = sorted[i - 1][0];
            int lo = 0;
            int hi = i - 1;
            while (lo < hi) {
                int mid = (lo + hi + 1) / 2;
                if (sorted[mid - 1][1] < start) {
                    lo = mid;
                } else {
                    hi = mid - 1;
                }
            }
            best[i] = Math.max(best[i - 1], 1 + best[lo]);
        }
        return best[n];
    }

    /** The fewest arrows, by trying every point inside the first balloon left unhit. */
    public static int brute(int[][] points) {
        if (points.length == 0) {
            return 0;
        }
        return search(points, 0, new HashMap<>());
    }

    private static int search(int[][] points, int hit, Map<Integer, Integer> memo) {
        int all = (1 << points.length) - 1;
        if (hit == all) {
            return 0;
        }
        Integer seen = memo.get(hit);
        if (seen != null) {
            return seen;
        }
        int first = 0;
        while ((hit & (1 << first)) != 0) {
            first++;
        }
        int best = Integer.MAX_VALUE;
        for (int x = points[first][0]; x <= points[first][1]; x++) {
            int next = hit;
            for (int i = 0; i < points.length; i++) {
                if (points[i][0] <= x && x <= points[i][1]) {
                    next |= 1 << i;
                }
            }
            if (next != hit) {
                best = Math.min(best, 1 + search(points, next, memo));
            }
        }
        memo.put(hit, best);
        return best;
    }

    private static int[][] copy(int[][] points) {
        int[][] out = new int[points.length][];
        for (int i = 0; i < points.length; i++) {
            out[i] = new int[] {points[i][0], points[i][1]};
        }
        return out;
    }
}
