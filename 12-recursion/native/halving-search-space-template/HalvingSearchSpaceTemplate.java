import java.util.function.LongPredicate;

/** Template: recursive halving of a search space: each call looks at the middle of the range, throws away the half that cannot hold the answer and calls itself on the other half, so a range of n values takes at most floor(log2 n) + 2 calls. */
public final class HalvingSearchSpaceTemplate {
    private HalvingSearchSpaceTemplate() { }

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
}
