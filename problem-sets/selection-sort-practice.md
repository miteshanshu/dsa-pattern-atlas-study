# Use the contract to decide whether selection fits

[Sorting Algorithms](../07-sorting-algorithms/README.md) | [Repository](../README.md)

![Diagram: Use the contract to decide whether selection fits](diagrams/selection-sort-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read output and limits first"] --> B["Easy 1051
Small input, mismatched positions"]
 B --> C["Selection on a copy fits
Original positions stay available"]
 C --> D["Medium 215
Rank counts duplicate occurrences"]
 D --> E["Bounded keys permit counting
Repeated scans may be too slow"]
 E --> F["Hard 41
Linear time required"]
 F --> G["Place valid values directly
Do not selection-sort first"]
```

</details>

[Editable diagram](diagrams/selection-sort-practice.mmd) | [SVG](diagrams/selection-sort-practice.svg)

The complete official statements, titles, difficulties, free-access flags and Java starters were checked on 25 November 2026. No personal solve or online acceptance is claimed. The solution files are original and locally tested as isolated native classes. Easy directly practises selection; Medium and Hard test whether I reject it when constraints or output point elsewhere.

## Easy 1051, Height Checker

[Official task](https://leetcode.com/problems/height-checker/) asks for the number of indices different from nondecreasing expected height order. n is 1 through 100 and heights are 1 through 100. This is small enough for selection on a clone. It asks for mismatches, not minimum swaps.

Hint 1: Do not sort away the original positions. Hint 2: Make a clone and fix its next expected value with a suffix-minimum scan. Hint 3: Compare corresponding positions only after the clone is sorted. For [1,1,4,2,1,3], expected is [1,1,1,2,3,4] and indices 2, 4 and 5 differ. The answer is 3.

The [separate selection solution](../solutions/height-checker-selection-1051.md) includes the exact native function. It is a new variant; the earlier bubble solution remains byte-for-byte unchanged.

## Medium 215, Kth Largest Element in an Array

[Official task](https://leetcode.com/problems/kth-largest-element-in-an-array/) asks for the kth element in descending sorted order, counting duplicates. It asks whether sorting can be avoided. n can reach 100000, with values restricted to -10000 through 10000.

Hint 1: Repeated maximum selection is O(nk) and becomes quadratic when k is large. Hint 2: The bounded integer domain is smaller than the maximum input. Hint 3: Count each key at value+10000, then scan buckets downward subtracting frequencies until the requested rank is covered. For [3,2,3,1,2,4,5,5,6] and k=4, ranks are 6,5,5,4, so return 4 rather than the fourth distinct value.

The [complete bounded-domain solution](../solutions/kth-largest-bounded-215.md) is not Quickselect and does not sort the array. Its fixed-size frequency table is permitted by this task's exact range. Do not generalise it to all signed ints without changing the resource analysis. Heap and partition alternatives are explained, not claimed implemented here.

## Hard 41, First Missing Positive

[Official task](https://leetcode.com/problems/first-missing-positive/) requires O(n) time and O(1) auxiliary space. n can reach 100000, with any signed int value. Sorting first would miss the required time bound.

Hint 1: The answer lies in 1 through n+1. Hint 2: A valid value v can be placed at index v-1. Hint 3: Swap only when 1<=v<=n and the destination does not already contain v. Stay at the same scan index after a swap because the displaced value may also need placing. For [3,4,-1,1], the placement states can be [-1,4,3,1], [-1,1,3,4], [1,-1,3,4]. Index 1 lacks 2, so return 2.

The [complete placement solution](../solutions/first-missing-positive-placement-41.md) explains the duplicate guard and a global swap bound. This is not a claim that ordinary selection sort became linear. It is an extension in recognising when a direct destination replaces repeated scans.

## Revision without guessing the algorithm

Explain why [3,2,1] has two mismatched positions but three inversions and why neither equals a general selection-sort swap count. Explain why a rank query counts duplicate occurrences. Explain why out-of-range values must be tested before building an index in the Hard task. Return to the [main lesson](../07-sorting-algorithms/notes/02-selection-sort.md), [minimum scan](../patterns/minimum-selection-scan.md) and [movement guide](../patterns/distant-swap-placement.md).
