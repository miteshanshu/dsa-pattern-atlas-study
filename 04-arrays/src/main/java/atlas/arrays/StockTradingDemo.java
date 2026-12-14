package atlas.arrays;

public final class StockTradingDemo {
  private StockTradingDemo() {}

  public static void main(String[] args) {
    int[] prices = {7, 1, 5, 3, 6, 4};
    System.out.println("one " + StockTrading.oneMinimum(prices));
    System.out.println("unlimited greedy " + StockTrading.unlimitedGreedy(prices));
    System.out.println("unlimited table " + StockTrading.unlimitedTable(prices));
    System.out.println("unlimited states " + StockTrading.unlimitedStates(prices));
    System.out.println("fee2 " + StockTrading.withFee(new int[] {1, 3, 2, 8, 4, 9}, 2));
    System.out.println("cooldown " + StockTrading.cooldown(new int[] {1, 2, 3, 0, 2}));
    System.out.println(
        "wide total "
            + StockTrading.unlimitedStates(new int[] {0, Integer.MAX_VALUE, 0, Integer.MAX_VALUE}));
  }
}
