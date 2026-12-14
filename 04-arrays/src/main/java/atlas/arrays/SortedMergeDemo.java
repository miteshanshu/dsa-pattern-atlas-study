package atlas.arrays;

import java.util.Arrays;

public final class SortedMergeDemo {
  private SortedMergeDemo() {}

  public static void main(String[] args) {
    int[] left = {1, 2, 3};
    int[] right = {2, 5, 6};
    System.out.println("forward " + Arrays.toString(SortedArrayMerge.forward(left, right)));
    int[] destination = {1, 2, 3, 77, 77, 77, 99};
    System.out.println("backward " + SortedArrayMerge.backward(destination, 3, right, 3));
    System.out.println("destination " + Arrays.toString(destination));
    System.out.println("source " + Arrays.toString(right));
    SortedArrayMerge.Item a = new SortedArrayMerge.Item(2, "A");
    SortedArrayMerge.Item b = new SortedArrayMerge.Item(2, "B");
    SortedArrayMerge.Item c = new SortedArrayMerge.Item(2, "C");
    SortedArrayMerge.Item[] tags = {a, b, null};
    SortedArrayMerge.backwardItems(tags, 2, new SortedArrayMerge.Item[] {c}, 1);
    System.out.println("stable " + Arrays.toString(tags));
    System.out.println(
        "rows "
            + Arrays.deepToString(
                IdValueMerge.combine(
                    new int[][] {{1, 2}, {2, 3}, {4, 5}}, new int[][] {{1, 4}, {3, 2}, {4, 1}})));
  }
}
