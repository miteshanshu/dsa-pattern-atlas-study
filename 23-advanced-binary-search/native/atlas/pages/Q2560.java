package atlas.pages;

/**
 * 2560. House Robber IV.
 *
 * <p>The capability is the largest single haul, so a capability of {@code cap} is enough when the robber can
 * still reach {@code k} houses without touching two neighbours and without taking more than the cap from any
 * one. On a fixed cap the count is greedy: take the first house that stays within the cap and then skip its
 * neighbour, because taking the earlier of two adjacent eligible houses never costs a later one. That count
 * rises with the cap, so the smallest cap that reaches {@code k} houses is a binary search.
 */
public final class Q2560 {
    private Q2560() { }

    /** Smallest capability that still reaches {@code k} non-adjacent houses. */
    public static int minCapability(int[] nums, int k) {
        int low = Integer.MAX_VALUE;
        int high = 0;
        for (int money : nums) {
            low = Math.min(low, money);
            high = Math.max(high, money);
        }
        int answer = high;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (housesReachable(nums, mid) >= k) {
                answer = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return answer;
    }

    /** Houses the greedy pass reaches when no house may hold more than {@code cap}. */
    static int housesReachable(int[] nums, int cap) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] <= cap) {
                count++;
                i++;
            }
        }
        return count;
    }
}
