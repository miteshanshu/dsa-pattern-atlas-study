# Max Consecutive Ones III

[LeetCode 1004](https://leetcode.com/problems/max-consecutive-ones-iii/), Medium. Complete official statement and ordinary Java entry checked on 23 November 2026. Given a binary array, flip at most k zeros and return the maximum number of consecutive ones obtainable. Length is 1 through 100000, values are zero or one, and 0<=k<=n. The instance entry is `public int longestOnes(int[] nums, int k)`.

[Source note](../04-arrays/notes/14-longest-subarray.md) | [Arrays chapter](../04-arrays/README.md) | [Conditional-window guide](../patterns/monotone-valid-window.md)

## Convert flips into a range condition

A chosen range can become all ones exactly when it contains at most k zeros. Every zero inside costs one flip; every one costs nothing. Flips outside the chosen range cannot increase its consecutive length. Thus the objective is the longest contiguous range whose zero count is within budget. The implementation need not modify the input or construct a flipped array.

The first official example [1,1,1,0,0,0,1,1,1,1,0] with k=2 returns six. One qualifying range is [4,10), containing two zeros and four original ones. The second official example [0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1] with k=3 returns ten, for example [2,12). These are lengths, not counts of flips used throughout the whole array.

## Hints before the solution

First replace the story about edits with a condition on one candidate range. Count its zeros.

Next ask whether a range already containing too many zeros can become valid merely by extending its right end. It cannot: another binary value never decreases the zero count.

Finally move the left boundary until the budget is restored, then measure the valid width. Why must this be a while loop when passing several ones does not remove any zero?

## Quadratic baseline

Choose each start, count zeros while extending the end, and update best whenever zeros<=k. Once zeros exceeds k, stop that start because future extension cannot remove zeros. Each accepted candidate is exactly a range that can be made all ones, so maximizing its width is correct.

Worst-case time is Theta(n^2), such as an all-one input where no start stops early. Extra state is O(1). Some inputs stop much earlier, but a favorable early break does not make the worst case linear. Whole-domain validation takes O(n) and remains part of the total cost.

## Restore a valid sliding window

Keep left, zeros and best. For each right, add one to zeros if nums[right] is zero. While zeros exceeds k, remove nums[left] from the count and advance left. Now [left,right+1) is valid; compare its length with best. All nonnegative budgets allow an empty range during repair, so the loop cannot need to remove beyond the just-added item.

At the end of each step, left is the earliest start not already proved impossible for this and later ends. Each removed start had more than k zeros. Extending such a range cannot reduce that count, so discarding it is safe permanently. Every earlier start is therefore invalid, while the current window is valid, making it the longest valid range ending here. Taking the maximum across ends proves the answer.

This proof does not require the original values to be positive. It requires the tracked cost, the number of zeros, never to decrease on rightward extension. That is the actual monotone quantity. It is different from exact-sum equality and equal binary balance.


![Diagram: zero budget window](diagrams/zero-budget-window.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values 1, 1, 0, 0, 1, 1, 1; budget 1"] --> B["Read indices 0 through 2: one zero, width 3"]
 B --> C["Read index 3: two zeros, invalid"]
 C --> D["Remove indices 0 and 1: still two zeros"]
 D --> E["Remove zero at index 2: left 3, one zero"]
 E --> F["Read indices 4, 5, 6: one zero, width 4"]
 F --> G["Final range 3 to 7 can be all ones after one flip"]
```

</details>

[Editable diagram source](diagrams/zero-budget-window.mmd).

For [1,1,0,0,1,1,1], k=1, read indices zero through two. The window has one zero and width three. Adding index three creates two zeros. Removing index zero and then index one removes only ones, leaving two zeros. Removing the zero at index two finally restores validity, with left three. The last three ones extend that window to [3,7), width four. The answer is four.

A single if instead of full repair would leave an invalid window during this trace. There are alternative lazy-window algorithms with different invariants, but this implementation deliberately maintains validity after every right step. Do not borrow their final-width argument without changing the proof.

## Complete compiled Java

```java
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
```

The helper rejects null, negative budgets and nonbinary values. It checks the entire input, including trailing values. Empty input and a budget above n are accepted helper extensions, returning zero and at most the full length respectively. They do not change the official problem constraints. No flips are written into nums.

The ordinary-instance adapter delegates `longestOnes(nums,k)` to `ZeroBudgetWindows.byWindow(nums,k)` with the compiled atlas.arrays class imported. A second adapter delegates to the baseline. Each passes both official examples locally. They retain their helper dependency and do not claim online submission or acceptance.

## Costs and edge cases

Validation reads n values. In the window scan, right advances n times and left at most n times in total. Thus time is Theta(n), not Theta(n^2) despite the nested while. Auxiliary space is O(1). The baseline has quadratic worst-case time. Zero count and result length are never greater than n and fit int; no cumulative numeric sum or copied buffer is needed.

With k=0, the answer is the longest existing all-one run. An all-zero array returns min(k,n). With k>=n under the extended helper, the full array qualifies. Empty input returns zero. A singleton one returns one even with zero budget; a singleton zero requires positive budget to return one. Invalid values are not treated as free ones.

## Checks, mistakes and questions

The [independent tests](../04-arrays/src/test/java/atlas/arrays/LongestRangesTest.java) enumerate every candidate range and rescan its zero count, checking both methods on all 511 binary arrays through length eight for budgets zero through n+1. Official examples and 100000-item all-zero/all-one cases cover large optimized runs. Invalid trailing values, negative budgets, nulls and input preservation have separate checks.

Do not decrement zeros when removing a one. Do not mutate k and then also compare a separate zeros counter against its original meaning. Do not require exactly k zeros: fewer flips are allowed. Do not sort the array, because adjacency is the question.

**Why maximize length after restoring validity?** Earlier starts are already invalid, and later starts only shorten the range. **Why is removing an overshot start permanent?** Appending more values cannot remove any zero already inside it. **Is this the same as maximizing a range with exactly k zeros?** No. At most k permits every smaller cost too. **Can this window solve equal zeros and ones?** Not with this state: equality of two counts is not a monotone zero budget.

For revision, translate edits into a cost, prove which starts can be discarded, restore validity, then measure width. Compare [Contiguous Array](contiguous-array.md) and the [window versus prefix decision guide](../comparisons/longest-window-vs-earliest-prefix.md). Official source is linked above. No editorial implementation was copied.
