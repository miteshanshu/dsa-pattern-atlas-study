package atlas.arrays;

import java.util.Objects;

/** Third distinct maximum, with maximum fallback; nonempty full-int input is read-only. */
public final class ThirdMaximumPractice {
  private ThirdMaximumPractice() {}

  public static int bySeparateRanks(int[] nums) {
    requireNonempty(nums);
    int first = nums[0];
    for (int value : nums) if (value > first) first = value;
    int second = 0;
    boolean hasSecond = false;
    for (int value : nums) {
      if (value < first && (!hasSecond || value > second)) {
        second = value;
        hasSecond = true;
      }
    }
    if (!hasSecond) return first;
    int third = 0;
    boolean hasThird = false;
    for (int value : nums) {
      if (value < second && (!hasThird || value > third)) {
        third = value;
        hasThird = true;
      }
    }
    return hasThird ? third : first;
  }

  public static int thirdMax(int[] nums) {
    requireNonempty(nums);
    int first = nums[0];
    int second = 0;
    int third = 0;
    boolean hasSecond = false;
    boolean hasThird = false;
    for (int i = 1; i < nums.length; i++) {
      int value = nums[i];
      if (value == first || (hasSecond && value == second) || (hasThird && value == third)) {
        continue;
      }
      if (value > first) {
        // Old lower ranks move before any higher rank is replaced.
        third = second;
        hasThird = hasSecond;
        second = first;
        hasSecond = true;
        first = value;
      } else if (!hasSecond || value > second) {
        third = second;
        hasThird = hasSecond;
        second = value;
        hasSecond = true;
      } else if (!hasThird || value > third) {
        third = value;
        hasThird = true;
      }
    }
    return hasThird ? third : first;
  }

  private static void requireNonempty(int[] nums) {
    Objects.requireNonNull(nums, "nums");
    if (nums.length == 0) throw new IllegalArgumentException("a maximum needs a value");
  }
}
