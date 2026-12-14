package atlas.atclear;

/** 137. Single Number II. */
public final class Q137 {

    private Q137() {
    }

    /** The number that appears once when every other number appears three times. */
    public static int singleNumber(int[] nums) {
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("at least one number is required");
        }
        int answer = 0;
        for (int position = 0; position < 32; position++) {
            int mask = 1 << position;
            int count = 0;
            for (int value : nums) {
                if ((value & mask) != 0) {
                    count++;
                }
            }
            if (count % 3 != 0) {
                answer |= mask;
            }
        }
        return answer;
    }
}
