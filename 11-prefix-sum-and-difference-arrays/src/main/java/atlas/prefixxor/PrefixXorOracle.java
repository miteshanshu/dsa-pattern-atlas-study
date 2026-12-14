package atlas.prefixxor;

import java.util.Objects;

/** Direct oracles for the row: every query and every triplet is computed on its own, with no prefix array. */
public final class PrefixXorOracle {
    private PrefixXorOracle() { }

    /** The XOR of the n values start, start + 2, and so on, building the array first. */
    public static int xorOfArray(int n, int start) {
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) nums[i] = start + 2 * i;
        int xor = 0;
        for (int v : nums) xor ^= v;
        return xor;
    }

    /** For each query [left, right], the XOR of arr[left..right], walked value by value. */
    public static int[] rangeXorQueries(int[] arr, int[][] queries) {
        Objects.requireNonNull(arr, "arr");
        Objects.requireNonNull(queries, "queries");
        int[] answer = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int xor = 0;
            for (int j = queries[i][0]; j <= queries[i][1]; j++) xor ^= arr[j];
            answer[i] = xor;
        }
        return answer;
    }

    /** The number of triplets with equal halves, computing both halves of every split. */
    public static int countTriplets(int[] arr) {
        Objects.requireNonNull(arr, "arr");
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                int a = 0;
                for (int t = i; t < j; t++) a ^= arr[t];
                for (int k = j; k < arr.length; k++) {
                    int b = 0;
                    for (int t = j; t <= k; t++) b ^= arr[t];
                    if (a == b) count++;
                }
            }
        }
        return count;
    }
}
