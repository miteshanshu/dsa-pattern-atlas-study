package atlas.atkset;

import java.util.List;

/** 2859. Sum of Values at Indices With K Set Bits. */
public final class Q2859 {

    private Q2859() {
    }

    /** The sum of the values whose index has exactly k set bits. */
    public static int sumIndicesWithKSetBits(List<Integer> nums, int k) {
        if (nums == null) {
            throw new IllegalArgumentException("a list of values is required");
        }
        if (k < 0) {
            throw new IllegalArgumentException("k is zero or more");
        }
        int sum = 0;
        for (int index = 0; index < nums.size(); index++) {
            if (countBits(index) == k) {
                Integer value = nums.get(index);
                if (value == null) {
                    throw new IllegalArgumentException("a value must not be null");
                }
                sum += value;
            }
        }
        return sum;
    }

    /** The number of set bits an index has, read one position at a time. */
    static int countBits(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("an index is zero or more");
        }
        int count = 0;
        for (int position = 0; position <= Mask.HIGHEST; position++) {
            int mask = Mask.bit(position);
            if ((value & mask) == mask) {
                count++;
            }
        }
        return count;
    }
}
