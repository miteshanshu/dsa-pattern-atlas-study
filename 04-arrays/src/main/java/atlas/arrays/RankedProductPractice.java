package atlas.arrays;

import java.util.Objects;

/** Distinct positions may hold equal values. Long helpers also accept signed course values. */
public final class RankedProductPractice {
  private RankedProductPractice() {}

  public static long byAllPairsLong(int[] nums) {
    requirePair(nums);
    long best = shiftedProduct(nums[0], nums[1]);
    for (int i = 0; i < nums.length; i++) {
      for (int j = i + 1; j < nums.length; j++) {
        long candidate = shiftedProduct(nums[i], nums[j]);
        if (candidate > best) best = candidate;
      }
    }
    return best;
  }

  public static long maxProductLong(int[] nums) {
    requirePair(nums);
    int lowest = Math.min(nums[0], nums[1]);
    int secondLowest = Math.max(nums[0], nums[1]);
    int highest = Math.max(nums[0], nums[1]);
    int secondHighest = Math.min(nums[0], nums[1]);
    for (int i = 2; i < nums.length; i++) {
      int value = nums[i];
      if (value <= lowest) {
        secondLowest = lowest;
        lowest = value;
      } else if (value < secondLowest) {
        secondLowest = value;
      }
      if (value >= highest) {
        secondHighest = highest;
        highest = value;
      } else if (value > secondHighest) {
        secondHighest = value;
      }
    }
    // Negative course values can make the lowest pair beat the highest pair.
    return Math.max(shiftedProduct(lowest, secondLowest), shiftedProduct(highest, secondHighest));
  }

  public static int byAllPairs(int[] nums) {
    return Math.toIntExact(byAllPairsLong(nums));
  }

  public static int maxProduct(int[] nums) {
    return Math.toIntExact(maxProductLong(nums));
  }

  private static long shiftedProduct(int first, int second) {
    return (first - 1L) * (second - 1L);
  }

  private static void requirePair(int[] nums) {
    Objects.requireNonNull(nums, "nums");
    if (nums.length < 2) throw new IllegalArgumentException("two positions are required");
  }
}
