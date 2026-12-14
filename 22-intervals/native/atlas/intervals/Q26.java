package atlas.intervals;

/** LeetCode 26 Remove Duplicates from Sorted Array: one write pointer behind one read pointer. */
public final class Q26 {

    private Q26() {
    }

    /** Keeps one copy of each value in place and returns how many places are used. */
    public static int removeDuplicates(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        int write = 1;
        for (int read = 1; read < nums.length; read++) {
            if (nums[read] != nums[write - 1]) {
                nums[write] = nums[read];
                write++;
            }
        }
        return write;
    }
}
