package atlas.intervals;

/**
 * LeetCode 1674 Minimum Moves to Make Array Complementary: pair the array's ends and pick the
 * target sum that needs the fewest changes.
 *
 * <p>A pair already adding to the target costs nothing, a pair that can reach it with one change
 * costs one, and any other pair costs two. A difference array over the possible sums counts the
 * pairs that are one change away, so every target is scored in constant time per pair.
 */
public final class Q1674 {

    private Q1674() {
    }

    /** The fewest moves that make every mirrored pair add to the same value. */
    public static int minMoves(int[] nums, int limit) {
        int[] diff = new int[2 * limit + 2];
        int pairs = nums.length / 2;
        for (int i = 0; i < pairs; i++) {
            int low = Math.min(nums[i], nums[nums.length - 1 - i]);
            int high = Math.max(nums[i], nums[nums.length - 1 - i]);
            diff[2] += 2;
            diff[2 * limit + 1] -= 2;
            diff[low + 1] -= 1;
            diff[high + limit + 1] += 1;
            diff[low + high] -= 1;
            diff[low + high + 1] += 1;
        }
        int best = pairs;
        int running = 0;
        for (int sum = 2; sum <= 2 * limit; sum++) {
            running += diff[sum];
            best = Math.min(best, running);
        }
        return best;
    }
}
