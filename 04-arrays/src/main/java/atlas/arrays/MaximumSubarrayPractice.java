package atlas.arrays;

/** Official 53 result shape. Math.toIntExact exposes wider helper results. */
public final class MaximumSubarrayPractice {
  private MaximumSubarrayPractice() {}

  public static int byRunningSums(int[] nums) {
    return Math.toIntExact(MaximumSegments.byRunningSums(nums).sum());
  }

  public static int byKadane(int[] nums) {
    return Math.toIntExact(MaximumSegments.byKadane(nums).sum());
  }

  public static int byMinimumPrefix(int[] nums) {
    return Math.toIntExact(MaximumSegments.byMinimumPrefix(nums).sum());
  }

  public static int byDivideAndConquer(int[] nums) {
    MaximumSegments.requireNonempty(nums);
    return Math.toIntExact(divide(nums, 0, nums.length));
  }

  private static long divide(int[] nums, int from, int to) {
    if (to - from == 1) return nums[from];
    int middle = from + (to - from) / 2;
    long left = divide(nums, from, middle);
    long right = divide(nums, middle, to);
    long sum = 0;
    long suffix = Long.MIN_VALUE;
    for (int i = middle - 1; i >= from; i--) {
      sum += nums[i];
      suffix = Math.max(suffix, sum);
    }
    sum = 0;
    long prefix = Long.MIN_VALUE;
    for (int i = middle; i < to; i++) {
      sum += nums[i];
      prefix = Math.max(prefix, sum);
    }
    return Math.max(Math.max(left, right), suffix + prefix);
  }
}
