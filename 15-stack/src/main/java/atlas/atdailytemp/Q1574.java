package atlas.atdailytemp;

/**
 * 1574. Shortest Subarray to be Removed to Make Array Sorted.
 *
 * <p>The kept elements are a prefix and a suffix of the array, each already non-decreasing. The suffix starts where the
 * order last breaks from the right, and the prefix is grown one position at a time while the suffix start moves right
 * until the two ends fit together, so the shortest removal is the smallest gap between them.
 */
public final class Q1574 {
    private Q1574() {
    }

    public static int findLengthOfShortestSubarray(int[] arr) {
        int n = arr.length;
        int start = n - 1;
        while (start > 0 && arr[start - 1] <= arr[start]) {
            start--;
        }
        if (start == 0) {
            return 0;
        }
        int best = start;
        for (int end = 0; end < n; end++) {
            if (end > 0 && arr[end - 1] > arr[end]) {
                break;
            }
            while (start < n && arr[start] < arr[end]) {
                start++;
            }
            best = Math.min(best, start - end - 1);
        }
        return best;
    }
}
