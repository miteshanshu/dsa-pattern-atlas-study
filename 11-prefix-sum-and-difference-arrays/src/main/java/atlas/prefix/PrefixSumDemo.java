package atlas.prefix;

import java.util.Arrays;

/** Prints the worked example used by the lesson, so the page numbers come from a run. */
public final class PrefixSumDemo {
    public static void main(String[] args) {
        int[] a = {2, -5, 1, 3, -4, 6, -2};
        PrefixSum.Trace t = PrefixSum.trace(a);
        System.out.println("a=" + Arrays.toString(a));
        System.out.println("prefix=" + Arrays.toString(t.prefix()) + " min=" + t.minPrefix() + " max=" + t.maxPrefix());
        System.out.println("range[1,4)=" + PrefixSum.rangeSum(t.prefix(), 1, 4) + " direct=" + PrefixSumOracle.rangeSum(a, 1, 4));
        System.out.println("minStart=" + PrefixSum.minStartValue(a) + " oracle=" + PrefixSumOracle.minStartValue(a));
        System.out.println("ways=" + PrefixSum.waysToSplit(a) + " oracle=" + PrefixSumOracle.waysToSplit(a));
    }
}
