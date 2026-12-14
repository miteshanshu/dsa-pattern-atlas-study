package atlas.atcount;

/** 477. Total Hamming Distance. */
public final class Q477 {

    private Q477() {
    }

    /** The sum of the distances between every pair of numbers, counted one position at a time. */
    public static int totalHammingDistance(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("an array is required");
        }
        if (nums.length < 1) {
            return 0;
        }
        int total = 0;
        for (int position = 0; position < 32; position++) {
            int ones = 0;
            for (int value : nums) {
                if ((value & (1 << position)) != 0) {
                    ones++;
                }
            }
            total += ones * (nums.length - ones);
        }
        return total;
    }
}
