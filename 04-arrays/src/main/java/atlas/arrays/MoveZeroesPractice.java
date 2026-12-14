package atlas.arrays;

import java.util.Objects;

/** Standalone official283 approaches. All preserve the caller's full array and nonzero order. */
public final class MoveZeroesPractice {
  private MoveZeroesPractice() {}

  public static void byShifting(int[] nums) {
    Objects.requireNonNull(nums, "nums");
    int next = 0;
    for (int read = 0; read < nums.length; read++) {
      if (nums[read] != 0) {
        int item = nums[read];
        for (int at = read; at > next; at--) nums[at] = nums[at - 1];
        nums[next++] = item;
      }
    }
  }

  /** A linear buffer baseline, but NOT admissible for the official no-copy condition. */
  public static void byBuffer(int[] nums) {
    Objects.requireNonNull(nums, "nums");
    int[] packed = new int[nums.length];
    int kept = 0;
    for (int item : nums) if (item != 0) packed[kept++] = item;
    for (int i = 0; i < nums.length; i++) nums[i] = packed[i];
  }

  public static void bySwapping(int[] nums) {
    Objects.requireNonNull(nums, "nums");
    int write = 0;
    for (int read = 0; read < nums.length; read++) {
      if (nums[read] != 0) {
        if (write != read) {
          nums[write] = nums[read];
          nums[read] = 0;
        }
        write++;
      }
    }
  }

  /** Minimizes changed array-slot writes, not every possible operation or comparison. */
  public static void moveZeroes(int[] nums) {
    Objects.requireNonNull(nums, "nums");
    int write = 0;
    for (int read = 0; read < nums.length; read++) {
      int item = nums[read];
      if (item != 0) {
        if (nums[write] != item) nums[write] = item;
        write++;
      }
    }
    for (int at = write; at < nums.length; at++) {
      if (nums[at] != 0) nums[at] = 0;
    }
  }
}
