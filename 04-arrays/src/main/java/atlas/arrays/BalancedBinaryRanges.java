package atlas.arrays;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Official 525 methods; empty input is a helper extension. Input is never changed. */
public final class BalancedBinaryRanges {
  private BalancedBinaryRanges() {}

  public static int byRunningBalance(int[] nums) {
    validate(nums);
    int best = 0;
    for (int start = 0; start < nums.length; start++) {
      int balance = 0;
      for (int end = start; end < nums.length; end++) {
        balance += nums[end] == 0 ? -1 : 1;
        if (balance == 0) best = Math.max(best, end - start + 1);
      }
    }
    return best;
  }

  public static int byEarliestBalance(int[] nums) {
    validate(nums);
    Map<Integer, Integer> earliest = new HashMap<>();
    earliest.put(0, 0);
    int balance = 0;
    int best = 0;
    for (int i = 0; i < nums.length; i++) {
      balance += nums[i] == 0 ? -1 : 1;
      Integer start = earliest.get(balance);
      if (start != null) best = Math.max(best, i + 1 - start);
      earliest.putIfAbsent(balance, i + 1);
    }
    return best;
  }

  private static void validate(int[] nums) {
    Objects.requireNonNull(nums, "nums");
    for (int value : nums) {
      if (value != 0 && value != 1) throw new IllegalArgumentException("binary input required");
    }
  }
}
