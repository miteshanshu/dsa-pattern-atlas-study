package atlas.arrays;

public final class DuplicateNumbersDemo {
  private DuplicateNumbersDemo() {}

  public static void main(String[] args) {
    int[] ordinary = {4, 2, 4, 1};
    System.out.println("pair duplicate = " + DuplicateDetection.byPairs(ordinary));
    System.out.println("set duplicate = " + DuplicateDetection.bySet(ordinary));
    System.out.println("frequency duplicate = " + DuplicateDetection.byFrequency(ordinary, 5));
    System.out.println("distinct = " + DuplicateDetection.bySet(new int[] {4, 2, 1}));
    System.out.println("cycle entry = " + CycleDuplicate.findRepeated(new int[] {1, 3, 4, 2, 2}));
    System.out.println("many copies = " + CycleDuplicate.findRepeated(new int[] {3, 3, 3, 3, 3}));
  }
}
