package atlas.greedy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Counts the fewest forward jumps that reach the end, by expanding the range of reachable indexes one level
 * at a time.
 *
 * <p>Every index reachable in one jump is inside a stretch that begins right after the first index, and
 * everything reachable in two jumps is the union of the stretches those indexes offer, which is again a
 * stretch. So the reachable indexes fall into levels, each level is one contiguous range, and the number of
 * jumps is the number of levels. The reading walks the array once, keeping the end of the level it is in and
 * the furthest index the level can reach, and closes a level when the walk arrives at its end.</p>
 *
 * <p>Tracking only the furthest reach, which is what the previous row's reading does, answers whether the end
 * can be reached but not how many jumps it takes: the count needs the level boundaries, and the boundaries are
 * what the walk keeps.</p>
 */
public final class RangeExpansion {

    private RangeExpansion() {
    }

    /** The fewest jumps, whether the end was reached, and how many indexes the walk read. */
    public static final class Run {

        private final boolean reached;
        private final int jumps;
        private final int steps;

        Run(boolean reached, int jumps, int steps) {
            this.reached = reached;
            this.jumps = jumps;
            this.steps = steps;
        }

        /** Whether the last index can be reached at all. */
        public boolean reached() {
            return reached;
        }

        /** The fewest jumps that reach the last index, or minus one when it cannot be reached. */
        public int jumps() {
            return jumps;
        }

        /** How many indexes the walk read. */
        public int steps() {
            return steps;
        }
    }

    /** Walks the array once, closing a level whenever the walk arrives at the end of the current one. */
    public static Run minJumps(int[] jumps) {
        if (jumps.length <= 1) {
            return new Run(true, 0, 0);
        }
        int last = jumps.length - 1;
        int levels = 0;
        int end = 0;
        int furthest = 0;
        int steps = 0;
        for (int at = 0; at < last; at++) {
            steps++;
            int landing = at + jumps[at];
            if (landing > furthest) {
                furthest = landing;
            }
            if (at == end) {
                levels++;
                end = furthest;
                if (end >= last) {
                    return new Run(true, levels, steps);
                }
                if (end == at) {
                    return new Run(false, -1, steps);
                }
            }
        }
        return new Run(end >= last, end >= last ? levels : -1, steps);
    }

    /** The ranges of indexes reachable in zero jumps, one jump, two jumps and so on. */
    public static List<int[]> levels(int[] jumps) {
        List<int[]> ranges = new ArrayList<>();
        if (jumps.length == 0) {
            return ranges;
        }
        int start = 0;
        int end = 0;
        while (true) {
            ranges.add(new int[] {start, Math.min(end, jumps.length - 1)});
            if (end >= jumps.length - 1) {
                return ranges;
            }
            int furthest = end;
            for (int at = start; at <= end; at++) {
                int landing = at + jumps[at];
                if (landing > furthest) {
                    furthest = landing;
                }
            }
            if (furthest == end) {
                return ranges;
            }
            start = end + 1;
            end = furthest;
        }
    }

    /** The fewest jumps from every index by trying every jump from every index, for small inputs. */
    public static int brute(int[] jumps) {
        int size = jumps.length;
        int[] best = new int[size];
        Arrays.fill(best, Integer.MAX_VALUE);
        best[0] = 0;
        for (int at = 0; at < size; at++) {
            if (best[at] == Integer.MAX_VALUE) {
                continue;
            }
            int limit = Math.min(size - 1, at + jumps[at]);
            for (int to = at + 1; to <= limit; to++) {
                if (best[at] + 1 < best[to]) {
                    best[to] = best[at] + 1;
                }
            }
        }
        return best[size - 1] == Integer.MAX_VALUE ? -1 : best[size - 1];
    }
}
