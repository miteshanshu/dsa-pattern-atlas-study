package atlas.arrays;

import java.util.Arrays;

public final class MatrixTurnsDemo {
  private MatrixTurnsDemo() {}

  public static void main(String[] args) {
    int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
    MatrixTurns.transposeReverseClockwise(matrix);
    System.out.println("transpose/reverse: " + Arrays.deepToString(matrix));
    int[][] second = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
    MatrixTurns.layersClockwise(second);
    System.out.println("layers: " + Arrays.deepToString(second));
    System.out.println(
        "rectangular copy: "
            + Arrays.deepToString(MatrixTurns.clockwiseCopy(new int[][] {{1, 2, 3}, {4, 5, 6}})));
    System.out.println(
        "minus one turn: "
            + Arrays.deepToString(MatrixTurns.turnedCopy(new int[][] {{1, 2}, {3, 4}}, -1)));
    System.out.println(
        "rotation matches: "
            + RotationalEquality.matches(
                new int[][] {{0, 1}, {1, 0}}, new int[][] {{1, 0}, {0, 1}}));
  }
}
