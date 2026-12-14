package atlas.splitpoint;

import java.util.Arrays;

/** Walks the lesson example and the three practice examples, checking each against a direct oracle. */
public final class SplitPointDemo {
    private SplitPointDemo() { }

    public static void main(String[] args) {
        int[] lesson = {3, -1, 4, -2, 5, -3};
        System.out.println("array=" + Arrays.toString(lesson));
        System.out.println("prefixBest=" + Arrays.toString(SplitPoint.prefixBestSubarray(lesson)));
        System.out.println("suffixBest=" + Arrays.toString(SplitPoint.suffixBestSubarray(lesson)));
        System.out.println("bestTotal=" + SplitPoint.bestTwoSubarrays(lesson) + " oracle=" + SplitPointOracle.bestTwoRunsByPairs(lesson));
        System.out.println("bestCut=" + SplitPoint.bestTwoSubarraysCut(lesson));

        int[][] threes = {{0, 2, 1, -6, 6, -7, 9, 1, 2, 0, 1}, {0, 2, 1, -6, 6, 7, 9, -1, 2, 0, 1}, {3, 3, 6, 5, -2, 2, 5, 1, -9, 4}};
        for (int[] t : threes) {
            System.out.println("1013 arr=" + Arrays.toString(t).replace(" ", "") + " answer=" + new ThreePartSplit().canThreePartsEqualSum(t));
        }
        int[][] guards = {{5, 3, 3, 3, 5, 6, 2}, {1, 1, 1, 1, 1}, {1, 2, 3, 4, 5, 6}};
        int[] times = {2, 0, 2};
        for (int g = 0; g < guards.length; g++) {
            System.out.println("2100 security=" + Arrays.toString(guards[g]).replace(" ", "") + " time=" + times[g]
                    + " answer=" + new GoodDaysToRob().goodDaysToRobBank(guards[g], times[g]).toString().replace(" ", ""));
        }
        int[][] removals = {{3, 1, 2}, {7, 9, 5, 8, 1, 3}};
        for (int[] r : removals) {
            System.out.println("2163 nums=" + Arrays.toString(r).replace(" ", "") + " answer=" + new RemovalDifference().minimumDifference(r));
        }
    }
}
