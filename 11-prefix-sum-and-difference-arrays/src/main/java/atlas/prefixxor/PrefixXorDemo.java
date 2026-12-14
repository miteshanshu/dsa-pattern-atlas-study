package atlas.prefixxor;

import java.util.Arrays;

/** Prints the row's worked examples next to the direct oracle, so the numbers can be checked by eye. */
public final class PrefixXorDemo {
    private PrefixXorDemo() { }

    public static void main(String[] args) {
        int[] arr = {1, 3, 4, 8};
        int[][] queries = {{0, 1}, {1, 2}, {0, 3}, {3, 3}};
        int[] answers = PrefixXor.rangeXorQueries(arr, queries);
        System.out.println("arr=[1, 3, 4, 8]");
        System.out.println("queries=[[0, 1], [1, 2], [0, 3], [3, 3]]");
        System.out.println("rangeXor=" + Arrays.toString(answers) + " oracle=" + Arrays.toString(PrefixXorOracle.rangeXorQueries(arr, queries)));
        int op = PrefixXor.xorOfArray(5, 0);
        System.out.println("n=5 start=0");
        System.out.println("op=" + op + " oracle=" + PrefixXorOracle.xorOfArray(5, 0));
        int[] t = {2, 3, 1, 6, 7};
        int triplets = PrefixXor.countTriplets(t);
        System.out.println("t=[2, 3, 1, 6, 7]");
        System.out.println("triplets=" + triplets + " oracle=" + PrefixXorOracle.countTriplets(t));
        int[] u = {1, 1, 1, 1, 1};
        int again = PrefixXor.countTriplets(u);
        System.out.println("u=[1, 1, 1, 1, 1]");
        System.out.println("triplets=" + again + " oracle=" + PrefixXorOracle.countTriplets(u));
    }
}
