package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class StockTradingTest {
  // Exhaust every legal action schedule. Unfinished holdings cannot be an answer.
  private static long schedule(
      int[] p, int day, boolean held, boolean blocked, int fee, boolean cool) {
    if (day == p.length) return held ? Long.MIN_VALUE / 4 : 0;
    long best = schedule(p, day + 1, held, false, fee, cool);
    if (held)
      best = Math.max(best, p[day] - (long) fee + schedule(p, day + 1, false, cool, fee, cool));
    else if (!blocked)
      best = Math.max(best, -(long) p[day] + schedule(p, day + 1, true, false, fee, cool));
    return best;
  }

  private static void check(int[] prices) {
    int[] before = prices.clone();
    assertEquals(StockTrading.onePairScan(prices), StockTrading.oneMinimum(prices));
    long expected = schedule(prices, 0, false, false, 0, false);
    assertEquals(expected, StockTrading.unlimitedGreedy(prices));
    assertEquals(expected, StockTrading.unlimitedTable(prices));
    assertEquals(expected, StockTrading.unlimitedStates(prices));
    assertEquals(schedule(prices, 0, false, false, 2, false), StockTrading.withFee(prices, 2));
    assertEquals(schedule(prices, 0, false, false, 0, true), StockTrading.cooldown(prices));
    assertArrayEquals(before, prices);
  }

  @Test
  void exhaustiveTernaryPricesThroughEight() {
    int cases = 0;
    for (int n = 0, states = 1; n <= 8; n++, states *= 3) {
      for (int code = 0; code < states; code++) {
        int x = code;
        int[] p = new int[n];
        for (int i = 0; i < n; i++) {
          p[i] = x % 3;
          x /= 3;
        }
        check(p);
        cases++;
      }
    }
    assertEquals(9841, cases);
  }

  @Test
  void seededLargerValuesAgainstScheduleOracle() {
    Random random = new Random(422);
    for (int run = 0; run < 500; run++) {
      int[] p = new int[random.nextInt(12)];
      for (int i = 0; i < p.length; i++)
        p[i] = random.nextBoolean() ? random.nextInt(100) : random.nextInt(Integer.MAX_VALUE);
      check(p);
    }
  }

  @Test
  void allNineOfficialExamplesViaAdapters() {
    var one = new atlas.arrays.adapters.stockone.Solution();
    assertEquals(5, one.maxProfit(new int[] {7, 1, 5, 3, 6, 4}));
    assertEquals(0, one.maxProfit(new int[] {7, 6, 4, 3, 1}));
    var many = new atlas.arrays.adapters.stockmany.Solution();
    assertEquals(7, many.maxProfit(new int[] {7, 1, 5, 3, 6, 4}));
    assertEquals(4, many.maxProfit(new int[] {1, 2, 3, 4, 5}));
    assertEquals(0, many.maxProfit(new int[] {7, 6, 4, 3, 1}));
    var fee = new atlas.arrays.adapters.stockfee.Solution();
    assertEquals(8, fee.maxProfit(new int[] {1, 3, 2, 8, 4, 9}, 2));
    assertEquals(6, fee.maxProfit(new int[] {1, 3, 7, 5, 10, 3}, 3));
    var cooldown = new atlas.arrays.adapters.stockcooldown.Solution();
    assertEquals(3, cooldown.maxProfit(new int[] {1, 2, 3, 0, 2}));
    assertEquals(0, cooldown.maxProfit(new int[] {1}));
  }

  @Test
  void oneTransactionDoesNotBecomeUnlimited() {
    assertEquals(4, StockTrading.oneMinimum(new int[] {1, 3, 2, 5}).profit());
    assertEquals(5, StockTrading.unlimitedGreedy(new int[] {1, 3, 2, 5}));
  }

  @Test
  void futureMinimumCannotFundEarlierSale() {
    assertEquals(0, StockTrading.oneMinimum(new int[] {9, 7, 2}).profit());
    assertEquals(new StockTrading.Trade(2, 3, 4), StockTrading.oneMinimum(new int[] {9, 7, 2, 6}));
  }

  @Test
  void deterministicTiesAndNoTradeSentinel() {
    assertEquals(new StockTrading.Trade(0, 1, 2), StockTrading.oneMinimum(new int[] {1, 3, 1, 3}));
    assertEquals(new StockTrading.Trade(0, 2, 2), StockTrading.oneMinimum(new int[] {1, 1, 3}));
    assertEquals(new StockTrading.Trade(-1, -1, 0), StockTrading.oneMinimum(new int[] {3, 3}));
  }

  @Test
  void feeBreaksPositiveRiseShortcut() {
    int[] p = {1, 3, 2, 4};
    assertEquals(4, StockTrading.unlimitedGreedy(p));
    assertEquals(1, StockTrading.withFee(p, 2));
  }

  @Test
  void cooldownBreaksTwoStateShortcut() {
    int[] p = {1, 2, 3, 0, 2};
    assertEquals(4, StockTrading.unlimitedStates(p));
    assertEquals(3, StockTrading.cooldown(p));
  }

  @Test
  void zeroFeeMatchesGreedyForManyFees() {
    int[] p = {2, 7, 1, 5, 0, 9};
    long previous = Long.MAX_VALUE;
    for (int fee = 0; fee < 20; fee++) {
      long actual = StockTrading.withFee(p, fee);
      assertEquals(schedule(p, 0, false, false, fee, false), actual);
      assertTrue(actual <= previous);
      previous = actual;
    }
  }

  @Test
  void longAccumulationBeyondInt() {
    int m = Integer.MAX_VALUE;
    int[] p = {0, m, 0, m};
    assertEquals(2L * m, StockTrading.unlimitedGreedy(p));
    assertEquals(2L * m, StockTrading.unlimitedStates(p));
    assertEquals(m, StockTrading.oneMinimum(p).profit());
    assertEquals(m, StockTrading.cooldown(p));
    assertEquals(0, StockTrading.withFee(p, m));
  }

  @Test
  void emptyAndSinglePriceReturnNoCompletedTrade() {
    check(new int[0]);
    check(new int[] {0});
    check(new int[] {Integer.MAX_VALUE});
  }

  @Test
  void invalidInputsFailWithoutChangingPrices() {
    assertThrows(NullPointerException.class, () -> StockTrading.oneMinimum(null));
    assertThrows(NullPointerException.class, () -> StockTrading.onePairScan(null));
    assertThrows(NullPointerException.class, () -> StockTrading.unlimitedGreedy(null));
    assertThrows(NullPointerException.class, () -> StockTrading.unlimitedTable(null));
    assertThrows(NullPointerException.class, () -> StockTrading.unlimitedStates(null));
    assertThrows(NullPointerException.class, () -> StockTrading.withFee(null, 0));
    assertThrows(NullPointerException.class, () -> StockTrading.cooldown(null));
    int[] p = {1, 4, -1};
    int[] before = p.clone();
    assertThrows(IllegalArgumentException.class, () -> StockTrading.oneMinimum(p));
    assertThrows(IllegalArgumentException.class, () -> StockTrading.onePairScan(p));
    assertThrows(IllegalArgumentException.class, () -> StockTrading.unlimitedGreedy(p));
    assertThrows(IllegalArgumentException.class, () -> StockTrading.unlimitedTable(p));
    assertThrows(IllegalArgumentException.class, () -> StockTrading.unlimitedStates(p));
    assertThrows(IllegalArgumentException.class, () -> StockTrading.withFee(p, 2));
    assertThrows(IllegalArgumentException.class, () -> StockTrading.cooldown(p));
    assertThrows(IllegalArgumentException.class, () -> StockTrading.withFee(new int[0], -1));
    assertArrayEquals(before, p);
  }

  @Test
  void longMonotoneAndPlateauInputs() {
    int[] p = new int[100000];
    Arrays.fill(p, 50000);
    assertEquals(0, StockTrading.unlimitedStates(p));
    for (int i = 0; i < p.length; i++) p[i] = i;
    assertEquals(99999, StockTrading.oneMinimum(p).profit());
    assertEquals(99999, StockTrading.unlimitedGreedy(p));
    assertEquals(99999, StockTrading.cooldown(p));
    assertEquals(99996, StockTrading.withFee(p, 3));
  }

  @Test
  void translationPreservesAllProfitRules() {
    int[] p = {4, 1, 5, 0, 8, 3}, shifted = Arrays.stream(p).map(x -> x + 100).toArray();
    assertEquals(StockTrading.oneMinimum(p), StockTrading.oneMinimum(shifted));
    assertEquals(StockTrading.unlimitedStates(p), StockTrading.unlimitedStates(shifted));
    assertEquals(StockTrading.withFee(p, 2), StockTrading.withFee(shifted, 2));
    assertEquals(StockTrading.cooldown(p), StockTrading.cooldown(shifted));
  }
}
