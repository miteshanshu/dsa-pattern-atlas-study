package atlas.arrays;

import java.util.Arrays;

public final class RainWaterDemo {
  private RainWaterDemo() {}

  public static void main(String[] args) {
    int[] heights = {4, 2, 0, 3, 2, 5};
    System.out.println("brute " + RainWater.bruteForce(heights));
    System.out.println("prefix " + RainWater.prefixSuffix(heights));
    System.out.println("pointers " + RainWater.twoPointers(heights));
    System.out.println("stack " + RainWater.monotonicStack(heights));
    System.out.println("columns " + Arrays.toString(RainWater.waterByColumn(heights)));
    System.out.println("original " + Arrays.toString(heights));
    System.out.println(
        "wide "
            + RainWater.monotonicStack(new int[] {Integer.MAX_VALUE, 0, 0, Integer.MAX_VALUE})
                .volume());
    System.out.println(
        "waits "
            + Arrays.toString(WarmerDays.firstWarmer(new int[] {73, 74, 75, 71, 69, 72, 76, 73})));
  }
}
