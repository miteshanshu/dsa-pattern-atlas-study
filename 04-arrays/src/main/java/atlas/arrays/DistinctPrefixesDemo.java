package atlas.arrays;

import java.util.Arrays;

public final class DistinctPrefixesDemo {
  private DistinctPrefixesDemo() {}

  public static void main(String[] args) {
    int[] sorted = {90, -2, -2, 0, 0, 5, 80};
    int end = DistinctPrefixes.sortedUnique(sorted, 1, 6);
    System.out.println("absolute unique end: " + end);
    System.out.println(
        "selected unique prefix: " + Arrays.toString(Arrays.copyOfRange(sorted, 1, end)));
    int[] values = {90, 4, 2, 4, 1, 2, 80};
    System.out.println(
        "stable fresh result: " + Arrays.toString(DistinctPrefixes.stableCopy(values, 1, 6)));
    System.out.println("original unchanged: " + Arrays.toString(values));
    int hashEnd = DistinctPrefixes.stableByHash(values, 1, 6);
    System.out.println("hash unique end: " + hashEnd);
    System.out.println("stable prefix: " + Arrays.toString(Arrays.copyOfRange(values, 1, hashEnd)));
    int[] twice = {1, 1, 1, 2, 2, 3};
    int count = BoundedDuplicatesPractice.atMostTwo(twice);
    System.out.println("80 count: " + count);
    System.out.println("80 prefix: " + Arrays.toString(Arrays.copyOf(twice, count)));
    System.out.println(
        "349 unique intersection: "
            + Arrays.toString(
                UniqueIntersectionPractice.intersection(
                    new int[] {4, 9, 5}, new int[] {9, 4, 9, 8, 4})));
  }
}
