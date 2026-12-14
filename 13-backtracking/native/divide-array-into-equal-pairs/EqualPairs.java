/** Problem 2206, standalone: every value has to appear an even number of times. */
public final class EqualPairs {
    public boolean divideArray(int[] nums) {
        int[] count = new int[501];
        for (int value : nums) {
            count[value]++;
        }
        for (int value = 1; value < count.length; value++) {
            if (count[value] % 2 != 0) {
                return false;
            }
        }
        return true;
    }
}
