package atlas.halving;

import java.util.ArrayList;
import java.util.List;
import java.util.function.LongPredicate;

/** Recursive halving of a search space: each call looks at the middle of the range, throws away the half that cannot hold the answer and calls itself on the other half, so a range of n values takes at most floor(log2 n) + 2 calls. */
public final class HalvingSearch {
    private HalvingSearch() { }

    /** Any index of target in a sorted array, or -1. */
    public static int indexOf(int[] sorted, int target) {
        return indexFrom(sorted, target, 0, sorted.length - 1);
    }

    private static int indexFrom(int[] sorted, int target, int low, int high) {
        if (low > high) return -1;
        int mid = low + (high - low) / 2;
        if (sorted[mid] == target) return mid;
        if (sorted[mid] < target) return indexFrom(sorted, target, mid + 1, high);
        return indexFrom(sorted, target, low, mid - 1);
    }

    /** The first index in the sorted array whose value is at least target, or the length. */
    public static int firstAtLeast(int[] sorted, int target) {
        return (int) firstTrue(0, sorted.length - 1, i -> sorted[(int) i] >= target);
    }

    /** The smallest x in low..high with the test true, or high + 1, when the test is false up to some x and true from there on. */
    public static long firstTrue(long low, long high, LongPredicate test) {
        if (low < 0 || high >= Long.MAX_VALUE - 1 || low > high + 1) throw new IllegalArgumentException("range out of bounds: " + low + " " + high);
        return firstFrom(low, high, test);
    }

    private static long firstFrom(long low, long high, LongPredicate test) {
        if (low > high) return low;
        long mid = low + (high - low) / 2;
        if (test.test(mid)) return firstFrom(low, mid - 1, test);
        return firstFrom(mid + 1, high, test);
    }

    /** The calls of indexOf as events "low high mid", with "none" for the call on an empty range. */
    public static List<String> trace(int[] sorted, int target) {
        List<String> events = new ArrayList<>();
        traceFrom(sorted, target, 0, sorted.length - 1, events);
        return events;
    }

    private static void traceFrom(int[] sorted, int target, int low, int high, List<String> events) {
        if (low > high) {
            events.add(low + " " + high + " none");
            return;
        }
        int mid = low + (high - low) / 2;
        events.add(low + " " + high + " " + mid);
        if (sorted[mid] == target) return;
        if (sorted[mid] < target) traceFrom(sorted, target, mid + 1, high, events);
        else traceFrom(sorted, target, low, mid - 1, events);
    }

    /** The middle values the test is asked about by firstTrue, in order. */
    public static List<Long> probes(long low, long high, LongPredicate test) {
        List<Long> asked = new ArrayList<>();
        firstTrue(low, high, x -> {
            asked.add(x);
            return test.test(x);
        });
        return asked;
    }

    /** The most calls any search over this many values makes, counting the last call on an empty range. */
    public static int maxCalls(long size) {
        if (size < 0) throw new IllegalArgumentException("size out of range: " + size);
        return size == 0 ? 1 : 65 - Long.numberOfLeadingZeros(size);
    }

    static {
        int[] seven = {1, 3, 5, 7, 9, 11, 13};
        if (indexOf(seven, 9) != 4 || trace(seven, 9).size() != 3 || trace(seven, 4).size() != 4 || maxCalls(7) != 4 || firstAtLeast(seven, 8) != 4) throw new AssertionError("lesson drift");
    }
}
