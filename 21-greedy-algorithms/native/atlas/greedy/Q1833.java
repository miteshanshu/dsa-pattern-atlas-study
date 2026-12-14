package atlas.greedy;

/** LeetCode 1833. Maximum Ice Cream Bars. */
public final class Q1833 {

    private Q1833() {
    }

    /**
     * Returns the most bars that can be bought with the coins, counted by price.
     *
     * @param costs the price of every bar
     * @param coins how much money there is
     * @return the number of bars bought
     */
    public static int maxIceCream(int[] costs, int coins) {
        int highest = 0;
        for (int cost : costs) {
            highest = Math.max(highest, cost);
        }
        int[] count = new int[highest + 1];
        for (int cost : costs) {
            count[cost]++;
        }
        long left = coins;
        int bought = 0;
        for (int cost = 1; cost <= highest; cost++) {
            if (count[cost] == 0) {
                continue;
            }
            int canBuy = (int) Math.min(count[cost], left / cost);
            bought += canBuy;
            left -= (long) canBuy * cost;
        }
        return bought;
    }
}
