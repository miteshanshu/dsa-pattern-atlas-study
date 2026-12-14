package atlas.atmax;

import java.util.Arrays;

/** 1707. Maximum XOR With an Element From Array. */
public final class Q1707 {

    private Q1707() {
    }

    public static int[] maximizeXor(int[] nums, int[][] queries) {
        if (nums == null || queries == null) {
            throw new IllegalArgumentException("missing values or queries");
        }
        if (nums.length == 0 || queries.length == 0) {
            throw new IllegalArgumentException("empty values or queries");
        }
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int[][] order = new int[queries.length][2];
        for (int i = 0; i < queries.length; i++) {
            if (queries[i] == null || queries[i].length != 2) {
                throw new IllegalArgumentException("bad query at " + i);
            }
            order[i][0] = queries[i][1];
            order[i][1] = i;
        }
        Arrays.sort(order, (a, b) -> Integer.compare(a[0], b[0]));
        int[][] child = new int[2][(sorted.length + 1) * 32];
        int nodes = 1;
        int[] answer = new int[queries.length];
        int added = 0;
        for (int[] entry : order) {
            int limit = entry[0];
            int index = entry[1];
            while (added < sorted.length && sorted[added] <= limit) {
                int node = 0;
                for (int bit = 30; bit >= 0; bit--) {
                    int side = (sorted[added] >>> bit) & 1;
                    if (child[side][node] == 0) {
                        child[side][node] = nodes++;
                    }
                    node = child[side][node];
                }
                added++;
            }
            if (added == 0) {
                answer[index] = -1;
                continue;
            }
            int value = queries[index][0];
            int node = 0;
            int found = 0;
            for (int bit = 30; bit >= 0; bit--) {
                int side = (value >>> bit) & 1;
                int wanted = 1 - side;
                if (child[wanted][node] != 0) {
                    found |= 1 << bit;
                    node = child[wanted][node];
                } else {
                    node = child[side][node];
                }
            }
            answer[index] = found;
        }
        return answer;
    }
}
