package atlas.prefixxor;

import java.util.Objects;

/** Standalone solution: answer each range XOR query from the prefix XORs, since a shared prefix cancels. */
public final class XorQueries {
    public int[] xorQueries(int[] arr, int[][] queries) {
        Objects.requireNonNull(arr, "arr");
        Objects.requireNonNull(queries, "queries");
        int[] pre = new int[arr.length + 1];
        for (int i = 0; i < arr.length; i++) pre[i + 1] = pre[i] ^ arr[i];
        int[] answer = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            answer[i] = pre[queries[i][1] + 1] ^ pre[queries[i][0]];
        }
        return answer;
    }
}
