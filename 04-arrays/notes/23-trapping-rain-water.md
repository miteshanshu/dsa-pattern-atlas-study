# Trapping Rain Water, settle a column or close a layer

Water above one bar needs a wall on both sides. The lower of the tallest left and right walls sets its level. The bar itself occupies part of that level. I start with that single-column question before deciding which data structure to use.

This model has nonnegative integer heights and bars of width one. It is a one-dimensional cross-section. It is not the later Container With Most Water problem, which chooses two lines and ignores intervening ground. It is not a two-dimensional height map, where water can escape along paths around a wall.

## Why the problem needs more than local dips

A shorter neighbor does not tell me the final level. On `[5,4,1,2]`, the right side only reaches two, so only one unit stays above the one. Treating the earlier five as the level would overcount. Equal adjacent bars can also be part of a basin, as `[3,1,1,3]` shows. I need evidence from both directions, not a count of downward steps.

Read [array traversal](01-array-traversal.md), [maximum tracking](03-maximum-and-minimum-element.md), [linear time](../../02-time-and-space-complexity/notes/07-linear-complexity-o-n.md) and [method contracts](../../patterns/method-contracts.md) first. The dedicated guides explain [Two Pointers](../../patterns/rainwater-two-pointers.md), [Prefix-Suffix Maximum](../../patterns/prefix-suffix-maximum.md) and [Monotonic Stack](../../patterns/monotonic-stack-basins.md) separately. These are all three original mappings for source row 04.23.

## The single-column formula

Let `L[i]` be the largest height from index zero through i, including i. Let `R[i]` be the largest height from i through the final index, also including i. The water depth is `min(L[i], R[i]) - height[i]`. Both maxima include the current bar, so this expression cannot be negative under the stated domain. A strict-left or strict-right definition would need different boundary handling.

The formula follows from two constraints. Water above either highest wall would spill to that side. Conversely, every level between the current bar and the lower of the two walls is blocked on both sides in this one-dimensional model. That gives exactly the counted depth. The first and last columns contribute zero because one inclusive maximum is their own height.

![Diagram: 23 trapping rain water](../diagrams/23-trapping-rain-water.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Heights: 4, 2, 0, 3, 2, 5<br/>Unit-width bars, original positions"] --> B["At index 2, height 0<br/>Left maximum 4, right maximum 5"]
 B --> C["Water level min of 4 and 5 is 4<br/>Depth at this column is 4"]
 C --> D["Column depths: 0, 2, 4, 1, 2, 0<br/>Total volume 9"]
 D --> E["Choose what to finalize<br/>Store maxima, settle one column, or close a layer"]
 E --> F["All methods preserve the same original terrain<br/>No sorting and no bar removal"]
```

</details>

[Editable source](../diagrams/23-trapping-rain-water.mmd). Each box refers to the same six-bar input, not to a changed or sorted profile.

## Brute force, then remove repeated work

For every i, scan positions zero through i for L[i] and i through n-1 for R[i]. Add the formula. The scans are inclusive, so each column reads n+1 heights. The full baseline makes n(n+1) scan visits, excluding the common validation pass. The time is Theta(n squared) and auxiliary state is constant. It is a useful independent implementation, but not the choice for large input.

[Prefix-Suffix Maximum](../../patterns/prefix-suffix-maximum.md) retains those repeated summaries in two arrays. A forward pass fills L, a backward pass fills R, then a third pass adds depths. Each recurrence is just the previous maximum extended by one bar. This takes Theta(n) time and Theta(n) auxiliary space. It is the easiest version to inspect by column and can produce a complete depth profile.

[Two Pointers](../../patterns/rainwater-two-pointers.md) removes the arrays when only the total is needed. It keeps the maximum of the already processed left range and the already processed right range. If the left summary is no greater than the right summary, the current left column has enough right-side evidence to settle its exact contribution. Otherwise it settles the right column. This is not the sorted-pair elimination proof, and the input need not be sorted. It takes Theta(n) time and constant auxiliary space.

[Monotonic Stack](../../patterns/monotonic-stack-basins.md) changes the counting direction. Non-increasing pending heights retain possible left walls and unresolved bottoms. A taller current bar pops a bottom. If a left wall survives, the three indices bound a new horizontal water layer. The layer has width `right-left-1` and depth `min(height[left],height[right])-height[bottom]`. Count that layer, not the whole basin again. Each index is pushed once and popped at most once, so total work is O(n), with O(n) auxiliary space.

## A complete dry run

For `[4,2,0,3,2,5]`, the inclusive left maxima are `[4,4,4,4,4,5]`. The inclusive right maxima are `[5,5,5,5,5,5]`. Their smaller values minus the original heights give `[0,2,4,1,2,0]`. The sum is nine.

The two-pointer implementation compares summaries before reading its next bar. It first processes left index zero, changing leftMax from zero to four and adding zero. Since rightMax is still zero, it then processes right index five, changing rightMax to five and adding zero. It can now settle left indices one, two, three and four, adding two, four, one and two. The loop ends with no unresolved columns. There are exactly six iterations.

The stack reaches index three with pending heights four, two, zero. Popping zero closes width one and depth two, adding two. Popping two then closes width two and depth one, adding two more. At final height five, it closes layers of one and four units, reaching nine. The [layer walkthrough](../../worked-examples/rainwater-layer-accounting.md) checks every push and pop, including zero-depth plateaus.

## Runnable Java and explicit contracts

The [complete RainWater class](../src/main/java/atlas/arrays/RainWater.java) implements all four algorithms and fresh per-column depths. [WarmerDays](../src/main/java/atlas/arrays/WarmerDays.java) provides a separate monotonic-stack transfer exercise. No method changes caller input. Null is rejected. Empty arrays return zero or an empty profile. Negative heights are rejected before algorithm work. Arbitrary nonnegative int heights are accepted.

The total uses long. A profile `[Integer.MAX_VALUE,0,0,Integer.MAX_VALUE]` holds 4,294,967,294 units. In the stack implementation the multiplication is widened before computing area, not after an overflowing int product. Under Java array-index and nonnegative int-height limits, the total is at most n times Integer.MAX_VALUE, which fits long. Each individual depth fits int because it is between zero and Integer.MAX_VALUE.

Run from the repository root:

```text
mvn -pl 04-arrays -am test
java -cp 04-arrays/target/classes atlas.arrays.RainWaterDemo
```

The complete compiled source appears below. `Work.scans` counts algorithm visits, excluding the common n-height validation pass. It does not claim to count every machine operation or every deque condition. Pushes and pops are separate events.

```java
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
```

## Actual output and cost

```text
brute Work[volume=9, scans=42, pushes=0, pops=0]
prefix Work[volume=9, scans=18, pushes=0, pops=0]
pointers Work[volume=9, scans=6, pushes=0, pops=0]
stack Work[volume=9, scans=6, pushes=6, pops=5]
columns [0, 2, 4, 1, 2, 0]
original [4, 2, 0, 3, 2, 5]
wide 4294967294
waits [1, 1, 4, 2, 1, 1, 0, 0]
```

For n=6 the brute scan count is 42, the three prefix passes have 18 visits and the two-pointer loop has six. Stack scans also number six, but five pops are additional events. These numbers are different cost models, not a claim that the stack does six operations in total. Validation adds another n checks to every method and does not change the asymptotic result.

The two-pointer method does linear work even on a monotone profile with no water. The stack can retain all n indices on a non-increasing profile, including all-equal heights under this strict-pop policy. A nested while loop does not make it quadratic because each popped index disappears permanently. Prefix arrays keep linear storage even when the answer is zero. The [comparison](../../comparisons/rainwater-columns-vs-layers.md) separates output needs from these resource choices.

## Practice, with the right transfer boundary

Easy [Replace Elements with Greatest Element on Right Side, 1299](../../problem-sets/replace-elements-with-greatest-element-on-right-side.md) builds a strict suffix summary. It is an existing fully explained exercise, not a second rainwater algorithm. Current official examples and identity are rechecked. Do not confuse its in-place replacement or strict-right suffix with our preserved input and inclusive maxima.

Medium [Daily Temperatures, 739](../../problem-sets/rainwater-and-warmer-days.md) applies pending-index stacks to first strictly warmer future positions. It returns distances, not water area. Hard [Trapping Rain Water, 42](../../problem-sets/rainwater-and-warmer-days.md) is the exact unit-width problem. That guide keeps increasing hints apart from original solutions and names the core-class dependencies of both ordinary-instance adapters. No online submission, solve history or acceptance is claimed.

## Edge cases and common mistakes

Fewer than three bars have no interior column, so water is zero. Increasing, decreasing and single-peak profiles hold none. Plateaus may remain pending; equality is not a taller wall under the chosen stack policy. A popped bottom with no surviving left index cannot hold a layer. Excluding the two walls gives width right-left-1, not right-left. Sorting loses the original adjacency and changes the answer.

Do not combine a current-endpoint branch rule with a processed-maximum proof unless their invariants are reconciled. Do not add a whole region after earlier lower layers have already been counted. A long destination does not rescue an int multiplication. Per-column depths are new output slots, not auxiliary-free output or a live view. This unit-width model does not silently support varying bar widths or negative elevations.

## Revision and interview questions

The two maxima bound a water level, not a chosen pair's area. Prefix/suffix arrays store exact summaries. Two pointers store enough opposite-side evidence to settle one column. A stack counts newly closed layers and charges each index once per push/pop.

Why can inclusive maxima remove a max-with-zero clamp? Prove the left contribution when leftMax <= rightMax, including when the current bar exceeds both old summaries. Why does popping an equal bar change the invariant even if another correct variant permits it? Give the exact width and prove layers do not overlap. Explain the largest official int result and a legal library input that needs long. Which method would you choose if every column's depth is required?

Return to [Arrays](../README.md), [pattern recognition](../../PATTERN-RECOGNITION.md) or the [repository root](../../README.md). Only source row 04.23 is under review. Later source rows and later occurrences of these patterns remain unfinished.
