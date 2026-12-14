package atlas.reduction;

import java.util.ArrayList;
import java.util.List;

/** Recursive reduction replaces a problem on n items by one item plus the same problem on n - 1 items, or by the same problem on two halves, and combines the returned answers with one step. */
public final class RecursiveReduction {
    /** The largest length accepted, so the call chain stays shallow. */
    public static final int MAX_LENGTH = 2000;

    private RecursiveReduction() { }

    /** The sum of the items: the first item plus the sum of the rest. */
    public static long sum(int[] values) {
        checkLength(values.length);
        return sumFrom(values, 0);
    }

    private static long sumFrom(int[] a, int index) {
        if (index == a.length) return 0;
        return a[index] + sumFrom(a, index + 1);
    }

    /** The sum of the items from position from to position to, both included. */
    public static long sumRange(int[] values, int from, int to) {
        checkLength(values.length);
        if (from < 0 || to >= values.length || from > to + 1) throw new IllegalArgumentException("range must lie inside the array");
        return rangeFrom(values, from, to);
    }

    private static long rangeFrom(int[] a, int from, int to) {
        if (from > to) return 0;
        return a[from] + rangeFrom(a, from + 1, to);
    }

    /** The sum of the items as the sum of two halves, which makes a chain of about log n calls. */
    public static long sumByHalves(int[] values) {
        checkLength(values.length);
        return halves(values, 0, values.length - 1);
    }

    private static long halves(int[] a, int from, int to) {
        if (from > to) return 0;
        if (from == to) return a[from];
        int mid = (from + to) / 2;
        return halves(a, from, mid) + halves(a, mid + 1, to);
    }

    /** The returns of the one-item reduction in the order they happen, as "return i total", where total is the sum of the items from i on. */
    public static List<String> returnTrace(int[] values) {
        checkLength(values.length);
        List<String> events = new ArrayList<>();
        trace(values, 0, events);
        return events;
    }

    private static long trace(int[] a, int index, List<String> events) {
        if (index == a.length) return 0;
        long total = a[index] + trace(a, index + 1, events);
        events.add("return " + index + " " + total);
        return total;
    }

    /** The calls the one-item reduction makes for a length: one for each item and one that stops. */
    public static int callCount(int length) {
        checkLength(length);
        return length + 1;
    }

    /** The calls the halves reduction makes for a length: one for every item, one for every split, and one for an empty array. */
    public static int halvesCallCount(int length) {
        checkLength(length);
        return length == 0 ? 1 : 2 * length - 1;
    }

    /** The most calls waiting at once in the halves reduction for a length. */
    public static int halvesDepth(int length) {
        checkLength(length);
        return depth(length);
    }

    private static int depth(int length) {
        if (length <= 1) return 1;
        return 1 + depth((length + 1) / 2);
    }

    private static void checkLength(int length) {
        if (length < 0 || length > MAX_LENGTH) throw new IllegalArgumentException("length must be from 0 to " + MAX_LENGTH);
    }

    static {
        if (sum(new int[] {1, 2, 3, 4, 5}) != 15 || sumByHalves(new int[] {1, 2, 3, 4, 5}) != 15 || returnTrace(new int[] {1, 2, 3}).size() != 3 || callCount(5) != 6 || halvesCallCount(5) != 9) throw new AssertionError("lesson drift");
    }
}
