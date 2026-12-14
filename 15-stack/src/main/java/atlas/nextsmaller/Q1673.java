package atlas.nextsmaller;

/**
 * Problem 1673, Find the Most Competitive Subsequence.
 * An increasing stack holds the chosen values; a larger value on top is popped when a smaller one arrives and enough
 * values remain to still fill the subsequence, which is the same rule as the next smaller pass with a length limit.
 */
public final class Q1673 {
    private Q1673() {
    }

    public static int[] mostCompetitive(int[] nums, int k) {
        int n = nums.length;
        int[] chosen = new int[k];
        int size = 0;
        for (int i = 0; i < n; i++) {
            while (size > 0 && chosen[size - 1] > nums[i] && size + (n - i) > k) {
                size--;
            }
            if (size < k) {
                chosen[size] = nums[i];
                size++;
            }
        }
        return chosen;
    }
}
