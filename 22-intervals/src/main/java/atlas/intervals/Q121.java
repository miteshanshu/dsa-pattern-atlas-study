package atlas.intervals;

/** LeetCode 121 Best Time to Buy and Sell Stock: keep the cheapest price seen and the best profit so far. */
public final class Q121 {

    private Q121() {
    }

    /** The largest profit from one buy followed by a later sell, or zero when no profit is possible. */
    public static int maxProfit(int[] prices) {
        int cheapest = Integer.MAX_VALUE;
        int best = 0;
        for (int price : prices) {
            if (price < cheapest) {
                cheapest = price;
            } else if (price - cheapest > best) {
                best = price - cheapest;
            }
        }
        return best;
    }
}
