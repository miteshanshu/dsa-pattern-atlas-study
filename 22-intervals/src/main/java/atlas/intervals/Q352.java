package atlas.intervals;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * LeetCode 352 Data Stream as Disjoint Intervals: numbers arrive one at a time and the
 * disjoint intervals seen so far are read back on demand.
 *
 * <p>A sorted map keyed by the start of each interval keeps the set ordered, and a new number
 * joins its left and right neighbours when they touch it, which keeps the intervals merged
 * without ever rescanning the whole set.
 */
public final class Q352 {

    private final TreeMap<Integer, Integer> byStart = new TreeMap<>();

    /** Add a number to the stream, joining the intervals that touch it. */
    public void addNum(int value) {
        if (byStart.containsKey(value)) {
            return;
        }
        Map.Entry<Integer, Integer> left = byStart.floorEntry(value);
        if (left != null && value <= left.getValue()) {
            return;
        }
        Map.Entry<Integer, Integer> right = byStart.ceilingEntry(value);
        boolean joinsLeft = left != null && left.getValue() + 1 == value;
        boolean joinsRight = right != null && right.getKey() - 1 == value;
        if (joinsLeft && joinsRight) {
            byStart.put(left.getKey(), right.getValue());
            byStart.remove(right.getKey());
        } else if (joinsLeft) {
            byStart.put(left.getKey(), value);
        } else if (joinsRight) {
            byStart.remove(right.getKey());
            byStart.put(value, right.getValue());
        } else {
            byStart.put(value, value);
        }
    }

    /** The disjoint intervals seen so far, in order. */
    public int[][] getIntervals() {
        List<int[]> out = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : byStart.entrySet()) {
            out.add(new int[] {entry.getKey(), entry.getValue()});
        }
        return out.toArray(new int[0][]);
    }
}
