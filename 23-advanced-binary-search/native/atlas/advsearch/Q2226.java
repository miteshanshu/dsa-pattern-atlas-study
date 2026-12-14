package atlas.advsearch;

/** LeetCode 2226 Maximum Candies Allocated to K Children: the largest pile size that serves k children. */
public final class Q2226 {

    private Q2226() {
    }

    /** The most candies each of the k children can get when every pile is split but never merged. */
    public static int maximumCandies(int[] candies, long k) {
        long total = 0;
        int high = 0;
        for (int pile : candies) {
            total += pile;
            high = Math.max(high, pile);
        }
        if (total < k) {
            return 0;
        }
        int low = 1;
        int answer = 0;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (childrenServed(candies, mid) >= k) {
                answer = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return answer;
    }

    /** How many children can be given piles of exactly size candies each. */
    public static long childrenServed(int[] candies, int size) {
        long served = 0;
        for (int pile : candies) {
            served += pile / size;
        }
        return served;
    }
}
