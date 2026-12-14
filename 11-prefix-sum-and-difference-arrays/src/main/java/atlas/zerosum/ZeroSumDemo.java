package atlas.zerosum;

import java.util.Arrays;

/** Prints the worked example used by the lesson, so the page numbers come from a run. */
public final class ZeroSumDemo {
    public static void main(String[] args) {
        int[] a = {1, -1, 2, -2, 3};
        System.out.println("a=" + Arrays.toString(a));
        System.out.println("zeros=" + ZeroSumSubarrays.countZeroSum(a) + " oracle=" + ZeroSumOracle.countZeroSum(a));
        int[] nums = {1, 2, 3, 1, 1, 3};
        System.out.println("good=" + ZeroSumSubarrays.goodPairs(nums) + " oracle=" + ZeroSumOracle.goodPairs(nums));
        int[] mixed = {4, 1, 3, 3};
        System.out.println("bad=" + ZeroSumSubarrays.countBadPairs(mixed) + " oracle=" + ZeroSumOracle.countBadPairs(mixed));
        TreeNode root = TreeNode.fromLevelOrder(10, 5, -3, 3, 2, null, 11, 3, -2, null, 1);
        System.out.println("paths=" + ZeroSumSubarrays.countPaths(root, 8) + " oracle=" + ZeroSumOracle.countPaths(root, 8));
    }
}
