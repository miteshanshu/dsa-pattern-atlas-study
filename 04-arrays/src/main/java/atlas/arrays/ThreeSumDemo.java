package atlas.arrays;

public final class ThreeSumDemo {
  private ThreeSumDemo() {}

  public static void main(String[] args) {
    int[] values = {-1, 0, 1, 2, -1, -4};
    System.out.println(ThreeSums.byCubicEnumeration(values, 0));
    System.out.println(ThreeSums.bySortingAndPointers(values, 0));
    System.out.println(ThreeSums.bySortingAndPointers(new int[] {0, 0, 0, 0}, 0));
    System.out.println(ThreeSums.bySortingAndPointers(new int[] {0, 1, 1}, 0));
    System.out.println(ThreeSums.closestByCubicEnumeration(new int[] {-1, 2, 1, -4}, 1));
    System.out.println(ThreeSums.closestBySortingAndPointers(new int[] {-1, 2, 1, -4}, 1));
    System.out.println(ThreeSums.closestBySortingAndPointers(new int[] {-2, 0, 2, 4}, 1));
  }
}
