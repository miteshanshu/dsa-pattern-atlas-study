package atlas.arrays;

import java.util.Objects;

/** Non-negative int prices, one share at most, optional trading, no input changes. */
public final class StockTrading {
  private StockTrading() {}

  /** No trade is (-1,-1,0). Positive ties keep the first sell, then earliest buy. */
  public record Trade(int buyDay, int sellDay, long profit) {}

  /** Independent pair enumeration baseline: strictly earlier buy, Theta(n^2) time. */
  public static Trade onePairScan(int[] prices) {
    validate(prices);
    Trade best = new Trade(-1, -1, 0);
    for (int sell = 1; sell < prices.length; sell++) {
      for (int buy = 0; buy < sell; buy++) {
        long gain = (long) prices[sell] - prices[buy];
        if (gain > best.profit()) best = new Trade(buy, sell, gain);
      }
    }
    return best;
  }

  /** Only one completed transaction. Compare with an earlier minimum before updating it. */
  public static Trade oneMinimum(int[] prices) {
    validate(prices);
    Trade best = new Trade(-1, -1, 0);
    int minimumDay = 0;
    for (int sell = 1; sell < prices.length; sell++) {
      long gain = (long) prices[sell] - prices[minimumDay];
      if (gain > best.profit()) best = new Trade(minimumDay, sell, gain);
      if (prices[sell] < prices[minimumDay]) minimumDay = sell;
    }
    return best;
  }

  /** Unlimited fee-free transactions, no cooldown: collect each positive adjacent change. */
  public static long unlimitedGreedy(int[] prices) {
    validate(prices);
    long profit = 0;
    for (int day = 1; day < prices.length; day++) {
      profit += Math.max(0L, (long) prices[day] - prices[day - 1]);
    }
    return profit;
  }

  /** Visible full cash/hold table. Empty input has no holding row. */
  public static long unlimitedTable(int[] prices) {
    validate(prices);
    if (prices.length == 0) return 0;
    long[][] state = new long[prices.length][2];
    state[0][0] = 0;
    state[0][1] = -(long) prices[0];
    for (int day = 1; day < prices.length; day++) {
      state[day][0] = Math.max(state[day - 1][0], state[day - 1][1] + prices[day]);
      state[day][1] = Math.max(state[day - 1][1], state[day - 1][0] - prices[day]);
    }
    return state[prices.length - 1][0];
  }

  public static long unlimitedStates(int[] prices) {
    return withFee(prices, 0);
  }

  /** Fee is paid exactly once at sale. Both transitions use the prior day's states. */
  public static long withFee(int[] prices, int fee) {
    validate(prices);
    if (fee < 0) throw new IllegalArgumentException("negative fee");
    if (prices.length == 0) return 0;
    long cash = 0, hold = -(long) prices[0];
    for (int day = 1; day < prices.length; day++) {
      long nextCash = Math.max(cash, hold + prices[day] - fee);
      long nextHold = Math.max(hold, cash - prices[day]);
      cash = nextCash;
      hold = nextHold;
    }
    return cash;
  }

  /** After a sale, the next day cannot buy. yesterdaySold is distinct from ready. */
  public static long cooldown(int[] prices) {
    validate(prices);
    if (prices.length == 0) return 0;
    long ready = 0, hold = -(long) prices[0];
    long sold = 0;
    boolean soldPossible = false;
    for (int day = 1; day < prices.length; day++) {
      long nextSold = hold + prices[day];
      long nextHold = Math.max(hold, ready - prices[day]);
      long nextReady = soldPossible ? Math.max(ready, sold) : ready;
      sold = nextSold;
      soldPossible = true;
      hold = nextHold;
      ready = nextReady;
    }
    return soldPossible ? Math.max(ready, sold) : ready;
  }

  private static void validate(int[] prices) {
    Objects.requireNonNull(prices, "prices");
    for (int price : prices) {
      if (price < 0) throw new IllegalArgumentException("negative price");
    }
  }
}
