package atlas.arrays;

public final class PairSumsDemo {
  private PairSumsDemo() {}

  public static void main(String[] args) {
    int[] unsorted = {3, 2, 4};
    System.out.println("nested: " + PairSums.byNestedPairs(unsorted, 6));
    System.out.println("earlier value: " + PairSums.byEarlierValue(unsorted, 6));
    System.out.println("decorated sort: " + PairSums.bySortedCopy(unsorted, 6));
    System.out.println("sorted positions: " + PairSums.inSorted(new int[] {2, 3, 4}, 6));
    System.out.println("single 3: " + PairSums.byEarlierValue(new int[] {3}, 6));
    System.out.println("two 3s: " + PairSums.byEarlierValue(new int[] {3, 3}, 6));
    System.out.println(
        "full-int sum: "
            + PairSums.byEarlierValue(
                new int[] {Integer.MAX_VALUE, Integer.MAX_VALUE}, 4294967294L));
    int[] multiple = {1, 2, 3, 4};
    System.out.println("nested tie: " + PairSums.byNestedPairs(multiple, 5));
    System.out.println("earlier-value tie: " + PairSums.byEarlierValue(multiple, 5));
    System.out.println("sorted tie: " + PairSums.inSorted(multiple, 5));
  }
}
