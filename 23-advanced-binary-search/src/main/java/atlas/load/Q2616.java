package atlas.load;

import java.util.Arrays;

/** 2616. Minimize the Maximum Difference of Pairs. */
public final class Q2616 {

    private Q2616() {
    }

    /** The smallest gap that still allows the required number of disjoint pairs. */
    public static int minimizeMax(int[] nums, int p) {
        if (p <= 0) {
            return 0;
        }
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int low = 0;
        int high = sorted[sorted.length - 1] - sorted[0];
        int answer = high;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (pairsWithin(sorted, mid) >= p) {
                answer = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return answer;
    }

    /** The most disjoint neighbouring pairs whose difference stays within the gap. */
    static int pairsWithin(int[] sorted, int gap) {
        int pairs = 0;
        int i = 1;
        while (i < sorted.length) {
            if (sorted[i] - sorted[i - 1] <= gap) {
                pairs++;
                i += 2;
            } else {
                i++;
            }
        }
        return pairs;
    }
}
