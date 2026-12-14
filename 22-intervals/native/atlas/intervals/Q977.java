package atlas.intervals;

/** LeetCode 977 Squares of a Sorted Array: the largest square is at one of the two ends, so fill from the back. */
public final class Q977 {

    private Q977() {
    }

    /** The squares of a sorted array, in ascending order. */
    public static int[] sortedSquares(int[] nums) {
        int[] out = new int[nums.length];
        int left = 0;
        int right = nums.length - 1;
        for (int write = nums.length - 1; write >= 0; write--) {
            int leftSquare = nums[left] * nums[left];
            int rightSquare = nums[right] * nums[right];
            if (leftSquare > rightSquare) {
                out[write] = leftSquare;
                left++;
            } else {
                out[write] = rightSquare;
                right--;
            }
        }
        return out;
    }
}
