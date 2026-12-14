package atlas.atxor;

/** 136. Single Number. */
public final class Q136 {

    private Q136() {
    }

    public static int singleNumber(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("missing values");
        }
        if (nums.length == 0) {
            throw new IllegalArgumentException("empty values");
        }
        int running = 0;
        for (int value : nums) {
            running ^= value;
        }
        return running;
    }
}
