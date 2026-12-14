package atlas.cyc;

public final class SetMismatch645 {
    private SetMismatch645() {
    }

    public static int[] findErrorNums(int[] nums) {
        int[] count = new int[nums.length + 1];
        for (int value : nums) count[value]++;
        int duplicate = -1;
        int missing = -1;
        for (int value = 1; value <= nums.length; value++) {
            if (count[value] == 2) duplicate = value;
            if (count[value] == 0) missing = value;
        }
        return new int[] {duplicate, missing};
    }
}
