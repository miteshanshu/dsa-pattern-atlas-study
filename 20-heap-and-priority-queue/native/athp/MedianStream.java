package atlas.athp;

import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * Keeps the median of a stream of values with two heaps facing each other.
 *
 * <p>The smaller half of the values sits in a max heap and the larger half in a min heap, so the two
 * fronts are the values either side of the middle. A new value goes into one of them and the two are
 * balanced until their counts differ by at most one, which leaves the median at the front of the max
 * heap, or the mean of the two fronts when the count is even. The sorted-insertion reading beside it
 * keeps the values in one sorted array, which makes the median a read and every add a shift.</p>
 */
public final class MedianStream {

    private final PriorityQueue<Integer> lower = new PriorityQueue<>(Comparator.reverseOrder());
    private final PriorityQueue<Integer> upper = new PriorityQueue<>();
    private int adds;
    private int pushes;
    private int moves;

    /** Adds a value to the stream. */
    public void add(int value) {
        adds++;
        lower.add(value);
        pushes++;
        if (!upper.isEmpty() && lower.peek() > upper.peek()) {
            upper.add(lower.poll());
            pushes++;
            moves++;
        }
        while (lower.size() > upper.size() + 1) {
            upper.add(lower.poll());
            pushes++;
            moves++;
        }
        while (upper.size() > lower.size()) {
            lower.add(upper.poll());
            pushes++;
            moves++;
        }
    }

    /** The median of everything added so far. */
    public double median() {
        if (adds == 0) {
            throw new IllegalStateException("no values yet");
        }
        if (lower.size() > upper.size()) {
            return lower.peek();
        }
        return (lower.peek() + upper.peek()) / 2.0;
    }

    /** How many values were added. */
    public int adds() {
        return adds;
    }

    /** How many values entered one of the two heaps. */
    public int pushes() {
        return pushes;
    }

    /** How many values moved from one heap to the other. */
    public int moves() {
        return moves;
    }

    /** The sorted-insertion reading: one array kept in order, so an add shifts and a median is a read. */
    public static final class Sorted {

        private int[] values = new int[4];
        private int size;
        private int shifts;

        /** Adds a value by finding its place and shifting the larger values right. */
        public void add(int value) {
            if (size == values.length) {
                values = java.util.Arrays.copyOf(values, size * 2);
            }
            int at = size;
            while (at > 0 && values[at - 1] > value) {
                values[at] = values[at - 1];
                shifts++;
                at--;
            }
            values[at] = value;
            size++;
        }

        /** The median of everything added so far. */
        public double median() {
            if (size == 0) {
                throw new IllegalStateException("no values yet");
            }
            if (size % 2 == 1) {
                return values[size / 2];
            }
            return (values[size / 2 - 1] + values[size / 2]) / 2.0;
        }

        /** How many places a value was shifted to make room. */
        public int shifts() {
            return shifts;
        }
    }
}
