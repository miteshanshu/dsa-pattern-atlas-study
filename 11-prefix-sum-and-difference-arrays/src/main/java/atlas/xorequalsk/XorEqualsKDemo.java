package atlas.xorequalsk;

import java.util.Arrays;

/** Runs the row samples against the main class and the oracle. */
public final class XorEqualsKDemo {
    private XorEqualsKDemo() { }

    public static void main(String[] args) {
        int[] arr = {4, 2, 2, 6, 4};
        int k = 6;
        System.out.println("arr=" + Arrays.toString(arr) + " k=" + k);
        System.out.println("count=" + SubarrayXorK.countSubarraysXorK(arr, k) + " oracle=" + SubarrayXorKOracle.countSubarraysXorK(arr, k));
        for (String w : new String[] {"aba", "aabb", "he"}) {
            System.out.println("w=\"" + w + "\"");
            System.out.println("wonderful=" + SubarrayXorK.countWonderful(w) + " oracle=" + SubarrayXorKOracle.countWonderful(w));
        }
        for (String s : new String[] {"eleetminicoworoep", "leetcodeisgreat", "bcbcbc"}) {
            System.out.println("s=\"" + s + "\"");
            System.out.println("longest=" + SubarrayXorK.longestEvenVowels(s) + " oracle=" + SubarrayXorKOracle.longestEvenVowels(s));
        }
        int[][] cases = {{0, 1, 1, 3}, {2, 3, 4, 7}};
        int[] bits = {2, 3};
        for (int c = 0; c < cases.length; c++) {
            System.out.println("nums=" + Arrays.toString(cases[c]) + " maximumBit=" + bits[c]);
            System.out.println("answer=" + Arrays.toString(SubarrayXorK.maxXorQueries(cases[c], bits[c]))
                + " oracle=" + Arrays.toString(SubarrayXorKOracle.maxXorQueries(cases[c], bits[c])));
        }
    }
}
