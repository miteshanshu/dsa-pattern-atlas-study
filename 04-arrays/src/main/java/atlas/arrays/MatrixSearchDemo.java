package atlas.arrays;

public final class MatrixSearchDemo {
  private MatrixSearchDemo() {}

  public static void main(String[] args) {
    int[][] readingOrder = {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
    int[][] overlapping = {{1, 4, 7}, {2, 5, 8}};
    int[][] rowsOnly = {{10, 20}, {1, 2}};
    System.out.println("reading-order 16: " + MatrixSearches.flattenedBinary(readingOrder, 16));
    System.out.println("reading-order 13: " + MatrixSearches.flattenedBinary(readingOrder, 13));
    System.out.println("overlapping staircase 4: " + MatrixSearches.staircase(overlapping, 4));
    System.out.println("overlapping flattened 4 (invalid precondition): "
        + MatrixSearches.flattenedBinary(overlapping, 4));
    System.out.println("rows-only binary 1: " + MatrixSearches.eachRowBinary(rowsOnly, 1));
    System.out.println("rows-only staircase 1 (invalid precondition): "
        + MatrixSearches.staircase(rowsOnly, 1));
  }
}
