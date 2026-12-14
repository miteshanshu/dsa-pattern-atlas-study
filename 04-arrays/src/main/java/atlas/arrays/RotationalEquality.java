package atlas.arrays;

/** Read-only equality under 0, 90, 180 or 270 degree square turns. */
public final class RotationalEquality {
  private RotationalEquality() {}

  /** All int payloads accepted. Different valid square dimensions cannot match. */
  public static boolean matches(int[][] matrix, int[][] target) {
    int n = MatrixTurns.squareSize(matrix);
    int other = MatrixTurns.squareSize(target);
    if (n != other) return false;
    boolean zero = true, one = true, two = true, three = true;
    for (int row = 0; row < n; row++) {
      for (int column = 0; column < n; column++) {
        int value = matrix[row][column];
        zero &= value == target[row][column];
        one &= value == target[column][n - 1 - row];
        two &= value == target[n - 1 - row][n - 1 - column];
        three &= value == target[n - 1 - column][row];
      }
    }
    return zero || one || two || three;
  }
}
