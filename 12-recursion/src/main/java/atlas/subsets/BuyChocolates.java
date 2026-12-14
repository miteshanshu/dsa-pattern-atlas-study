package atlas.subsets;

/** Standalone solution: one call looks at one price and either excludes it or includes it when the money left can pay it, and the call returns the smallest total of exactly the number of chocolates still needed, or a huge number when they cannot be had. A call stops when none are needed or too few prices are left. The leftover is the money minus the smallest total, or the money when two cannot be bought. */
public final class BuyChocolates {
    private static final int NONE = Integer.MAX_VALUE / 2;

    public int buyTwo(int[] prices, int money) {
        int cost = cheapest(prices, 0, 2, money);
        return cost >= NONE ? money : money - cost;
    }

    private int cheapest(int[] prices, int index, int need, int budget) {
        if (need == 0) return 0;
        if (prices.length - index < need) return NONE;
        int skip = cheapest(prices, index + 1, need, budget);
        if (prices[index] > budget) return skip;
        int take = cheapest(prices, index + 1, need - 1, budget - prices[index]) + prices[index];
        return Math.min(skip, take);
    }
}
