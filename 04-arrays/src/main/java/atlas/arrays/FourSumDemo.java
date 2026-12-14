package atlas.arrays;

public final class FourSumDemo {
  private FourSumDemo() {}

  public static void main(String[] args) {
    int[] values = {1, 0, -1, 0, -2, 2};
    System.out.println("unique values: " + FourSums.bySortingAndPointers(values, 0));
    System.out.println("all equal: " + FourSums.bySortingAndPointers(new int[] {2, 2, 2, 2, 2}, 8));
    System.out.println("short: " + FourSums.bySortingAndPointers(new int[] {1, 2, 3}, 6));
    System.out.println(
        "full-int sum: "
            + FourSums.bySortingAndPointers(
                new int[] {
                  Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE
                },
                4L * Integer.MAX_VALUE));
    System.out.println("original indices: " + FourSums.anyIndicesByEarlierPairs(values, 0));
    System.out.println(
        "four arrays count: "
            + FourSums.countAcrossFourArrays(
                new int[] {1, 2}, new int[] {-2, -1}, new int[] {-1, 2}, new int[] {0, 2}, 0));
    System.out.println(
        "zero tuple multiplicity: "
            + FourSums.countAcrossFourArrays(new int[2], new int[2], new int[2], new int[2], 0));
    System.out.println("input unchanged: " + java.util.Arrays.toString(values));
  }
}
