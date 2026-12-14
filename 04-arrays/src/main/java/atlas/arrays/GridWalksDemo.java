package atlas.arrays;

import java.util.Arrays;

public final class GridWalksDemo {
  private GridWalksDemo() {}

  public static void main(String[] args) {
    int[][] grid = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}};
    System.out.println("rows " + Arrays.toString(GridWalks.rowMajor(grid)));
    System.out.println("columns " + Arrays.toString(GridWalks.columnMajor(grid)));
    System.out.println("boundary " + Arrays.toString(GridWalks.boundarySpiral(grid)));
    System.out.println("visited " + Arrays.toString(GridWalks.visitedSpiral(grid)));
    System.out.println("transpose " + Arrays.deepToString(MatrixPractice.transpose(grid)));
    System.out.println(
        "diagonals " + MatrixPractice.diagonalSum(new int[][] {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}));
    System.out.println("source " + Arrays.deepToString(grid));
  }
}
