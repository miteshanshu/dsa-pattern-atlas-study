package atlas.reduction;

import java.util.Arrays;

/** Walks the lesson examples and the three practice examples, checking the lesson against a direct oracle. */
public final class ReductionDemo {
    private ReductionDemo() { }

    public static void main(String[] args) {
        int[] values = {1, 2, 3, 4, 5};
        System.out.println("sum(" + Arrays.toString(values) + ")=" + RecursiveReduction.sum(values) + " oracle=" + ReductionOracle.sumByLoop(values));
        System.out.println("sumByHalves(" + Arrays.toString(values) + ")=" + RecursiveReduction.sumByHalves(values));
        System.out.println("sumRange(" + Arrays.toString(values) + ", 1, 3)=" + RecursiveReduction.sumRange(values, 1, 3));
        for (String event : RecursiveReduction.returnTrace(new int[] {1, 2, 3})) System.out.println("trace " + event);
        System.out.println("callCount(5)=" + RecursiveReduction.callCount(5) + " halvesCallCount(5)=" + RecursiveReduction.halvesCallCount(5) + " halvesDepth(5)=" + RecursiveReduction.halvesDepth(5));
        String[] texts = {"iiii", "leetcode", "zbax"};
        int[] ks = {1, 2, 2};
        for (int i = 0; i < texts.length; i++) System.out.println("1945 s=" + texts[i] + " k=" + ks[i] + " answer=" + new ConvertedDigitSum().getLucky(texts[i], ks[i]));
        int[][] arrays = {{1, 2, 3, 4, 5}, {5}};
        for (int[] a : arrays) System.out.println("2221 nums=" + Arrays.toString(a) + " answer=" + new TriangularSum().triangularSum(a));
        System.out.println("1639 words=[acca, bbbb, caca] target=aba answer=" + new TargetStringWays().numWays(new String[] {"acca", "bbbb", "caca"}, "aba"));
        System.out.println("1639 words=[abba, baab] target=bab answer=" + new TargetStringWays().numWays(new String[] {"abba", "baab"}, "bab"));
    }
}
