package atlas.arrays;

import java.util.Objects;

/** Maximum pair area between unit-spaced nonnegative walls. Inputs remain unchanged. */
public final class WaterContainers {
  private WaterContainers() {}

  /**
   * A maximizing pair and measured work, excluding the common validation scan. For fewer than two
   * walls, area is zero and both positions are -1. Ties retain the first pair on that method's
   * walk, not a shared lexicographic answer. Candidate count measures evaluated pairs; moves counts
   * removed endpoints, including both endpoints when the equal-end variant removes them together.
   */
  public record Work(long area, int left, int right, long candidates, long moves) {}

  /**
   * Every distinct pair, in increasing left then right order. Theta(n squared) time, O(1) space.
   */
  public static Work bruteForce(int[] heights) {
    validate(heights);
    long best = -1;
    long candidates = 0;
    int bestLeft = -1;
    int bestRight = -1;
    for (int left = 0; left < heights.length; left++) {
      for (int right = left + 1; right < heights.length; right++) {
        long area = (long) (right - left) * Math.min(heights[left], heights[right]);
        candidates++;
        if (area > best) {
          best = area;
          bestLeft = left;
          bestRight = right;
        }
      }
    }
    return new Work(Math.max(0, best), bestLeft, bestRight, candidates, 0);
  }

  /** Moves the shorter endpoint, choosing the left endpoint on equal heights. Theta(n) time. */
  public static Work twoPointers(int[] heights) {
    return scan(heights, false);
  }

  /** Removes both equal endpoints after evaluating their pair. Theta(n) time, O(1) space. */
  public static Work equalEndsTogether(int[] heights) {
    return scan(heights, true);
  }

  private static Work scan(int[] heights, boolean removeBothEqual) {
    validate(heights);
    int left = 0;
    int right = heights.length - 1;
    int bestLeft = -1;
    int bestRight = -1;
    long best = -1;
    long candidates = 0;
    long moves = 0;
    while (left < right) {
      // Cast before multiplying. Assigning an int product to long would be too late.
      long area = (long) (right - left) * Math.min(heights[left], heights[right]);
      candidates++;
      if (area > best) {
        best = area;
        bestLeft = left;
        bestRight = right;
      }
      // Save this comparison before moving either endpoint.
      int comparison = Integer.compare(heights[left], heights[right]);
      if (comparison < 0 || (comparison == 0 && !removeBothEqual)) {
        left++;
        moves++;
      } else if (comparison > 0) {
        right--;
        moves++;
      } else {
        left++;
        right--;
        moves += 2;
      }
    }
    return new Work(Math.max(0, best), bestLeft, bestRight, candidates, moves);
  }

  private static void validate(int[] heights) {
    Objects.requireNonNull(heights, "heights");
    for (int height : heights) {
      if (height < 0) throw new IllegalArgumentException("heights must be nonnegative");
    }
  }
}
