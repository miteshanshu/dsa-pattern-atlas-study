package atlas.greedy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Picks the fewest points so that every interval holds at least two of them, sorting on the right end.
 *
 * <p>Sorting on the right end and, for equal right ends, on the left end descending means each interval is
 * handled after every interval that ends before it. A point that served an earlier interval is worth keeping,
 * so the reading counts how many chosen points already fall inside the current interval and adds the largest
 * points it still needs, which are the interval's own right end and the values just below it.</p>
 */
public final class Q757 {

    private Q757() {
    }

    /** The fewest points so that every interval holds at least two. */
    public static int intersectionSizeTwo(int[][] intervals) {
        int[][] sorted = Arrays.copyOf(intervals, intervals.length);
        Arrays.sort(sorted, (a, b) -> a[1] != b[1] ? Integer.compare(a[1], b[1]) : Integer.compare(b[0], a[0]));
        List<Integer> chosen = new ArrayList<>();
        for (int[] interval : sorted) {
            int start = interval[0];
            int end = interval[1];
            int inside = 0;
            for (int point : chosen) {
                if (point >= start && point <= end) {
                    inside++;
                }
            }
            int candidate = end;
            while (inside < 2 && candidate >= start) {
                if (!chosen.contains(candidate)) {
                    chosen.add(candidate);
                    inside++;
                }
                candidate--;
            }
        }
        return chosen.size();
    }

    /** The same count by trying every subset of the candidate points. Only for small inputs. */
    public static int brute(int[][] intervals) {
        List<Integer> candidates = new ArrayList<>();
        for (int[] interval : intervals) {
            if (!candidates.contains(interval[1])) {
                candidates.add(interval[1]);
            }
            if (!candidates.contains(interval[1] - 1)) {
                candidates.add(interval[1] - 1);
            }
        }
        int n = candidates.size();
        int best = Integer.MAX_VALUE;
        for (int mask = 0; mask < (1 << n); mask++) {
            int count = Integer.bitCount(mask);
            if (count >= best) {
                continue;
            }
            boolean ok = true;
            for (int[] interval : intervals) {
                int inside = 0;
                for (int i = 0; i < n; i++) {
                    if ((mask & (1 << i)) != 0) {
                        int point = candidates.get(i);
                        if (point >= interval[0] && point <= interval[1]) {
                            inside++;
                        }
                    }
                }
                if (inside < 2) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                best = count;
            }
        }
        return best;
    }
}
