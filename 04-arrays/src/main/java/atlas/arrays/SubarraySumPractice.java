package atlas.arrays;

/** Official 560 entry-point helpers; empty input is an explicit helper extension. */
public final class SubarraySumPractice {
  private SubarraySumPractice() {}

  public static int byRunningSums(int[] nums, int k) {
    return Math.toIntExact(TargetSubarrays.byRunningSums(nums, k));
  }

  public static int byPrefixFrequencies(int[] nums, int k) {
    return Math.toIntExact(TargetSubarrays.byPrefixFrequencies(nums, k));
  }
}
