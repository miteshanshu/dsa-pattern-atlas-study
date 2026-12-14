package atlas.arrays.adapters.stockfee;

import atlas.arrays.StockTrading;

/** Official finite input contract; library checks and long result remain separate. */
public class Solution {
  public int maxProfit(int[] prices, int fee) {
    return Math.toIntExact(StockTrading.withFee(prices, fee));
  }
}
