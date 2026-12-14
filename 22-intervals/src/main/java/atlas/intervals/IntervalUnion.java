package atlas.intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Merges a list of half-open intervals into the pieces their union covers, and reads the covered length off those
 * pieces.
 *
 * <p>Sorting on the left end puts every interval that could join the current piece next to it, so one scan is enough:
 * an interval that starts at or before the current piece ends extends it, and one that starts later begins a new
 * piece.</p>
 *
 * <p>The same length can be read without building the pieces, by sorting the starts and the ends apart and pairing them
 * by position, which is the reading the first row of this chapter uses.</p>
 */
public final class IntervalUnion {

    private IntervalUnion() {
    }

    /** The pieces the union covers, sorted and disjoint. */
    public static List<int[]> mergeUnion(int[][] intervals) {
        List<int[]> pieces = new ArrayList<>();
        if (intervals.length == 0) {
            return pieces;
        }
        int[][] sorted = new int[intervals.length][];
        for (int i = 0; i < intervals.length; i++) {
            sorted[i] = new int[] {intervals[i][0], intervals[i][1]};
        }
        Arrays.sort(sorted, (a, b) -> Integer.compare(a[0], b[0]));
        int[] current = new int[] {sorted[0][0], sorted[0][1]};
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i][0] <= current[1]) {
                current[1] = Math.max(current[1], sorted[i][1]);
            } else {
                pieces.add(current);
                current = new int[] {sorted[i][0], sorted[i][1]};
            }
        }
        pieces.add(current);
        return pieces;
    }

    /** The total length the intervals cover. */
    public static int unionLength(int[][] intervals) {
        int total = 0;
        for (int[] piece : mergeUnion(intervals)) {
            total += piece[1] - piece[0];
        }
        return total;
    }

    /** The same length from the starts and the ends sorted apart and paired by position. */
    public static int unionLengthByPairing(int[][] intervals) {
        if (intervals.length == 0) {
            return 0;
        }
        int[] starts = new int[intervals.length];
        int[] ends = new int[intervals.length];
        for (int i = 0; i < intervals.length; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);
        int total = 0;
        int open = 0;
        int pieceStart = starts[0];
        for (int i = 0; i < starts.length; i++) {
            if (open == 0) {
                pieceStart = starts[i];
            }
            open++;
            if (i == starts.length - 1 || ends[i] <= starts[i + 1]) {
                total += ends[i] - pieceStart;
                open = 0;
            }
        }
        return total;
    }

    /** How many disjoint pieces the union has. */
    public static int pieceCount(int[][] intervals) {
        return mergeUnion(intervals).size();
    }

    /** The gaps between the pieces, as pairs of the moment one piece ends and the next begins. */
    public static List<int[]> gaps(int[][] intervals) {
        List<int[]> pieces = mergeUnion(intervals);
        List<int[]> gaps = new ArrayList<>();
        for (int i = 1; i < pieces.size(); i++) {
            gaps.add(new int[] {pieces.get(i - 1)[1], pieces.get(i)[0]});
        }
        return gaps;
    }
}
