package atlas.arrays;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** All absent values from 1..n; duplicates are valid. Returned lists are fresh and ascending. */
public final class DisappearedNumbersPractice {
  private DisappearedNumbersPractice() {}

  /** Read-only O(n squared + 1) time and O(1) auxiliary storage, excluding returned list. */
  public static List<Integer> byScanning(int[] nums) {
    checkRange(nums);
    List<Integer> missing = new ArrayList<>();
    for (int index = 0; index < nums.length; index++) {
      int candidate = index + 1;
      boolean found = false;
      for (int value : nums) {
        if (value == candidate) {
          found = true;
          break;
        }
      }
      if (!found) missing.add(candidate);
    }
    return missing;
  }

  /** Read-only O(n+1) time and O(n+1) auxiliary storage, plus returned list. */
  public static List<Integer> byPresence(int[] nums) {
    checkRange(nums);
    boolean[] seen = new boolean[nums.length];
    for (int value : nums) seen[value - 1] = true;
    List<Integer> missing = new ArrayList<>();
    for (int i = 0; i < nums.length; i++) if (!seen[i]) missing.add(i + 1);
    return missing;
  }

  /**
   * Reorders nums in place; O(n+1) time and O(1) auxiliary storage excluding returned list. Full
   * range validation precedes every write. Equal residents stop a duplicate swap.
   */
  public static List<Integer> findDisappearedNumbers(int[] nums) {
    checkRange(nums);
    int i = 0;
    while (i < nums.length) {
      int home = nums[i] - 1;
      if (nums[home] == nums[i]) {
        i++;
      } else {
        int value = nums[i];
        nums[i] = nums[home];
        nums[home] = value;
      }
    }
    List<Integer> missing = new ArrayList<>();
    for (i = 0; i < nums.length; i++) if (nums[i] != i + 1) missing.add(i + 1);
    return missing;
  }

  private static void checkRange(int[] nums) {
    Objects.requireNonNull(nums, "nums");
    for (int value : nums) {
      if (value < 1 || value > nums.length) throw new IllegalArgumentException("outside 1..n");
    }
  }
}
