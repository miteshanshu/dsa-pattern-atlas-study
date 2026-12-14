package atlas.greedy;

/** LeetCode 376. Wiggle Subsequence. */
public final class Q376 {

    private Q376() {
    }

    /**
     * Returns the length of the longest subsequence whose differences alternate in sign.
     *
     * @param nums the sequence
     * @return the longest wiggle subsequence length
     */
    public static int wiggleMaxLength(int[] nums) {
        if (nums.length < 2) {
            return nums.length;
        }
        int length = 1;
        int direction = 0;
        for (int at = 1; at < nums.length; at++) {
            int step = Integer.compare(nums[at], nums[at - 1]);
            if (step == 0) {
                continue;
            }
            if (direction == 0 || step != direction) {
                length++;
                direction = step;
            }
        }
        return length;
    }

    /** Finds the longest alternating subsequence by trying every earlier element, for small inputs. */
    public static int brute(int[] nums) {
        int size = nums.length;
        if (size < 2) {
            return size;
        }
        int[] up = new int[size];
        int[] down = new int[size];
        int best = 1;
        for (int at = 0; at < size; at++) {
            up[at] = 1;
            down[at] = 1;
            for (int before = 0; before < at; before++) {
                if (nums[at] > nums[before]) {
                    up[at] = Math.max(up[at], down[before] + 1);
                } else if (nums[at] < nums[before]) {
                    down[at] = Math.max(down[at], up[before] + 1);
                }
            }
            best = Math.max(best, Math.max(up[at], down[at]));
        }
        return best;
    }
}
