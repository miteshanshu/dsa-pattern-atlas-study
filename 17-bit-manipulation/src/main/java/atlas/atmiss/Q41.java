package atlas.atmiss;

/** 41. First Missing Positive. */
public final class Q41 {

    private Q41() {
    }

    public static int firstMissingPositive(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("missing values");
        }
        int length = nums.length;
        for (int i = 0; i < length; i++) {
            while (nums[i] > 0 && nums[i] <= length && nums[nums[i] - 1] != nums[i]) {
                int other = nums[i] - 1;
                int swap = nums[i];
                nums[i] = nums[other];
                nums[other] = swap;
            }
        }
        for (int i = 0; i < length; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }
        return length + 1;
    }
}
