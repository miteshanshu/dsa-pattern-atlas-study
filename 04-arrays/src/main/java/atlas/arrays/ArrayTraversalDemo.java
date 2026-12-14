package atlas.arrays;

import java.util.Arrays;

public final class ArrayTraversalDemo {
  private ArrayTraversalDemo() {}

  public static void main(String[] args) {
    int[] balance = {1, 7, 3, 6, 5, 6};
    System.out.println("pivot by rescanning = " + ArrayTraversalPatterns.pivotByRescan(balance));
    System.out.println("pivot with total = " + ArrayTraversalPatterns.pivotWithTotal(balance));
    System.out.println(
        "first zero pivot = " + ArrayTraversalPatterns.pivotWithTotal(new int[] {0, 0}));
    int[] values = {17, 18, 5, 4, 6, 1};
    System.out.println(
        "fresh right maxima = " + Arrays.toString(ArrayTraversalPatterns.rightMaximumCopy(values)));
    System.out.println("original remains = " + Arrays.toString(values));
    int[] mutable = values.clone();
    int[] result = ArrayTraversalPatterns.replaceRightInPlace(mutable);
    System.out.println("in-place right maxima = " + Arrays.toString(result));
    System.out.println("same result object = " + (mutable == result));
    System.out.println(
        "negative course case = "
            + Arrays.toString(ArrayTraversalPatterns.rightMaximumCopy(new int[] {-5, -7})));
  }
}
