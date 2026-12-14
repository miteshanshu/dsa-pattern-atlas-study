package atlas.prefixxor;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Prefix XORs with cancellation: range XOR queries and the counting problems of the row. */
public final class PrefixXor {
    private PrefixXor() { }

    /** The prefix XORs of arr: pre[0] is 0 and pre[i + 1] is pre[i] ^ arr[i]. */
    public static int[] prefixXors(int[] arr) {
        Objects.requireNonNull(arr, "arr");
        int[] pre = new int[arr.length + 1];
        for (int i = 0; i < arr.length; i++) pre[i + 1] = pre[i] ^ arr[i];
        return pre;
    }

    /** Problem 1486: the XOR of the n values start, start + 2, start + 4, and so on. */
    public static int xorOfArray(int n, int start) {
        if (n < 1) throw new IllegalArgumentException("n must be positive");
        int xor = 0;
        for (int i = 0; i < n; i++) xor ^= start + 2 * i;
        return xor;
    }

    /** Problem 1310: for each query [left, right], the XOR of arr[left..right]. */
    public static int[] rangeXorQueries(int[] arr, int[][] queries) {
        Objects.requireNonNull(arr, "arr");
        Objects.requireNonNull(queries, "queries");
        int[] pre = prefixXors(arr);
        int[] answer = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int left = queries[i][0], right = queries[i][1];
            answer[i] = pre[right + 1] ^ pre[left];
        }
        return answer;
    }

    /** Problem 1442: the number of triplets i < j <= k with arr[i..j-1] and arr[j..k] having equal XOR. */
    public static int countTriplets(int[] arr) {
        Objects.requireNonNull(arr, "arr");
        Map<Integer, Integer> seen = new HashMap<>();
        Map<Integer, Long> positions = new HashMap<>();
        seen.put(0, 1);
        positions.put(0, 0L);
        int pre = 0;
        long count = 0;
        for (int r = 1; r <= arr.length; r++) {
            pre ^= arr[r - 1];
            int c = seen.getOrDefault(pre, 0);
            count += (long) c * (r - 1) - positions.getOrDefault(pre, 0L);
            seen.merge(pre, 1, Integer::sum);
            positions.merge(pre, (long) r, Long::sum);
        }
        return (int) count;
    }
}
