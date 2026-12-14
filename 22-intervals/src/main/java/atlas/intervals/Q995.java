package atlas.intervals;

/**
 * LeetCode 995 Minimum Number of K Consecutive Bit Flips: make every value one by flipping runs of
 * exactly k, and report the fewest flips or -1.
 *
 * <p>The leftmost zero has to be flipped, so a greedy pass decides every flip. A difference array
 * over the flips already started tells each position whether it is currently flipped, which keeps
 * the pass linear instead of flipping k cells each time.
 */
public final class Q995 {

    private Q995() {
    }

    /** The fewest flips of length k that turn every value into one, or -1 when impossible. */
    public static int minKBitFlips(int[] nums, int k) {
        int n = nums.length;
        int[] flipEnds = new int[n + 1];
        int flips = 0;
        int active = 0;
        for (int i = 0; i < n; i++) {
            active += flipEnds[i];
            int value = nums[i] ^ (active & 1);
            if (value == 0) {
                if (i + k > n) {
                    return -1;
                }
                flips++;
                active++;
                flipEnds[i + k] -= 1;
            }
        }
        return flips;
    }
}
