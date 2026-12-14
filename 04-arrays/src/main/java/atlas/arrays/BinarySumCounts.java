package atlas.arrays;

import java.util.Objects;

/** Binary-only variants. Every public method validates the whole input first. */
public final class BinarySumCounts {
  private BinarySumCounts() {}

  public static int byRunningSums(int[] nums, int goal) {
    validate(nums);
    return Math.toIntExact(TargetSubarrays.byRunningSums(nums, goal));
  }

  public static int byPrefixFrequencies(int[] nums, int goal) {
    validate(nums);
    return Math.toIntExact(TargetSubarrays.byPrefixFrequencies(nums, goal));
  }

  public static int byDensePrefixes(int[] nums, int goal) {
    validate(nums);
    if (goal < 0 || goal > nums.length) return 0;
    long[] earlier = new long[Math.addExact(nums.length, 1)];
    earlier[0] = 1;
    int prefix = 0;
    long count = 0;
    for (int value : nums) {
      prefix += value;
      if (prefix >= goal) count += earlier[prefix - goal];
      earlier[prefix]++;
    }
    return Math.toIntExact(count);
  }

  public static int byAtMostDifference(int[] nums, int goal) {
    validate(nums);
    if (goal < 0 || goal > nums.length) return 0;
    return Math.toIntExact(atMost(nums, goal) - atMost(nums, goal - 1));
  }

  private static long atMost(int[] nums, int limit) {
    if (limit < 0) return 0;
    int left = 0;
    int sum = 0;
    long count = 0;
    for (int right = 0; right < nums.length; right++) {
      sum += nums[right];
      while (sum > limit) sum -= nums[left++];
      count += right - left + 1L;
    }
    return count;
  }

  private static void validate(int[] nums) {
    Objects.requireNonNull(nums, "nums");
    for (int value : nums) {
      if (value != 0 && value != 1) throw new IllegalArgumentException("binary input required");
    }
  }
}
