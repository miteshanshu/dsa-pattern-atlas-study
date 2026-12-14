package atlas.reorder;

/**
 * Problem 1470. The array holds two halves of equal length, and the answer takes one from the
 * first half and one from the second, which is the row's merge step with no chain to cut.
 */
public final class Shuffle1470 {
    public int[] shuffle(int[] nums, int n) {
        int[] out = new int[2 * n];
        int at = 0;
        for (int i = 0; i < n; i++) {
            out[at++] = nums[i];
            out[at++] = nums[i + n];
        }
        return out;
    }
}
