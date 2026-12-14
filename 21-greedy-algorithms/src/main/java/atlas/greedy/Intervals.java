package atlas.greedy;

import java.util.Arrays;

/**
 * Keeps the most intervals that do not overlap, and counts the fewest points that stab every
 * interval.
 *
 * <p>One pass answers both questions: sort the intervals by the time each one ends and walk them
 * once, remembering the last end that was kept. Keeping the interval that ends earliest is safe
 * because it leaves at least as much room for the rest as any other choice, and a later interval may
 * start exactly when the kept one ends, so a pair that only touches is not a clash.</p>
 *
 * <p>The stabbing reading walks the same order and keeps the last point it placed. An interval whose
 * start is past that point needs a new point, and the new point goes at the interval's end, because
 * an interval that starts exactly at the point is already covered.</p>
 */
public final class Intervals {

    private Intervals() {
    }

    /** A count of what a reading kept, with the number of intervals it looked at. */
    public static final class Run {

        private final int value;
        private final int steps;

        Run(int value, int steps) {
            this.value = value;
            this.steps = steps;
        }

        /** How many intervals were kept, or how many points were placed. */
        public int value() {
            return value;
        }

        /** How many intervals the reading looked at. */
        public int steps() {
            return steps;
        }
    }

    /** Sorts by the end and keeps every interval that starts at or after the last kept end. */
    public static Run keep(int[][] intervals) {
        int[][] byEnd = intervals.clone();
        Arrays.sort(byEnd, (one, other) -> Integer.compare(one[1], other[1]));
        long lastEnd = Long.MIN_VALUE;
        int kept = 0;
        int steps = 0;
        for (int[] interval : byEnd) {
            steps++;
            if (interval[0] >= lastEnd) {
                kept++;
                lastEnd = interval[1];
            }
        }
        return new Run(kept, steps);
    }

    /** How many intervals have to go so the rest do not overlap. */
    public static int removals(int[][] intervals) {
        return intervals.length - keep(intervals).value();
    }

    /** Sorts by the end and puts a point at the end of every interval the last point misses. */
    public static Run points(int[][] intervals) {
        int[][] byEnd = intervals.clone();
        Arrays.sort(byEnd, (one, other) -> Integer.compare(one[1], other[1]));
        long lastPoint = Long.MIN_VALUE;
        int placed = 0;
        int steps = 0;
        for (int[] interval : byEnd) {
            steps++;
            if (interval[0] > lastPoint) {
                placed++;
                lastPoint = interval[1];
            }
        }
        return new Run(placed, steps);
    }

    /** Tries every subset of the intervals, for checking the keeping pass on small inputs. */
    public static int bruteKeep(int[][] intervals) {
        int best = 0;
        for (int mask = 0; mask < (1 << intervals.length); mask++) {
            int count = Integer.bitCount(mask);
            if (count > best && independent(intervals, mask)) {
                best = count;
            }
        }
        return best;
    }

    /** Tries every subset of the endpoints as the points to place, for checking the stabbing pass. */
    public static int brutePoints(int[][] intervals) {
        if (intervals.length == 0) {
            return 0;
        }
        int[] candidates = new int[2 * intervals.length];
        for (int i = 0; i < intervals.length; i++) {
            candidates[2 * i] = intervals[i][0];
            candidates[2 * i + 1] = intervals[i][1];
        }
        int best = intervals.length;
        for (int mask = 0; mask < (1 << candidates.length); mask++) {
            int count = Integer.bitCount(mask);
            if (count >= best || !stabsEvery(intervals, candidates, mask)) {
                continue;
            }
            best = count;
        }
        return best;
    }

    private static boolean independent(int[][] intervals, int mask) {
        for (int i = 0; i < intervals.length; i++) {
            if ((mask & (1 << i)) == 0) {
                continue;
            }
            for (int j = i + 1; j < intervals.length; j++) {
                if ((mask & (1 << j)) != 0 && clash(intervals[i], intervals[j])) {
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean clash(int[] one, int[] other) {
        return one[0] < other[1] && other[0] < one[1];
    }

    private static boolean stabsEvery(int[][] intervals, int[] candidates, int mask) {
        for (int[] interval : intervals) {
            boolean hit = false;
            for (int k = 0; k < candidates.length; k++) {
                if ((mask & (1 << k)) != 0 && candidates[k] >= interval[0]
                        && candidates[k] <= interval[1]) {
                    hit = true;
                    break;
                }
            }
            if (!hit) {
                return false;
            }
        }
        return true;
    }
}
