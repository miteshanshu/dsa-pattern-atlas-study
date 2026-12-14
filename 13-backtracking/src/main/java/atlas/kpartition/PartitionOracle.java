package atlas.kpartition;

/**
 * Two references for the same question, both written without bucket assignment. The bitmask reference walks every
 * subset of the list once and keeps how full the bucket being filled is. The brute reference tries every one of the
 * k raised to n assignments for a list short enough to allow it.
 */
public final class PartitionOracle {
    private PartitionOracle() { }

    public static boolean bitmask(int[] nums, int k) {
        if (!KPartition.admissible(nums, k)) {
            return false;
        }
        int n = nums.length;
        int target = KPartition.total(nums) / k;
        int[] filled = new int[1 << n];
        java.util.Arrays.fill(filled, -1);
        filled[0] = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            if (filled[mask] < 0) {
                continue;
            }
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0 || filled[mask] + nums[i] > target) {
                    continue;
                }
                int next = mask | (1 << i);
                int room = (filled[mask] + nums[i]) % target;
                if (filled[next] < 0 || filled[next] > room) {
                    filled[next] = room;
                }
            }
        }
        return filled[(1 << n) - 1] == 0;
    }

    public static boolean brute(int[] nums, int k) {
        if (!KPartition.admissible(nums, k)) {
            return false;
        }
        return assign(nums, 0, new int[k], KPartition.total(nums) / k);
    }

    private static boolean assign(int[] nums, int index, int[] buckets, int target) {
        if (index == nums.length) {
            for (int sum : buckets) {
                if (sum != target) {
                    return false;
                }
            }
            return true;
        }
        for (int b = 0; b < buckets.length; b++) {
            if (buckets[b] + nums[index] > target) {
                continue;
            }
            buckets[b] += nums[index];
            if (assign(nums, index + 1, buckets, target)) {
                return true;
            }
            buckets[b] -= nums[index];
        }
        return false;
    }
}
