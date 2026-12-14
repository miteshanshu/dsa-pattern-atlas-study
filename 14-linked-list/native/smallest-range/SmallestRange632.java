package atlas.mergek;

import java.util.List;
import java.util.PriorityQueue;

/**
 * Practice 632: the smallest range that holds at least one value from every list.
 * One head per list sits in a min heap and the current maximum is carried alongside it.
 */
public final class SmallestRange632 {
    private SmallestRange632() {
    }

    private static final class Entry implements Comparable<Entry> {
        final int value;
        final int list;
        final int index;

        Entry(int value, int list, int index) {
            this.value = value;
            this.list = list;
            this.index = index;
        }

        @Override
        public int compareTo(Entry other) {
            return Integer.compare(value, other.value);
        }
    }

    public static int[] smallestRange(List<int[]> lists) {
        PriorityQueue<Entry> frontier = new PriorityQueue<>();
        int maximum = Integer.MIN_VALUE;
        for (int list = 0; list < lists.size(); list++) {
            int[] values = lists.get(list);
            if (values.length == 0) {
                return new int[0];
            }
            frontier.add(new Entry(values[0], list, 0));
            maximum = Math.max(maximum, values[0]);
        }
        int bestLow = frontier.peek().value;
        int bestHigh = maximum;
        while (true) {
            Entry smallest = frontier.poll();
            int[] values = lists.get(smallest.list);
            int next = smallest.index + 1;
            if (next == values.length) {
                break;
            }
            frontier.add(new Entry(values[next], smallest.list, next));
            maximum = Math.max(maximum, values[next]);
            int low = frontier.peek().value;
            if (maximum - low < bestHigh - bestLow) {
                bestLow = low;
                bestHigh = maximum;
            }
        }
        return new int[]{bestLow, bestHigh};
    }
}
