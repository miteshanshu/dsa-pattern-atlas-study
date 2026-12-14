package atlas.arrays;

public final class TargetSubarraysDemo {
  private TargetSubarraysDemo() {}

  public static void main(String[] args) {
    int[] signed = {1, -1, 0};
    System.out.println(TargetSubarrays.byRescanning(signed, 0));
    System.out.println(TargetSubarrays.byRunningSums(signed, 0));
    System.out.println(TargetSubarrays.byPrefixPairs(signed, 0));
    System.out.println(TargetSubarrays.byPrefixFrequencies(signed, 0));
    System.out.println(SubarraySumPractice.byPrefixFrequencies(new int[] {1, 1, 1}, 2));
    System.out.println(BinarySumCounts.byDensePrefixes(new int[] {1, 0, 1, 0, 1}, 2));
    System.out.println(BinarySumCounts.byAtMostDifference(new int[] {0, 0, 0, 0, 0}, 0));
    System.out.println(
        TargetSubarrays.byPrefixFrequencies(new int[] {Integer.MAX_VALUE, 1}, 2147483648L));
  }
}
