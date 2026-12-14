package atlas.atmask;

/** 1863. Sum of All Subset XOR Totals. */
public final class Q1863 {

    private Q1863() {
    }

    public static int subsetXORSum(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("missing values");
        }
        if (nums.length == 0) {
            throw new IllegalArgumentException("empty values");
        }
        int or = 0;
        for (int value : nums) {
            or |= value;
        }
        return or << (nums.length - 1);
    }
}
