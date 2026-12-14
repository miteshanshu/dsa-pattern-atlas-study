package atlas.arrays;

import java.util.Objects;

/** One absent value from 0..n. Fast methods require distinct values, not just a valid range. */
public final class MissingNumberPractice {
  private MissingNumberPractice() {}

  /** Read-only baseline: O(n squared + 1) time, O(1) own space, distinct-input precondition. */
  public static int byScanning(int[] nums) {
    checkRange(nums);
    for (int candidate = 0; candidate < nums.length; candidate++) {
      boolean found = false;
      for (int value : nums) {
        if (value == candidate) {
          found = true;
          break;
        }
      }
      if (!found) return candidate;
    }
    return nums.length;
  }

  /** Read-only O(n+1) time and O(1) own space. Range is checked; uniqueness is a precondition. */
  public static int missingNumber(int[] nums) {
    checkRange(nums);
    int residue = nums.length;
    for (int i = 0; i < nums.length; i++) residue ^= i ^ nums[i];
    return residue;
  }

  /** Read-only long arithmetic; promotion happens before both addition and multiplication. */
  public static int bySum(int[] nums) {
    checkRange(nums);
    long n = nums.length;
    long residue = n * (n + 1) / 2;
    for (int value : nums) residue -= value;
    return (int) residue;
  }

  /**
   * Reorders the caller's array. O(n+1) time, O(1) own space on distinct 0..n input. Range errors
   * are rejected before mutation. A duplicate collision throws, but earlier swaps need not be
   * undone. Use checkedMissingNumber when the distinct contract is unknown.
   */
  public static int byCyclic(int[] nums) {
    checkRange(nums);
    int i = 0;
    while (i < nums.length) {
      int value = nums[i];
      if (value == nums.length || value == i) {
        i++;
      } else {
        if (nums[value] == value) throw new IllegalArgumentException("duplicate value");
        nums[i] = nums[value];
        nums[value] = value;
      }
    }
    for (i = 0; i < nums.length; i++) if (nums[i] != i) return i;
    return nums.length;
  }

  /** Full validation without mutation, O(n+1) time and O(n+1) auxiliary storage. */
  public static int checkedMissingNumber(int[] nums) {
    checkRange(nums);
    boolean[] seen = new boolean[nums.length];
    boolean sawN = false;
    for (int value : nums) {
      if (value == nums.length) {
        if (sawN) throw new IllegalArgumentException("duplicate value");
        sawN = true;
      } else {
        if (seen[value]) throw new IllegalArgumentException("duplicate value");
        seen[value] = true;
      }
    }
    return missingNumber(nums);
  }

  private static void checkRange(int[] nums) {
    Objects.requireNonNull(nums, "nums");
    for (int value : nums) {
      if (value < 0 || value > nums.length) throw new IllegalArgumentException("outside 0..n");
    }
  }
}
