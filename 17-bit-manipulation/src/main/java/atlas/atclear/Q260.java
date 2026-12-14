package atlas.atclear;

/** 260. Single Number III. */
public final class Q260 {

    private Q260() {
    }

    /** The two numbers that appear once, in increasing order. */
    public static int[] singleNumber(int[] nums) {
        if (nums == null || nums.length < 2) {
            throw new IllegalArgumentException("at least two numbers are required");
        }
        int both = 0;
        for (int value : nums) {
            both ^= value;
        }
        if (both == 0) {
            throw new IllegalArgumentException("the two single numbers must differ");
        }
        int lowest = both & -both;
        int first = 0;
        int second = 0;
        for (int value : nums) {
            if ((value & lowest) == 0) {
                first ^= value;
            } else {
                second ^= value;
            }
        }
        return first <= second ? new int[] {first, second} : new int[] {second, first};
    }
}
