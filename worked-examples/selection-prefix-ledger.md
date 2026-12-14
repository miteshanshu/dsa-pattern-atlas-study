# Keep scan decisions and pass snapshots separate

[Sorting Algorithms](../07-sorting-algorithms/README.md) | [Repository](../README.md)

![Diagram: Keep scan decisions and pass snapshots separate](diagrams/selection-prefix-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["i=0: 4 2 3 1
Candidate path: 0, 1, 1, 3"] --> B["3 comparisons, one swap
1 | 2 3 4"]
 B --> C["i=1: candidate stays 1
2 comparisons, no swap"]
 C --> D["1 2 | 3 4"]
 D --> E["i=2: candidate stays 2
1 comparison, no swap"]
 E --> F["6 comparisons total
1 swap, 2 writes, 3 passes"]
```

</details>

[Editable diagram](diagrams/selection-prefix-ledger.mmd) | [SVG](diagrams/selection-prefix-ledger.svg)

The library trace returns one record per outer pass. Each record holds fixedIndex, minimumIndex, before, after, comparison count and whether a swap happened. It does not pretend to retain every inner scan. I expand those scan decisions here to connect the counters to the code.

## Complete scan for [4,2,3,1]

Start i=0, minimum=0 and before=[4,2,3,1]. j=1 compares 2<4, true, so minimum becomes 1. j=2 compares 3<2, false. j=3 compares 1<2, true, so minimum becomes 3. Only after j reaches n does the exchange happen. The after snapshot is [1,2,3,4]. The record says comparisons=3 and swapped=true.

Start i=1 with a fresh candidate minimum=1. j=2 compares 3<2, false. j=3 compares 4<2, false. minimum remains 1, after equals before, comparisons=2 and swapped=false. The prefix [1,2] is now certified even though the input already looked sorted after the previous pass.

Start i=2, minimum=2. j=3 compares 4<3, false. No exchange. comparisons=1. The singleton at index 3 is automatically the final maximum. Total comparisons=6, swaps=1, writes=2, passes=3.

## No swap does not certify the suffix

For [1,3,2], pass 0 makes two comparisons, keeps minimum=0 and does not write anything. The suffix [3,2] is still unsorted. Pass 1 selects index 2 and swaps, giving [1,2,3]. Returning after the no-swap pass would be wrong.

This differs from a complete adjacent bubble pass with no exchanges, which checked every adjacent ordering relation. Selection only certified that the front value was smallest. Use the proof attached to the actual loop, not an early-stop rule borrowed from another sorter.

## A tie and a worst-swap example

For [5,1,4,1], strict comparison keeps the first 1 at index 1. After pass 0 the array is [1,5,4,1]. Pass 1 selects the last 1, giving [1,1,4,5]. The last pass does not swap. Six comparisons and two swaps.

For [2,3,4,1], pass states are [1,3,4,2], [1,2,4,3] and [1,2,3,4]. All three passes exchange. In contrast, reverse [4,3,2,1] gives [1,3,2,4], [1,2,3,4], then an unchanged pass. Reversal makes two swaps, not the maximum three.

## Identity and retained output

[2A,2B,1C] exposes instability because the first exchange gives [1C,2B,2A]. stableItems produces [1C,2A,2B] through three writes and no pair swap. The JUnit tests check object references, not only keys.

Each Pass contains two copied n-element lists, and there are max(0,n-1) passes. Retained output is quadratic, even though ordinary sorting needs constant auxiliary state. trace rejects n>64 before changing the array. The returned pass list and nested before/after lists are immutable, and later changes to the input array cannot alter earlier snapshots.

Tests replay every recorded pass using an independent range-minimum oracle, compare the first minimum index, exact before/after arrays, swap choice, count and prefix ordering. A final sortedness check alone would not catch a wrong recorded minimum index. Run the [demo](../07-sorting-algorithms/src/main/java/atlas/sorting/MinimumSelectionDemo.java) and compare its actual records, then return to the [main note](../07-sorting-algorithms/notes/02-selection-sort.md).
