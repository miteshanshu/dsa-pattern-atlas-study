package atlas.pages;

/**
 * 1760. Minimum Limit of Balls in a Bag.
 *
 * <p>The penalty is the largest bag left at the end, and a penalty of {@code limit} is reachable when the
 * splits it costs, summed over the bags, fit inside the operations allowed. A bag of {@code v} balls needs
 * {@code (v - 1) / limit} splits to be cut down to pieces of at most the limit, and the cost only falls as the
 * limit grows, so the smallest reachable penalty is a binary search over the range one to the largest bag.
 */
public final class Q1760 {
    private Q1760() { }

    /** Smallest penalty reachable within the operations allowed. */
    public static int minimumSize(int[] nums, int maxOperations) {
        int low = 1;
        int high = 0;
        for (int balls : nums) {
            high = Math.max(high, balls);
        }
        int answer = high;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (splitsNeeded(nums, mid) <= maxOperations) {
                answer = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return answer;
    }

    /** Splits needed to cut every bag down to pieces of at most {@code limit}. */
    static long splitsNeeded(int[] nums, int limit) {
        long splits = 0;
        for (int balls : nums) {
            splits += (balls - 1) / limit;
        }
        return splits;
    }
}
