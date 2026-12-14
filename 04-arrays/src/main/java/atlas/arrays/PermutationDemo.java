package atlas.arrays;

import java.util.Arrays;

public final class PermutationDemo {
  private PermutationDemo() {}

  public static void main(String[] args) {
    for (int[] values : new int[][] {{1, 3, 3, 2}, {3, 2, 1}, {1, 1, 5}, {}, {7}}) {
      String before = Arrays.toString(values);
      boolean advanced = LexicographicPermutations.nextInPlace(values);
      System.out.println(before + " -> " + Arrays.toString(values) + ", advanced=" + advanced);
    }
    int[] baseline = {2, 1, 3};
    System.out.println(
        "enumerated: "
            + LexicographicPermutations.nextByEnumeration(baseline)
            + " "
            + Arrays.toString(baseline));
    int[] sortedSuffix = {2, 1, 3};
    System.out.println(
        "suffix sort: "
            + LexicographicPermutations.nextWithSuffixSort(sortedSuffix)
            + " "
            + Arrays.toString(sortedSuffix));
    System.out.println("decimal12: " + LexicographicPermutations.nextGreaterDecimal(12));
    System.out.println("decimal21: " + LexicographicPermutations.nextGreaterDecimal(21));
    System.out.println("last fitting: " + LexicographicPermutations.nextGreaterDecimal(2147483476));
    System.out.println("overflow: " + LexicographicPermutations.nextGreaterDecimal(1999999999));
  }
}
