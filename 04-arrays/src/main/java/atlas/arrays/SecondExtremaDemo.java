package atlas.arrays;

import java.util.Arrays;
import java.util.OptionalInt;

public final class SecondExtremaDemo {
  private SecondExtremaDemo() {}

  public static void main(String[] args) {
    int[] values = {9, 9, 1, 1, 5};
    System.out.println(
        "distinct second smallest = "
            + show(SecondExtrema.distinctByTracking(values).secondSmallest()));
    System.out.println(
        "distinct second largest = "
            + show(SecondExtrema.distinctByTracking(values).secondLargest()));
    System.out.println(
        "positional second smallest = "
            + show(SecondExtrema.positionalByTracking(values).secondSmallest()));
    System.out.println(
        "positional second largest = "
            + show(SecondExtrema.positionalByTracking(values).secondLargest()));
    System.out.println("input remains = " + Arrays.toString(values));
    System.out.println(
        "equal values, distinct rank = "
            + show(SecondExtrema.distinctByTwoScans(new int[] {7, 7}).secondLargest()));
    System.out.println(
        "equal values, positional rank = "
            + show(SecondExtrema.positionalByTwoScans(new int[] {7, 7}).secondLargest()));
    System.out.println(
        "minimum int is a valid rank = "
            + show(
                SecondExtrema.distinctByTracking(new int[] {Integer.MIN_VALUE, 0})
                    .secondLargest()));
    System.out.println(
        "third distinct maximum = " + ThirdMaximumPractice.thirdMax(new int[] {2, 2, 3, 1}));
    System.out.println(
        "missing third falls back to maximum = " + ThirdMaximumPractice.thirdMax(new int[] {1, 2}));
    System.out.println(
        "equal values at separate positions = "
            + RankedProductPractice.maxProduct(new int[] {1, 5, 4, 5}));
    System.out.println(
        "signed course pair = " + RankedProductPractice.maxProductLong(new int[] {-10, -9, 5, 6}));
    System.out.println(
        "negative pair answer = " + RankedProductPractice.maxProductLong(new int[] {0, 2}));
    System.out.println(
        "wide course product = "
            + RankedProductPractice.maxProductLong(
                new int[] {Integer.MIN_VALUE, Integer.MIN_VALUE}));
  }

  private static String show(OptionalInt value) {
    return value.isPresent() ? Integer.toString(value.orElseThrow()) : "absent";
  }
}
