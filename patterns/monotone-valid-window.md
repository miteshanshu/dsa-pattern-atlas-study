# Sliding Window, when valid

## Central idea

A variable-length sliding window keeps a contiguous range and advances its boundaries without going backwards. The important question is not whether the input says longest. It is whether discarded starts can be proved useless for every later end.

For a nonnegative exact-sum target, a sum above target cannot be repaired by appending more nonnegative values. For at most k zeros, an over-budget range cannot be repaired by appending any binary value. These two predicates justify safe left-boundary removal, but their equality and update rules are not identical.

The original source qualifier when valid is preserved deliberately. This guide teaches the two tested predicates in the [Longest Subarray row](../04-arrays/notes/14-longest-subarray.md), not every later fixed-window, monotonic-queue or distinct-item problem.

## Recognition and preconditions

Ask whether extending the right end can reduce the quantity that made a start invalid. If yes, the proposed discard needs another argument. With signed sums, adding a negative can repair an overshoot. With nonnegative sums, it cannot. With zero counts, adding a one leaves the cost unchanged and adding a zero increases it; neither lowers it.

The input must remain in its declared domain throughout the proof. LongestTargetRanges.byNonnegativeWindow checks every value before shortcuts and rejects negatives. ZeroBudgetWindows validates binary input and a nonnegative budget. Neither method changes the array. Null is rejected. Empty inputs are explicit helper extensions.

The exact compiled method uses Range and better from [LongestTargetRanges](../04-arrays/src/main/java/atlas/arrays/LongestTargetRanges.java), plus Objects. It is not a standalone pasted judge class.

## Template implementation

```java
  public static Range byNonnegativeWindow(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    for (int value : values) {
      if (value < 0) throw new IllegalArgumentException("nonnegative values required");
    }
    Range best = new Range(0, 0);
    if (target < 0) return best;
    int left = 0;
    long sum = 0;
    for (int right = 0; right < values.length; right++) {
      sum += values[right];
      while (left <= right && sum > target) sum -= values[left++];
      // Keep leading zeros on equality: removing them would lose the longest candidate.
      if (sum == target && left <= right) best = better(best, left, right + 1);
    }
    return best;
  }
```

## Invariant and discard proof

After adding the current right value, sum represents exactly [left,right+1). If it exceeds target, every candidate with that same left and any later end also exceeds target, since future additions are nonnegative. Removing that left is permanent safe elimination. Repeating this argument restores sum<=target.

Every discarded earlier start is invalid for this end. The retained start is the earliest not yet ruled out. When sum equals target and the range is nonempty, it therefore yields the longest matching range ending here. When sum is smaller, moving left cannot increase it, so no later start can create an equality that was missed at this end. Keep the best across ends, using the explicit earliest-start tie rule.


![Diagram: window validity proof](diagrams/window-validity-proof.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Nonnegative exact-sum window exceeds target"] --> B["Adding future values cannot lower its sum"]
 B --> C["Discard this left boundary by removing its value"]
 C --> D["Repeat until sum is at most target"]
 D --> E["On equality, earliest remaining left maximizes length"]
 E --> F["Signed counterexample: 3 then -2 can repair sum 3 to 1"]
 F --> G["Therefore the discard proof requires nonnegative values"]
```

</details>

[Editable diagram source](diagrams/window-validity-proof.mmd).

For [0,1,0,2,0], target three, sums through successive right ends are zero, one, one, three, three. Left stays zero. The last two candidates have lengths four and five. A zero at the beginning is not redundant for a length objective. Shrink only on greater-than, never on equality.

For [2,0,0], target zero, reading two triggers its removal, leaving an empty range. That is not a returned match. Reading the next two zeros yields lengths one and two. The explicit nonempty check separates an empty repair state from a valid nonempty answer.

## Budget-window contrast

For at most k zeros, maintain zeros rather than the numeric sum. Add the new zero cost, remove left items while zeros>k, then maximize the valid width. The [complete practice](../problem-sets/max-consecutive-ones-iii.md) supplies both compiled baseline and optimized class, official examples and the full invariant. Removing several ones may not lower zero count, so full restoration can require multiple removals in one right step.

For [1,1,0,0,1,1,1], budget one, the second zero invalidates the prefix. Removing its first two ones changes no zero count. Removing the first zero restores validity at left three, and the last three ones grow the range to length four. The desired output is an at-most-budget length, not exactly k flips.

## Costs, strengths and limits

Validation takes O(n). The scan advances right n times and left no more than n times over its entire run. Thus valid-input time is Theta(n), not quadratic despite nested loops. Extra state is O(1); no map or copied range is needed. Nonnegative sums use long. Zero counts and widths fit int. No sort is performed.

This deterministic time and small state are strengths when the preconditions hold. The limitation is the discard proof. On [3,-2], target one, removing three after overshoot loses the eventual matching length two. Equal-zero/one balance is also not a monotone budget: later values can repair imbalance. Use [earliest prefix boundaries](earliest-prefix-boundary.md) for that transformed equality instead.

Fixed-size windows need a different condition: removing one old item and adding one new item updates a range whose length is predetermined. Monotonic queues maintain extrema within windows, while distinct-item budgets need counts and a separate validity state. Those variants are related but not implemented or completed by this guide.

## Mistakes and choosing an alternative

Do not shrink on equality for longest exact nonnegative sums. Do not skip whole-input validation after an early target check. Do not subtract an item without advancing left or advance left without updating cost. Do not use a lazy-window proof for a loop that claims to restore validity after every step. Do not count every inner while as n work for every outer iteration; pointers never reset.

Practice [Max Consecutive Ones III, Medium 1004](../problem-sets/max-consecutive-ones-iii.md), then compare [Contiguous Array, Medium 525](../problem-sets/contiguous-array.md). Read the [decision comparison](../comparisons/longest-window-vs-earliest-prefix.md) and [contract-switch worked example](../worked-examples/recognise-longest-range-contract.md). For revision, state exactly what grows, what is invalid, why that invalidity persists, and which output is measured after repair.

The [USACO discussion](https://usaco.guide/gold/sliding-window) distinguishes fixed-size windows from two forward-moving boundaries. Its partially fetched code is not copied or claimed as fully inspected. The official [1004 statement](https://leetcode.com/problems/max-consecutive-ones-iii/) supplies the at-most-flip contract. The exact nonnegative-sum proof above is stated and tested independently.
