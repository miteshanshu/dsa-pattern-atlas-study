package atlas.arrays;

import java.util.Arrays;

public final class SpiralLayoutsDemo {
  private SpiralLayoutsDemo() {}

  public static void main(String[] args) {
    int[][] layout = SpiralLayouts.numbered(3, 4);
    System.out.println("numbered " + Arrays.deepToString(layout));
    System.out.println("read " + Arrays.toString(GridWalks.boundarySpiral(layout)));
    int[] values = {7, 7, -1, 0, 9, 9};
    System.out.println("placed " + Arrays.deepToString(SpiralLayouts.fromOrder(values, 2, 3)));
    System.out.println("source " + Arrays.toString(values));
    System.out.println("expanding " + Arrays.deepToString(ExpandingSpiral.coordinates(1, 4, 0, 0)));
  }
}
