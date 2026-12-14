# Two pointers for rainwater, prove one column is final

## Central idea and recognition

I can avoid storing every left and right maximum when I only need the total water. I keep two unresolved boundaries and the maxima of the already processed outside ranges. The smaller summary tells me which next column can be settled exactly. This is a proof about a limiting wall, not a rule to move pointers because an array happens to have two ends.

Use this when unit-width bars form a fixed one-dimensional profile, heights are nonnegative and the desired result is total trapped volume. The original positions matter. The array need not be sorted. If every water depth is required, [prefix/suffix summaries](prefix-suffix-maximum.md) can be easier to inspect. If boundaries arrive from the left and unresolved layers matter, compare the [basin stack](monotonic-stack-basins.md).

## Preconditions and state

The compiled method rejects null and negative heights, accepts emptiness and preserves all input values. Heights may use the full nonnegative int range. The total is long. There is no concurrent mutation.

Before an iteration, `leftMax` is the maximum of original indices before left. `rightMax` is the maximum of original indices after right. Empty outside ranges have maximum zero because the terrain domain is nonnegative. `volume` contains exactly the water at all processed positions. The unresolved range is the inclusive interval from left through right.

## Why the smaller summary is enough

Suppose leftMax <= rightMax and we process i=left. Its true inclusive left maximum is max(leftMax,height[i]). Its true inclusive right maximum includes the current bar and all already processed right bars, so it is at least both height[i] and rightMax. Since rightMax >= leftMax, that true right maximum is at least max(leftMax,height[i]). The smaller true maximum is therefore the known inclusive left maximum.

After updating leftMax with the current bar, leftMax-height[i] is exact water at i. This argument still works when the current bar exceeds both old summaries. The current bar belongs to both inclusive maxima and then contributes zero. It does not require pretending that the opposite processed wall exceeds a new record bar.

The right branch is symmetric. Each branch adds one correct contribution and extends exactly one outside range. It preserves the invariant and shrinks the unresolved range by one. When left passes right, every column has been counted once. The loop terminates after n iterations.

## Template implementation

```java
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
```

This is the exact method in the [complete RainWater class](../04-arrays/src/main/java/atlas/arrays/RainWater.java). The excerpt needs its owning class, `Work` record and private validation helper. It is not a standalone Java file. Run `mvn -pl 04-arrays -am test` from the repository root. The [source note](../04-arrays/notes/23-trapping-rain-water.md) includes the whole class and actual output.

![Diagram: rainwater two pointers](diagrams/rainwater-two-pointers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Outside maxima start at 0 and 0<br/>Unresolved: 4, 2, 0, 3, 2, 5"] --> B["Equal summaries: process left 4<br/>leftMax becomes 4, add 0"]
 B --> C["rightMax 0 is smaller<br/>Process right 5, add 0; rightMax becomes 5"]
 C --> D["leftMax 4 stays no greater than rightMax 5<br/>Settle left heights 2, 0, 3, 2"]
 D --> E["Add depths 2, 4, 1, 2<br/>Total 9, no unresolved columns"]
 E --> F["A moved boundary means exact output was settled<br/>No discarded uncounted basin"]
```

</details>

[Editable source](diagrams/rainwater-two-pointers.mmd).

## Dry run and cost

For `[4,2,0,3,2,5]`, the first two iterations establish maxima four and five. The next four all process the left side, adding two, four, one and two. There are six algorithm visits. The validation pass checks six heights separately. No array or stack is allocated by the algorithm; the returned fixed-size Work record is constant space.

Time is Theta(n), including profiles with no trapped water. Auxiliary space is O(1). Empty input performs no loop step. For `[3,0,3]`, equal maxima may choose either side if the branch and proof agree; this implementation chooses left on equality. It does not skip the center just because the pointers meet.

## Variants and failure conditions

A current-endpoint comparison can also support a correct algorithm, but its proof needs the relation between historical maxima and opposite witnesses created by earlier moves. Do not replace this branch with height[left] <= height[right] while keeping an unrelated invariant paragraph. Our tests and exact excerpt refer to processed maxima.

A split at an actual global maximum also gives two one-sided scans because that maximum is a real opposite wall. Computing the maximum first changes the schedule, not the target volume. Neither version solves a two-dimensional escape-path problem. Varying widths would change contributions and overflow reasoning. Negative elevations would invalidate the empty-maximum-zero convention and are rejected rather than silently reinterpreted.

Sorting breaks the profile. Moving both boundaries in one step without settling both outputs can lose a column. Choosing the larger maximum can overfill a basin because its opposite true maximum may be smaller. Using int for the total can overflow even though each individual depth fits int.

## Practice and revision

Hard [Trapping Rain Water, 42](../problem-sets/rainwater-and-warmer-days.md) is the direct exercise. Easy [strict-right maximum replacement](../problem-sets/replace-elements-with-greatest-element-on-right-side.md) is a summary warm-up, with different inclusion and mutation rules. Medium [Daily Temperatures, 739](../problem-sets/rainwater-and-warmer-days.md) is a stack transfer, not a two-pointer water formula.

Explain the processed ranges before giving the loop. Why does a new record current bar cause no problem? Why can the center be processed once under an inclusive loop? What precisely is counted by Work.scans? Compare with [columns versus layers](../comparisons/rainwater-columns-vs-layers.md), return to [Arrays](../04-arrays/README.md) or the [repository root](../README.md). This guide supports source row 04.23 only; it does not complete every later Two Pointers occurrence.
