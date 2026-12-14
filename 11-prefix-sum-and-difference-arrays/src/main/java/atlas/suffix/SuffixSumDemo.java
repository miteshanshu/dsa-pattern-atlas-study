package atlas.suffix;

import java.util.Arrays;

/** Prints the worked example used by the lesson, so the page numbers come from a run. */
public final class SuffixSumDemo {
    public static void main(String[] args) {
        int[] a = {5, -2, 7, 1, -4, 3, 6};
        long[] suf = SuffixSum.build(a);
        System.out.println("a=" + Arrays.toString(a));
        System.out.println("suffix=" + Arrays.toString(suf));
        System.out.println("range[2,4]=" + SuffixSum.inclusive(suf, 2, 4) + " direct=" + SuffixSumOracle.inclusive(a, 2, 4));
        System.out.println("tail[3]=" + suf[3] + " total=" + suf[0]);
        System.out.println("split=" + SuffixSum.maxSplitScore("011101") + " oracle=" + SuffixSumOracle.maxSplitScore("011101") + " onesFrom=" + Arrays.toString(SuffixSum.countFlags(new boolean[] {false, true, true, true, false, true})));
        System.out.println("close=" + SuffixSum.bestClosingHour("YYNY") + " oracle=" + SuffixSumOracle.bestClosingHour("YYNY"));
        int[] p = {3, 3, 5, 0, 0, 3, 1, 4};
        System.out.println("profit=" + SuffixSum.maxProfitTwoTrades(p) + " oracle=" + SuffixSumOracle.maxProfitTwoTrades(p));
    }
}
