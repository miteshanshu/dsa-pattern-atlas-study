package atlas.arrays;

public final class WaterContainersDemo {
  private WaterContainersDemo() {}

  public static void main(String[] args) {
    int[] heights = {1, 8, 6, 2, 5, 4, 8, 3, 7};
    WaterContainers.Work nested = WaterContainers.bruteForce(heights);
    WaterContainers.Work inward = WaterContainers.twoPointers(heights);
    WaterContainers.Work both = WaterContainers.equalEndsTogether(heights);
    System.out.println("all pairs: " + nested);
    System.out.println("one endpoint: " + inward);
    System.out.println("equal ends together: " + both);
    int[] flat = {0, 0, 0};
    System.out.println("zero-area all-pairs witness: " + WaterContainers.bruteForce(flat));
    System.out.println("zero-area inward witness: " + WaterContainers.twoPointers(flat));
    int[] bars = {4, 0, 4};
    System.out.println("container area: " + WaterContainers.twoPointers(bars).area());
    System.out.println("trapped volume: " + RainWater.twoPointers(bars).volume());
    System.out.println(
        "full-int area: "
            + WaterContainers.twoPointers(new int[] {Integer.MAX_VALUE, 0, Integer.MAX_VALUE})
                .area());
  }
}
