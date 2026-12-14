import java.util.Arrays;

/**
 * Splitting a list into k groups of equal sum by bucket assignment, standalone: each number is placed in one bucket,
 * a bucket that would pass the target is refused, and the walk is pruned by sorting from largest to smallest, by
 * skipping a bucket whose sum was already tried at the same call, and by giving up on the remaining buckets once an
 * empty one has failed. A reader swaps the pruning for another rule and keeps the walk and the undo.
 */
public final class KPartitionTemplate {
    private KPartitionTemplate() { }

    public static boolean canSplit(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k < 1 || k > nums.length) {
            return false;
        }
        int sum = 0;
        for (int value : nums) {
            sum += value;
        }
        if (sum % k != 0) {
            return false;
        }
        int target = sum / k;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        for (int i = 0, j = sorted.length - 1; i < j; i++, j--) {
            int swap = sorted[i];
            sorted[i] = sorted[j];
            sorted[j] = swap;
        }
        if (sorted[0] > target) {
            return false;
        }
        return place(sorted, 0, new int[k], target);
    }

    private static boolean place(int[] nums, int index, int[] buckets, int target) {
        if (index == nums.length) {
            return true;
        }
        int tried = -1;
        for (int b = 0; b < buckets.length; b++) {
            if (buckets[b] == tried) {
                continue;
            }
            tried = buckets[b];
            if (buckets[b] + nums[index] > target) {
                continue;
            }
            buckets[b] += nums[index];
            if (place(nums, index + 1, buckets, target)) {
                return true;
            }
            buckets[b] -= nums[index];
            if (buckets[b] == 0) {
                break;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(canSplit(new int[]{4, 3, 2, 3, 5, 2, 1}, 4));
        System.out.println(canSplit(new int[]{4, 4, 4, 4, 4, 4, 4}, 4));
    }
}
