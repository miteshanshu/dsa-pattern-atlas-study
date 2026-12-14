# Sliding Window Median

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Start with the answer for one array

Take `1 3 -1 -3 5 3 6 7` and a window of size 3. The six window medians are 1, -1, -1, 3, 5 and 6. The window `1 3 -1` sorts to `-1 1 3`, and the middle value is 1. The window `3 -1 -3` sorts to `-3 -1 3`, and the middle is -1.

Sorting every window gives the right answer and costs a sort per window. The question of this row is how to keep the middle of a window without sorting it again each time it moves. The two ways taught here are two heaps with lazy deletion and two ordered multisets. Both keep the window split into a lower half and an upper half, and both read the median from the edge between the halves.

The PDF maps this row to two techniques, Two Heaps + Lazy Deletion and Balanced Ordered Sets. The earlier rows of this chapter kept a count, a sum or a deque. This row keeps a split of the window by rank.

## What the task asks

I get an integer array `nums` and a window size `k` with `1 <= k <= nums.length`. For every window of `k` consecutive values I return the median. For an odd `k` the median is the middle value. For an even `k` it is the mean of the two middle values, which can end in .5. The values can be any `int`, so the sum of the two middle values can be larger than an `int`. The classes add them as `long` before halving. A null array, or a `k` outside the range, throws.

## The one idea

Keep two halves of the window. The lower half holds the smaller `ceil(k/2)` values and the upper half holds the rest. Every value in the lower half is at most every value in the upper half. Then the median is the largest value of the lower half for an odd `k`, and the mean of the largest of the lower half and the smallest of the upper half for an even `k`.

![Diagram: Sliding Window Median](../diagrams/19-sliding-window-median.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Split the window: lower half, upper half"] --> B
 B["New value joins the half it fits"] --> C
 C["Old value leaves its half"] --> D
 D["Rebalance: halves differ by at most one"] --> E
 E["Read the median at the edge"]
```

</details>

[Editable diagram](../diagrams/19-sliding-window-median.mmd).

A move of the window does three things. The new value joins one half. The value that left the window is removed from the half that holds it. If the halves are no longer the right sizes, one value crosses from the larger half to the smaller one. One crossing is always enough, because each step changes a size by one.

## Two ways to remove a value

The hard part is the removal. A heap can give its top, but it cannot find an arbitrary value fast.

**Lazy deletion with two heaps.** The lower half is a max-heap and the upper half is a min-heap. To remove a value, do not search. Write the value in a table of pending removals, and fix the sizes by logic. The stale entry stays in its heap until it reaches the top. Whenever a top is touched, the code discards it if the table says it is owed. The classes keep the tops clean after every step, so the median is always read from a real value. See [TwoHeapsLazyMedian](../src/main/java/atlas/window/TwoHeapsLazyMedian.java).

**Exact removal with ordered multisets.** Each half is a sorted map from a value to how many copies it holds. A sorted map in Java is a balanced tree, so it finds, removes and reads both ends in logarithmic time. The removal is exact and nothing stale is left. See [OrderedMultisetMedian](../src/main/java/atlas/window/OrderedMultisetMedian.java).

The [comparison page](../comparisons/sliding-median-heaps-versus-ordered-sets.md) sets them side by side.

## Which half does a value belong to

When a new value arrives, it goes to the lower half if it is at most the top of the lower half, and to the upper half otherwise. When a value leaves, the same test finds its half. If it is smaller than the top of the lower half, it can only be in the lower half, because everything in the upper half is at least that top. If it equals the top of the lower half, a copy is there. If it is larger, it can only be in the upper half. Equal values at the edge can sit on either side, and the code treats the copies as interchangeable.

## A trace of the sample

The ledger on [its own page](../worked-examples/sliding-median-ledger.md) shows the heaps after every step. The short version for `1 3 -1 -3 5 3 6 7` with `k = 3`:

- After the first three values the lower half holds `1` and `-1` and the upper half holds `3`. The median is 1.
- Adding `-3` and removing `1` leaves the lower half as `-1 -3` and the upper half as `3`. The median is -1.
- Later, removing `-3` from the lower half leaves a stale entry at the bottom of its heap. It is owed in the table and stays there, because it is not at the top. The median is read from the top, 5, and is right.

Over the whole run the heap version discards 4 stale entries, moves 4 values across the edge and holds at most 5 entries at once. The ordered-set version also moves 4 values and holds at most 4 distinct keys at once.

## Cost

Brute force sorts each window: O(n k log k). With ordered multisets each step costs a few operations of O(log k), so the run is O(n log k) time and O(k) space. With lazy heaps each step costs a few heap operations on a heap that can hold stale entries. Each added value creates one entry, so a heap never holds more than `n` entries, and the run is O(n log n) time and O(n) space in the worst case. In practice the stale entries are discarded as they reach the top.

## Mistakes worth naming

- Adding two `int` middle values as `int`. They can overflow. Add as `long`, then divide by 2.0.
- Removing from the wrong half. Test the removed value against the top of the lower half, not against the median.
- Reading a median while a stale entry sits on top of a heap. Clean the top after every removal and every move.
- Counting stale entries in the sizes. The sizes must count only live values, or the balance is wrong.
- Moving more than one value per step, or none when the halves differ by two.
- Using subtraction in a comparator for `int` values. `a - b` overflows for large values. The classes use `Integer.compare` through the natural ordering.
- Expecting an exact removal from a heap. A heap supports only the top, which is why the table of pending removals exists.

## Recognizing it in a problem

The cues are these. A window moves over a sequence and asks for a rank statistic: a median, a quantile, or the sum of the middle values. The window needs both an insertion and a removal of arbitrary values. If the question asks only for a maximum or a minimum, a [monotonic deque](15-maximum-in-every-sliding-window.md) is lighter. If values never leave, as in a stream, a plain pair of heaps with no lazy table is enough.

## Habits that keep it correct

Write the step in the same order every time: add, balance, remove, balance, read. Test against a sorted-window oracle on small arrays with many duplicates, and with the extreme `int` values. The tests in this lesson check 3000 random arrays of length 1 to 18 with values drawn from 1, 2, 4 and 30 distinct numbers, against both classes.

## Questions to answer before moving on

1. Why is one crossing between the halves enough after each step?
2. How does a removal find its half without a search?
3. Why can a stale entry sit in a heap without breaking the median?
4. Why do the ordered multisets need no table of pending removals?
5. What goes wrong if two `int` middle values are added as `int`?

## Where to go next

The [proof page](../explanations/sliding-median-proof.md) turns these claims into invariants. The [contract page](../explanations/sliding-median-contract.md) fixes the input rules and the return type. The [comparison](../comparisons/sliding-median-heaps-versus-ordered-sets.md) puts the two structures next to sorting each window. The [worked ledger](../worked-examples/sliding-median-ledger.md) follows the sample step by step. The [practice set](../problem-sets/sliding-median-practice.md) lists three problems, and the solutions are [X-Sum I](../solutions/x-sum-3318.md), [X-Sum II](../solutions/x-sum-large-3321.md) and [MK Average](../solutions/mk-average-1825.md). The reusable patterns are [Two Heaps and Lazy Deletion](../../patterns/two-heaps-lazy-deletion.md) and [Balanced Ordered Sets](../../patterns/balanced-ordered-sets.md).
