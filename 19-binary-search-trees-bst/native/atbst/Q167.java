package atlas.atbst;

/**
 * 167. Two Sum II - Input Array Is Sorted.
 *
 * <p>The array is sorted, so the smallest and the largest decide: a sum that is too small can only
 * grow by moving the left pointer up, and a sum that is too large can only shrink by moving the
 * right pointer down.</p>
 */
public final class Q167 {

    private Q167() {
    }

    /** The two positions, counted from one, whose values add to the target. */
    public static int[] twoSum(int[] numbers, int target) {
        int low = 0;
        int high = numbers.length - 1;
        while (low < high) {
            int sum = numbers[low] + numbers[high];
            if (sum == target) {
                return new int[] {low + 1, high + 1};
            }
            if (sum < target) {
                low++;
            } else {
                high--;
            }
        }
        return new int[0];
    }
}
