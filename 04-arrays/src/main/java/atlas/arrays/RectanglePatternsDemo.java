package atlas.arrays;

public final class RectanglePatternsDemo {
  private RectanglePatternsDemo() {}

  public static void main(String[] args) {
    int[][] matrix = {{2, -1, 3}, {0, 4, -2}};
    RectangleSums sums = new RectangleSums(matrix);
    System.out.println("whole=" + sums.sum(0, 0, 2, 3));
    System.out.println("right block=" + sums.sum(0, 1, 2, 3));
    System.out.println("empty=" + sums.sum(1, 2, 1, 3));
    matrix[0][0] = 99;
    System.out.println("detached=" + sums.sum(0, 0, 1, 1));
    System.out.println(
        "zero rectangles=" + TargetRectangles.count(new int[][] {{1, -1}, {-1, 1}}, 0));
    System.out.println("wide zeros=" + TargetRectangles.count(new int[][] {{0, 0, 0}}, 0));
    System.out.println("tall zeros=" + TargetRectangles.count(new int[][] {{0}, {0}, {0}}, 0));
  }
}
