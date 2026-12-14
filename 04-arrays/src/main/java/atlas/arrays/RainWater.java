package atlas.arrays;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

/** Unit-width, nonnegative elevation bars. Methods never change the caller's array. */
public final class RainWater {
  private RainWater() {}

  /** Scans count height visits in the algorithm, excluding the common validation pass. */
  public record Work(long volume, long scans, long pushes, long pops) {}

  /** Repeated inclusive maxima. Theta(n squared) time, constant auxiliary space. */
  public static Work bruteForce(int[] heights) {
    validate(heights);
    long volume = 0;
    long scans = 0;
    for (int i = 0; i < heights.length; i++) {
      int left = 0;
      int right = 0;
      for (int j = 0; j <= i; j++) {
        left = Math.max(left, heights[j]);
        scans++;
      }
      for (int j = i; j < heights.length; j++) {
        right = Math.max(right, heights[j]);
        scans++;
      }
      volume += Math.min(left, right) - heights[i];
    }
    return new Work(volume, scans, 0, 0);
  }

  /** Three passes, two inclusive maximum arrays. Theta(n) time and auxiliary space. */
  public static Work prefixSuffix(int[] heights) {
    validate(heights);
    int n = heights.length;
    if (n == 0) return new Work(0, 0, 0, 0);
    int[] left = new int[n];
    int[] right = new int[n];
    int maximum = 0;
    for (int i = 0; i < n; i++) {
      maximum = Math.max(maximum, heights[i]);
      left[i] = maximum;
    }
    maximum = 0;
    for (int i = n - 1; i >= 0; i--) {
      maximum = Math.max(maximum, heights[i]);
      right[i] = maximum;
    }
    long volume = 0;
    for (int i = 0; i < n; i++) volume += Math.min(left[i], right[i]) - heights[i];
    return new Work(volume, 3L * n, 0, 0);
  }

  /** Finalize the side with the smaller processed maximum. Theta(n) time, O(1) space. */
  public static Work twoPointers(int[] heights) {
    validate(heights);
    int left = 0;
    int right = heights.length - 1;
    int leftMax = 0;
    int rightMax = 0;
    long volume = 0;
    long scans = 0;
    while (left <= right) {
      // Maxima describe the already processed outside ranges before this step.
      if (leftMax <= rightMax) {
        leftMax = Math.max(leftMax, heights[left]);
        volume += leftMax - heights[left];
        left++;
      } else {
        rightMax = Math.max(rightMax, heights[right]);
        volume += rightMax - heights[right];
        right--;
      }
      scans++;
    }
    return new Work(volume, scans, 0, 0);
  }

  /** Horizontal layers. Strict popping retains equal-height bars. O(n) time/space. */
  public static Work monotonicStack(int[] heights) {
    validate(heights);
    Deque<Integer> pending = new ArrayDeque<>();
    long volume = 0;
    long pushes = 0;
    long pops = 0;
    for (int right = 0; right < heights.length; right++) {
      while (!pending.isEmpty() && heights[right] > heights[pending.peek()]) {
        int bottom = pending.pop();
        pops++;
        if (pending.isEmpty()) break;
        int left = pending.peek();
        int depth = Math.min(heights[left], heights[right]) - heights[bottom];
        int width = right - left - 1;
        // Widen before multiplication. A long destination alone cannot protect int products.
        volume += (long) depth * width;
      }
      pending.push(right);
      pushes++;
    }
    return new Work(volume, heights.length, pushes, pops);
  }

  /** Fresh per-column water depths, not a live view. O(n) time and O(n) auxiliary space. */
  public static int[] waterByColumn(int[] heights) {
    validate(heights);
    int n = heights.length;
    int[] right = new int[n];
    int maximum = 0;
    for (int i = n - 1; i >= 0; i--) {
      maximum = Math.max(maximum, heights[i]);
      right[i] = maximum;
    }
    int[] result = new int[n];
    maximum = 0;
    for (int i = 0; i < n; i++) {
      maximum = Math.max(maximum, heights[i]);
      result[i] = Math.min(maximum, right[i]) - heights[i];
    }
    return result;
  }

  private static void validate(int[] heights) {
    Objects.requireNonNull(heights, "heights");
    for (int height : heights) {
      if (height < 0) throw new IllegalArgumentException("heights must be nonnegative");
    }
  }
}
