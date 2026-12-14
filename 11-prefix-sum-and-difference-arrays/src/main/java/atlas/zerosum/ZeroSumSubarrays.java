package atlas.zerosum;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Prefix sums with a frequency map: how many runs sum to zero, and the counting problems of the row. */
public final class ZeroSumSubarrays {
    private ZeroSumSubarrays() { }

    /** The number of non-empty subarrays of a whose values sum to zero. Values may be negative or zero. */
    public static long countZeroSum(int[] a) {
        Objects.requireNonNull(a, "a");
        Map<Long, Long> seen = new HashMap<>();
        seen.put(0L, 1L);
        long prefix = 0, count = 0;
        for (int i = 0; i < a.length; i++) {
            prefix += a[i];
            count += seen.getOrDefault(prefix, 0L);
            seen.merge(prefix, 1L, Long::sum);
        }
        return count;
    }

    /** Problem 1512: the number of pairs i < j with nums[i] == nums[j]. */
    public static int goodPairs(int[] nums) {
        Objects.requireNonNull(nums, "nums");
        Map<Integer, Integer> seen = new HashMap<>();
        int count = 0;
        for (int v : nums) {
            count += seen.getOrDefault(v, 0);
            seen.merge(v, 1, Integer::sum);
        }
        return count;
    }

    /** Problem 2364: the number of pairs i < j with j - i != nums[j] - nums[i]. */
    public static long countBadPairs(int[] nums) {
        Objects.requireNonNull(nums, "nums");
        Map<Long, Long> seen = new HashMap<>();
        long good = 0;
        for (int i = 0; i < nums.length; i++) {
            long key = (long) nums[i] - i;
            good += seen.getOrDefault(key, 0L);
            seen.merge(key, 1L, Long::sum);
        }
        long n = nums.length;
        return n * (n - 1) / 2 - good;
    }

    /** Problem 437: the number of downward paths whose values sum to targetSum. An empty tree has none. */
    public static int countPaths(TreeNode root, int targetSum) {
        Map<Long, Integer> seen = new HashMap<>();
        seen.put(0L, 1);
        return (int) walk(root, 0L, targetSum, seen);
    }

    private static long walk(TreeNode node, long prefix, int target, Map<Long, Integer> seen) {
        if (node == null) return 0;
        prefix += node.val;
        long count = seen.getOrDefault(prefix - target, 0);
        seen.merge(prefix, 1, Integer::sum);
        count += walk(node.left, prefix, target, seen);
        count += walk(node.right, prefix, target, seen);
        seen.merge(prefix, -1, Integer::sum);
        return count;
    }
}
