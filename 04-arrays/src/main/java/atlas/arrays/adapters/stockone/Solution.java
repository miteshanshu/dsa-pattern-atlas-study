package atlas.arrays.adapters.stockone;

import atlas.arrays.StockTrading;

/** Official finite input contract; library checks and long result remain separate. */
public class Solution {
  public int maxProfit(int[] prices) {
    return Math.toIntExact(StockTrading.oneMinimum(prices).profit());
  }
}
