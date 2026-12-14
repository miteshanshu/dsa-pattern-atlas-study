package atlas.split;

/** 1802. Maximum Value at a Given Index in a Bounded Array. */
public final class Q1802 {

    private Q1802() {
    }

    public static int maxValue(int n, int index, int maxSum) {
        if (n < 1 || index < 0 || index >= n || maxSum < n) {
            return -1;
        }
        long low = 1;
        long high = maxSum;
        while (low < high) {
            long mid = low + (high - low + 1) / 2;
            if (smallestSum(n, index, mid) <= maxSum) {
                low = mid;
            } else {
                high = mid - 1;
            }
        }
        return (int) low;
    }

    /** The least total of a valid array whose value at the index is this high. */
    static long smallestSum(int n, int index, long value) {
        return value + sideSum(index, value) + sideSum(n - 1 - index, value);
    }

    private static long sideSum(int length, long value) {
        if (length == 0) {
            return 0;
        }
        if (value - 1 >= length) {
            return length * (value - 1) - (long) length * (length - 1) / 2;
        }
        long descending = (value - 1) * value / 2;
        return descending + (length - (value - 1));
    }
}
