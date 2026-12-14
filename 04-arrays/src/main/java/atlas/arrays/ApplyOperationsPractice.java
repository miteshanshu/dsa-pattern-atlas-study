package atlas.arrays;

import java.util.Objects;

/** Official2460: process adjacent pairs once in left-to-right order, then compact. */
public final class ApplyOperationsPractice {
  private ApplyOperationsPractice() {}

  /** Read-only baseline with two length-sized arrays, including the returned result. */
  public static int[] byBuffer(int[] nums) {
    validate(nums);
    int[] work = nums.clone();
    for (int i = 0; i < work.length - 1; i++) {
      if (work[i] == work[i + 1]) {
        work[i] *= 2;
        work[i + 1] = 0;
      }
    }
    int[] result = new int[work.length];
    int write = 0;
    for (int item : work) if (item != 0) result[write++] = item;
    return result;
  }

  /** Two mutation phases after domain validation; returns exactly the supplied object. */
  public static int[] byTwoPhases(int[] nums) {
    validate(nums);
    for (int i = 0; i < nums.length - 1; i++) {
      if (nums[i] == nums[i + 1]) {
        nums[i] *= 2;
        nums[i + 1] = 0;
      }
    }
    int write = 0;
    for (int read = 0; read < nums.length; read++) {
      if (nums[read] != 0) nums[write++] = nums[read];
    }
    for (int i = write; i < nums.length; i++) nums[i] = 0;
    return nums;
  }

  /** Fuse finalization and compaction, not the validation or final zero-fill passes. */
  public static int[] applyOperations(int[] nums) {
    validate(nums);
    int write = 0;
    for (int read = 0; read < nums.length; read++) {
      if (read < nums.length - 1 && nums[read] == nums[read + 1]) {
        nums[read] *= 2;
        nums[read + 1] = 0;
      }
      int finalItem = nums[read];
      if (finalItem != 0) nums[write++] = finalItem;
    }
    for (int at = write; at < nums.length; at++) nums[at] = 0;
    return nums;
  }

  /** Official value domain retained; empty/singleton and larger lengths are course extensions. */
  private static void validate(int[] nums) {
    Objects.requireNonNull(nums, "nums");
    for (int item : nums) {
      if (item < 0 || item > 1000) throw new IllegalArgumentException("value outside 0..1000");
    }
  }
}
