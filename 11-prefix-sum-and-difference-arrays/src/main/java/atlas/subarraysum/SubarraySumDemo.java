package atlas.subarraysum;

import java.util.Arrays;

/** Prints the worked example used by the lesson, so the page numbers come from a run. */
public final class SubarraySumDemo {
    public static void main(String[] args) {
        int[] a = {3, 4, 7, 2, -3, 1, 4, 2};
        System.out.println("a=" + Arrays.toString(a));
        System.out.println("count7=" + SubarraySumCounts.countWithSum(a, 7) + " oracle=" + SubarraySumOracle.countWithSum(a, 7));
        int[] o = {1, 3, 5};
        System.out.println("odd=" + SubarraySumCounts.oddSumSubarrays(o) + " oracle=" + SubarraySumOracle.oddSumSubarrays(o));
        int[] n = {-1, 3, 5, 1, 4, 2, -9};
        System.out.println("nonOverlap=" + SubarraySumCounts.maxNonOverlapping(n, 6) + " oracle=" + SubarraySumOracle.maxNonOverlapping(n, 6));
        int[] t = {7, 3, 4, 7};
        System.out.println("two=" + SubarraySumCounts.minTwoLengths(t, 7) + " oracle=" + SubarraySumOracle.minTwoLengths(t, 7));
    }
}
