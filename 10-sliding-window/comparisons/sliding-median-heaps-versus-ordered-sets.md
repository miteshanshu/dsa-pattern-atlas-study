# Heaps Versus Ordered Sets for a Sliding Median

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Three ways to get the same medians

The task is to find the median of every window of `k` values. Three methods answer it, and all three exist as code in this repository. I did not time them. The costs below come from the loops.

![Diagram: Heaps Versus Ordered Sets for a Sliding Median](../diagrams/sliding-median-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Median of every window of size k"] --> B
 B["Sort each window: O of n k log k"] --> C
 C["Two heaps, lazy deletion: O of n log n"] --> D
 D["Two ordered sets: O of n log k"]
```

</details>

[Editable diagram](../diagrams/sliding-median-methods.mmd).

## Method 1: sort every window

Copy the window, sort it and read the middle. This is `SlidingMedianOracle`. It needs O(k log k) per window, so O(n k log k) overall, and O(k) extra space. For `k` near 50000 and `n` of 100000 that is billions of steps. For a window of a dozen values it is the clearest way to check an answer, and it is the oracle in the tests.

## Method 2: two heaps with lazy deletion

A max-heap holds the lower half and a min-heap holds the upper half. A value that leaves is written to a table of pending removals and stays in its heap until it reaches the top. This is `TwoHeapsLazyMedian`. Each step does a handful of heap operations. A heap can hold stale entries, and each added value makes one entry, so a heap never holds more than `n` entries. The time is O(n log n) and the space is O(n) in the worst case. The stale entries make the cost depend on the data, and the counters in the trace show it.

## Method 3: two ordered multisets

Each half is a sorted map from a value to its number of copies. This is `OrderedMultisetMedian`. Every removal is exact, and each map holds at most `k` live values, so the run is O(n log k) time and O(k) space. Java's sorted map is a balanced tree, so reading the first and last key is also logarithmic.

## Side by side

| Method | Time | Space | Removal |
| --- | --- | --- | --- |
| Sort each window | O(n k log k) | O(k) | Not needed |
| Two heaps, lazy deletion | O(n log n) | O(n) | Pending table, stale entries |
| Two ordered multisets | O(n log k) | O(k) | Exact, by key |

## Which one to use

For small windows, write the sort first and use it to test the faster code. When the structure must support removal of arbitrary values and a language has a sorted map or a balanced set, the ordered-set version is the simplest to get right, because it has no stale entries. The heap version is the one to know when only heaps are at hand, or when an interview asks for it by name. If values never leave, as in a stream of numbers, plain heaps with no table are enough, and that case is the heap chapter's median problem, not this one.

## What the tests compare

`SlidingMedianTest` compares both classes with the sorting oracle on 3000 random arrays of length 1 to 18, with values drawn from 1, 2, 4 and 30 distinct numbers, so duplicates at the edge are common. It also pins the counters of the sample, checks the extreme `int` values and checks that the two classes agree on 100000 random values with a window of 50001. The standalone practice natives are compared with their own oracles in a separate harness.

## A note on the choice of key

Both classes keep `int` values and use their natural order. A comparator written as `a - b` would overflow for large values, so none of the code uses one. A key that is a pair, such as a count and a value, needs a comparator on both parts, as the X-Sum II solution shows.
