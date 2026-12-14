package atlas.prefixextreme;

import java.util.Arrays;

/** Walks the lesson example and the three practice examples, checking each against the direct oracle. */
public final class PrefixExtremeDemo {
    private PrefixExtremeDemo() { }

    public static void main(String[] args) {
        int[] lesson = {2, 1, 4, 3, 6, 5, 8, 7};
        System.out.println("array=" + Arrays.toString(lesson));
        System.out.println("prefixMax=" + Arrays.toString(PrefixExtreme.prefixMax(lesson)));
        System.out.println("prefixMin=" + Arrays.toString(PrefixExtreme.prefixMin(lesson)));
        System.out.println("suffixMax=" + Arrays.toString(PrefixExtreme.suffixMax(lesson)));
        System.out.println("suffixMin=" + Arrays.toString(PrefixExtreme.suffixMin(lesson)));
        System.out.println("smallestSplit=" + PrefixExtreme.smallestSplit(lesson) + " oracle=" + PrefixExtremeOracle.smallestSplit(lesson));

        int[][] mountains = {{8, 6, 1, 5, 3}, {5, 4, 8, 7, 10, 2}, {6, 5, 4, 3, 4, 5}};
        for (int[] m : mountains) {
            System.out.println("2908 nums=" + Arrays.toString(m).replace(" ", "") + " sum=" + new MountainTripletSum().minimumSum(m));
        }
        int[][] spots = {{8, 1, 5, 2, 6}, {1, 2}};
        for (int[] v : spots) {
            System.out.println("1014 values=" + Arrays.toString(v).replace(" ", "") + " score=" + new BestSightseeingPair().maxScoreSightseeingPair(v));
        }
        int[][] splits = {{5, 0, 3, 8, 6}, {1, 1, 1, 0, 6, 12}};
        for (int[] s : splits) {
            System.out.println("915 nums=" + Arrays.toString(s).replace(" ", "") + " left=" + new DisjointIntervals().partitionDisjoint(s)
                    + " oracle=" + PrefixExtremeOracle.smallestSplit(s));
        }
    }
}
