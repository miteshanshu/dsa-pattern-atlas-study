package atlas.kpartition;

import java.util.Arrays;

/**
 * Decides whether a list of numbers can be split into k groups of equal sum by assigning each number to a bucket.
 * The plain walk assigns in the given order and takes the first bucket with room; the pruned walk sorts the
 * numbers from largest to smallest, skips a bucket whose current sum was already tried at the same call, and
 * gives up on the rest of the buckets once an empty one has failed. The counters of the last run are kept.
 */
public final class KPartition {
    private int calls;
    private int placements;
    private int refused;
    private int pruned;
    private int deepest;

    public static int total(int[] nums) {
        int sum = 0;
        for (int value : nums) {
            sum += value;
        }
        return sum;
    }

    /** True when the input can be asked at all: a non-empty list, a bucket count in range, a divisible total, no oversized number. */
    public static boolean admissible(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k < 1 || k > nums.length) {
            return false;
        }
        int sum = total(nums);
        if (sum % k != 0) {
            return false;
        }
        int target = sum / k;
        for (int value : nums) {
            if (value < 0 || value > target) {
                return false;
            }
        }
        return true;
    }

    public int calls() { return calls; }

    public int placements() { return placements; }

    public int refused() { return refused; }

    public int pruned() { return pruned; }

    public int deepest() { return deepest; }

    public boolean plain(int[] nums, int k) {
        reset();
        if (!admissible(nums, k)) {
            return false;
        }
        int target = total(nums) / k;
        return place(nums, 0, new int[k], target);
    }

    public boolean pruned(int[] nums, int k) {
        reset();
        if (!admissible(nums, k)) {
            return false;
        }
        int target = total(nums) / k;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        for (int i = 0, j = sorted.length - 1; i < j; i++, j--) {
            int swap = sorted[i];
            sorted[i] = sorted[j];
            sorted[j] = swap;
        }
        return placePruned(sorted, 0, new int[k], target);
    }

    private void reset() {
        calls = 0;
        placements = 0;
        refused = 0;
        pruned = 0;
        deepest = 0;
    }

    private boolean place(int[] nums, int index, int[] buckets, int target) {
        calls++;
        if (index == nums.length) {
            return true;
        }
        int value = nums[index];
        for (int b = 0; b < buckets.length; b++) {
            if (buckets[b] + value > target) {
                refused++;
                continue;
            }
            buckets[b] += value;
            placements++;
            deepest = Math.max(deepest, index + 1);
            if (place(nums, index + 1, buckets, target)) {
                return true;
            }
            buckets[b] -= value;
        }
        return false;
    }

    private boolean placePruned(int[] nums, int index, int[] buckets, int target) {
        calls++;
        if (index == nums.length) {
            return true;
        }
        int value = nums[index];
        int tried = -1;
        for (int b = 0; b < buckets.length; b++) {
            if (buckets[b] == tried) {
                pruned++;
                continue;
            }
            tried = buckets[b];
            if (buckets[b] + value > target) {
                refused++;
                continue;
            }
            buckets[b] += value;
            placements++;
            deepest = Math.max(deepest, index + 1);
            if (placePruned(nums, index + 1, buckets, target)) {
                return true;
            }
            buckets[b] -= value;
            if (buckets[b] == 0) {
                break;
            }
        }
        return false;
    }
}
