package atlas.arrays;

import java.util.Objects;

/** Official 1004 methods; the helper accepts empty inputs and any nonnegative budget. */
public final class ZeroBudgetWindows {
  private ZeroBudgetWindows() {}

  public static int byRunningZeroCounts(int[] nums, int k) {
    validate(nums, k);
    int best = 0;
    for (int start = 0; start < nums.length; start++) {
      int zeros = 0;
      for (int end = start; end < nums.length; end++) {
        if (nums[end] == 0) zeros++;
        if (zeros > k) break;
        best = Math.max(best, end - start + 1);
      }
    }
    return best;
  }

  public static int byWindow(int[] nums, int k) {
    validate(nums, k);
    int left = 0;
    int zeros = 0;
    int best = 0;
    for (int right = 0; right < nums.length; right++) {
      if (nums[right] == 0) zeros++;
      while (zeros > k) {
        if (nums[left++] == 0) zeros--;
      }
      best = Math.max(best, right - left + 1);
    }
    return best;
  }

  private static void validate(int[] nums, int k) {
    Objects.requireNonNull(nums, "nums");
    if (k < 0) throw new IllegalArgumentException("nonnegative budget required");
    for (int value : nums) {
      if (value != 0 && value != 1) throw new IllegalArgumentException("binary input required");
    }
  }
}
