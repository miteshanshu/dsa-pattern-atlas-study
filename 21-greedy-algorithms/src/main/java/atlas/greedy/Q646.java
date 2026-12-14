package atlas.greedy;

import java.util.Arrays;

/** LeetCode 646. Maximum Length of Pair Chain. */
public final class Q646 {

    private Q646() {
    }

    /**
     * Returns the longest chain of pairs, where a pair may follow another only when its left end is
     * strictly past the other's right end.
     *
     * <p>The reading is the row's: sorting by the right end and taking every pair whose left end is
     * past the right end of the last taken gives the longest chain, because a pair that ends earlier
     * leaves at least as much room for the rest as any pair that starts at the same point.</p>
     */
    public static int findLongestChain(int[][] pairs) {
        int[][] byRight = pairs.clone();
        Arrays.sort(byRight, (one, other) -> Integer.compare(one[1], other[1]));
        int last = Integer.MIN_VALUE;
        int chain = 0;
        for (int[] pair : byRight) {
            if (pair[0] > last) {
                chain++;
                last = pair[1];
            }
        }
        return chain;
    }
}
