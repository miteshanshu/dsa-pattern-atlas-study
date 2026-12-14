package atlas.arrays.adapters.stockcooldown;

import atlas.arrays.StockTrading;

/** Official finite input contract; library checks and long result remain separate. */
public class Solution {
  public int maxProfit(int[] prices) {
    return Math.toIntExact(StockTrading.cooldown(prices));
  }
}
