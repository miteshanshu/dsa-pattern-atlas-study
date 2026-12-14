package atlas.clist;

/**
 * Finds a cycle in a circular array of non-zero jumps. Two walkers move at different speeds and every walker keeps to
 * one direction, so a meeting means a cycle and a change of direction means the walk from this start is dead.
 */
public final class CircularArrayLoop457 {

    public static boolean circularArrayLoop(int[] nums) {
        int n = nums.length;
        for (int start = 0; start < n; start++) {
            if (nums[start] == 0) {
                continue;
            }
            boolean forward = nums[start] > 0;
            int slow = start;
            int fast = start;
            while (true) {
                slow = next(nums, slow);
                if ((nums[slow] > 0) != forward) {
                    break;
                }
                fast = next(nums, fast);
                if ((nums[fast] > 0) != forward) {
                    break;
                }
                fast = next(nums, fast);
                if ((nums[fast] > 0) != forward) {
                    break;
                }
                if (slow == fast) {
                    if (slow == next(nums, slow)) {
                        break;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    private static int next(int[] nums, int index) {
        int n = nums.length;
        return ((index + nums[index]) % n + n) % n;
    }

    public static String demo() {
        return circularArrayLoop(new int[] {2, -1, 1, 2, 2}) + " "
                + circularArrayLoop(new int[] {-1, -2, -3, -4, -5, 6}) + " "
                + circularArrayLoop(new int[] {1, -1, 5, 1, 4});
    }
}
