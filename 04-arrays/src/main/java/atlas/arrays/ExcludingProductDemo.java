package atlas.arrays;

import java.util.Arrays;

public final class ExcludingProductDemo {
  private ExcludingProductDemo() {}

  public static void main(String[] args) {
    System.out.println(Arrays.toString(ExcludingProducts.checkedInt(new int[] {1, 2, 3, 4})));
    System.out.println(Arrays.toString(ExcludingProducts.checkedInt(new int[] {-1, 1, 0, -3, 3})));
    System.out.println(Arrays.toString(ExcludingProducts.exact(new int[] {0, 0, 7})));
    System.out.println(Arrays.toString(ExcludingProducts.exact(new int[] {9})));
    System.out.println(Arrays.toString(ExcludingProducts.exact(new int[0])));
    System.out.println(
        Arrays.toString(
            ExcludingProducts.exact(
                new int[] {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE})));
    System.out.println(
        Arrays.deepToString(ExcludingProducts.matrixModulo12345(new int[][] {{1, 2}, {3, 4}})));
    System.out.println(
        Arrays.deepToString(ExcludingProducts.matrixModulo12345(new int[][] {{12345}, {2}, {1}})));
  }
}
