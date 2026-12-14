package atlas.intervals;

import java.util.Arrays;
import java.util.Comparator;

/**
 * Coverage expansion: the fewest steps to reach a target, and the fewest ranges whose union covers
 * a target.
 *
 * <p>Both readings grow one covered stretch at a time. On an array every index reachable in one
 * step is a range, and the next round is the union of the ranges those indexes offer, so the rounds
 * are contiguous and a walk that keeps the end of its round and the furthest reach counts them. On
 * a list of ranges the covered stretch starts at zero and grows with the range that starts at or
 * before its end and reaches furthest, and a round that cannot extend the stretch means the target
 * cannot be covered.
 */
public final class CoverageJump {

    private CoverageJump() {
    }

    /** Fewest jumps from index zero to the last index, or -1 when it cannot be reached. */
    public static int minJumps(int[] jumps) {
        if (jumps == null || jumps.length == 0) {
            return -1;
        }
        int last = jumps.length - 1;
        if (last == 0) {
            return 0;
        }
        int end = 0;
        int furthest = 0;
        int count = 0;
        for (int at = 0; at < last; at++) {
            int landing = at + jumps[at];
            if (landing > furthest) {
                furthest = landing;
            }
            if (at == end) {
                count++;
                end = furthest;
                if (end >= last) {
                    return count;
                }
                if (end == at) {
                    return -1;
                }
            }
        }
        return -1;
    }

    /** The last index each round reaches, the first entry being the start index. */
    public static int[] levelEnds(int[] jumps) {
        if (jumps == null || jumps.length == 0) {
            return new int[] {0};
        }
        int last = jumps.length - 1;
        int[] ends = new int[jumps.length + 1];
        int kept = 0;
        ends[kept++] = 0;
        int end = 0;
        int furthest = 0;
        for (int at = 0; at < last; at++) {
            int landing = at + jumps[at];
            if (landing > furthest) {
                furthest = landing;
            }
            if (at == end) {
                if (furthest <= at) {
                    break;
                }
                ends[kept++] = Math.min(furthest, last);
                end = furthest;
                if (end >= last) {
                    break;
                }
            }
        }
        return Arrays.copyOf(ends, kept);
    }

    /** The furthest index anything in the array reaches, which answers reachability only. */
    public static int furthestReach(int[] jumps) {
        if (jumps == null || jumps.length == 0) {
            return -1;
        }
        int last = jumps.length - 1;
        int reach = 0;
        for (int at = 0; at <= last; at++) {
            if (at > reach) {
                break;
            }
            reach = Math.max(reach, at + jumps[at]);
            if (reach >= last) {
                return last;
            }
        }
        return Math.min(reach, last);
    }

    /** Fewest ranges whose union covers [0, target], or -1 when a gap stops the stretch. */
    public static int minClips(int[][] ranges, int target) {
        if (target <= 0) {
            return 0;
        }
        if (ranges == null || ranges.length == 0) {
            return -1;
        }
        int[][] sorted = new int[ranges.length][];
        for (int i = 0; i < ranges.length; i++) {
            sorted[i] = new int[] {Math.max(0, ranges[i][0]), Math.min(ranges[i][1], target)};
        }
        Arrays.sort(sorted, Comparator.comparingInt(a -> a[0]));
        int covered = 0;
        int count = 0;
        int at = 0;
        while (covered < target) {
            int best = covered;
            while (at < sorted.length && sorted[at][0] <= covered) {
                if (sorted[at][1] > best) {
                    best = sorted[at][1];
                }
                at++;
            }
            if (best <= covered) {
                return -1;
            }
            covered = best;
            count++;
        }
        return count;
    }

    /** Total length the union of the half-open ranges covers. */
    public static int coveredLength(int[][] ranges) {
        if (ranges == null || ranges.length == 0) {
            return 0;
        }
        int[][] sorted = new int[ranges.length][];
        for (int i = 0; i < ranges.length; i++) {
            sorted[i] = new int[] {ranges[i][0], ranges[i][1]};
        }
        Arrays.sort(sorted, Comparator.comparingInt(a -> a[0]));
        int total = 0;
        int start = sorted[0][0];
        int end = sorted[0][1];
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i][0] > end) {
                total += end - start;
                start = sorted[i][0];
                end = sorted[i][1];
            } else if (sorted[i][1] > end) {
                end = sorted[i][1];
            }
        }
        return total + end - start;
    }
}
