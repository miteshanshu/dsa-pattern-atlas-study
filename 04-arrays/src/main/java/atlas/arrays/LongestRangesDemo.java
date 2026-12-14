package atlas.arrays;

public final class LongestRangesDemo {
  private LongestRangesDemo() {}

  public static void main(String[] args) {
    int[] signed = {1, -1, 5, -2, 3};
    System.out.println(LongestTargetRanges.byRunningSums(signed, 3));
    System.out.println(LongestTargetRanges.byEarliestPrefix(signed, 3));
    System.out.println(LongestTargetRanges.byNonnegativeWindow(new int[] {0, 1, 0, 2, 0}, 3));
    System.out.println(LongestTargetRanges.byNonnegativeWindow(new int[] {0, 0, 0}, 0));
    System.out.println(LongestTargetRanges.byEarliestPrefix(new int[] {3, -2}, 1));
    System.out.println(LongestTargetRanges.byEarliestPrefix(new int[] {0, 0, 0}, 0));
    System.out.println(BalancedBinaryRanges.byEarliestBalance(new int[] {0, 1, 0}));
    System.out.println(ZeroBudgetWindows.byWindow(new int[] {1, 1, 0, 0, 1, 1, 1}, 1));
    System.out.println(LongestTargetRanges.byEarliestPrefix(new int[] {1, 2}, Long.MIN_VALUE));
  }
}
