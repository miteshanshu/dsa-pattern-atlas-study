package atlas.greedy;

/** LeetCode 45. Jump Game II. */
public final class Q45 {

    private Q45() {
    }

    /**
     * Returns the fewest jumps that reach the last index.
     *
     * @param nums the maximum jump length at every index
     * @return the fewest jumps, or zero when the first index is the last
     */
    public static int minJump(int[] nums) {
        int last = nums.length - 1;
        int levels = 0;
        int end = 0;
        int furthest = 0;
        for (int at = 0; at < last; at++) {
            int landing = at + nums[at];
            if (landing > furthest) {
                furthest = landing;
            }
            if (at == end) {
                levels++;
                end = furthest;
                if (end >= last) {
                    return levels;
                }
                if (end == at) {
                    return -1;
                }
            }
        }
        return levels;
    }
}
