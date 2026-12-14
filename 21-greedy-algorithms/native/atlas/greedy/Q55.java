package atlas.greedy;

/** LeetCode 55. Jump Game. */
public final class Q55 {

    private Q55() {
    }

    /**
     * Returns whether the last index can be reached from the first.
     *
     * @param nums the maximum jump length at every index
     * @return true when the last index is reachable
     */
    public static boolean canJump(int[] nums) {
        int reach = 0;
        for (int at = 0; at < nums.length; at++) {
            if (at > reach) {
                return false;
            }
            int landing = at + nums[at];
            if (landing > reach) {
                reach = landing;
            }
            if (reach >= nums.length - 1) {
                return true;
            }
        }
        return true;
    }
}
