package atlas.expand;

import java.util.Arrays;

/** 2070. Most Beautiful Item for Each Query. */
public final class Q2070 {
    private Q2070() {
    }

    public static int[] maximumBeauty(int[][] items, int[] queries) {
        if (items == null || queries == null) {
            throw new IllegalArgumentException("the items and queries are required");
        }
        int[][] sorted = new int[items.length][];
        for (int i = 0; i < items.length; i++) {
            sorted[i] = new int[] {items[i][0], items[i][1]};
        }
        Arrays.sort(sorted, (a, b) -> Integer.compare(a[0], b[0]));
        int[] prices = new int[sorted.length];
        int[] best = new int[sorted.length];
        int running = 0;
        for (int i = 0; i < sorted.length; i++) {
            prices[i] = sorted[i][0];
            running = Math.max(running, sorted[i][1]);
            best[i] = running;
        }
        int[] answer = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int at = lastAtMost(prices, queries[i]);
            answer[i] = at < 0 ? 0 : best[at];
        }
        return answer;
    }

    private static int lastAtMost(int[] prices, int query) {
        int low = 0;
        int high = prices.length;
        while (low < high) {
            int middle = (low + high) / 2;
            if (prices[middle] <= query) {
                low = middle + 1;
            } else {
                high = middle;
            }
        }
        return low - 1;
    }
}
