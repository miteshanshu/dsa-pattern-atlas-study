package atlas.rangesum;

import java.util.Arrays;

/** Prints the worked example used by the lesson, so the page numbers come from a run. */
public final class RangeSumDemo {
    public static void main(String[] args) {
        int[] a = {3, -1, 4, 1, -5, 9, 2};
        long[] pre = RangeSum.build(a);
        System.out.println("a=" + Arrays.toString(a));
        System.out.println("prefix=" + Arrays.toString(pre));
        System.out.println("range[2,5]=" + RangeSum.inclusive(pre, 2, 5) + " direct=" + RangeSumOracle.inclusive(a, 2, 5));
        System.out.println("range[0,6]=" + RangeSum.inclusive(pre, 0, 6) + " range[3,3]=" + RangeSum.inclusive(pre, 3, 3));
        int[] odd = {1, 4, 2, 5, 3};
        System.out.println("odd=" + RangeSum.sumOddLengthWindows(odd) + " linear=" + RangeSum.sumOddLengthLinear(odd) + " oracle=" + RangeSumOracle.sumOddLength(odd));
        String[] words = {"aba", "bcb", "ece", "aa", "e"};
        int[][] vq = {{0, 2}, {1, 4}, {1, 1}};
        System.out.println("flagsPrefix=" + Arrays.toString(RangeSum.countFlags(new boolean[] {true, false, true, true, true})) + " vowel=" + Arrays.toString(RangeSum.vowelStrings(words, vq)));
        int[] nums = {4, 3, 1, 6};
        int[][] sq = {{0, 2}, {2, 3}};
        System.out.println("special=" + Arrays.toString(RangeSum.specialQueries(nums, sq)) + " oracle=" + Arrays.toString(RangeSumOracle.specialQueries(nums, sq)));
    }
}
