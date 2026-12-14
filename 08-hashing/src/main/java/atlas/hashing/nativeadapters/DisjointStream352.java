package atlas.hashing.nativeadapters;

import java.util.Map;
import java.util.TreeMap;

public class DisjointStream352 {
    private final TreeMap<Integer,Integer> intervals = new TreeMap<>();

    public DisjointStream352() {}

    public void addNum(int value) {
        if (value < 0 || value > 10_000) throw new IllegalArgumentException("value outside official domain");
        Map.Entry<Integer,Integer> left = intervals.floorEntry(value);
        if (left != null && left.getValue() >= value) return;
        Map.Entry<Integer,Integer> right = intervals.ceilingEntry(value);
        boolean joinsLeft = left != null && (long) left.getValue() + 1 == value;
        boolean joinsRight = right != null && (long) value + 1 == right.getKey();
        if (joinsLeft && joinsRight) {
            intervals.put(left.getKey(), right.getValue());
            intervals.remove(right.getKey());
        } else if (joinsLeft) {
            intervals.put(left.getKey(), value);
        } else if (joinsRight) {
            intervals.remove(right.getKey());
            intervals.put(value, right.getValue());
        } else {
            intervals.put(value, value);
        }
    }

    public int[][] getIntervals() {
        int[][] result = new int[intervals.size()][2];
        int i = 0;
        for (Map.Entry<Integer,Integer> interval : intervals.entrySet()) {
            result[i][0] = interval.getKey();
            result[i++][1] = interval.getValue();
        }
        return result;
    }
}
