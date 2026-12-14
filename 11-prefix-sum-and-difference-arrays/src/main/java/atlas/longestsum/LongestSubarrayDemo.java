package atlas.longestsum;

import java.util.Arrays;

/** Prints the worked example used by the lesson, so the page numbers come from a run. */
public final class LongestSubarrayDemo {
    public static void main(String[] args) {
        int[] a = {2, -1, 4, -3, 1, 5};
        System.out.println("a=" + Arrays.toString(a) + " k=3");
        System.out.println("longest=" + LongestSubarraySum.longestWithSum(a, 3) + " oracle=" + LongestSubarrayOracle.longestWithSum(a, 3));
        int[] nums = {4, 5, 2, 1};
        int[] queries = {3, 10, 21};
        System.out.println("limited=" + Arrays.toString(LongestSubarraySum.answerLimitedSumQueries(nums, queries))
            + " oracle=" + Arrays.toString(LongestSubarrayOracle.answerLimitedSumQueries(nums, queries)));
        int[] hours = {9, 9, 6, 0, 6, 6, 9};
        System.out.println("wpi=" + LongestSubarraySum.longestWellPerforming(hours) + " oracle=" + LongestSubarrayOracle.longestWellPerforming(hours));
        int[] perm = {3, 2, 1, 4, 5};
        System.out.println("median=" + LongestSubarraySum.countMedianK(perm, 4) + " oracle=" + LongestSubarrayOracle.countMedianK(perm, 4));
    }
}
