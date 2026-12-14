# Record every comparison, not only the exchanges

[Sorting Algorithms](../07-sorting-algorithms/README.md) | [Repository](../README.md)

![Diagram: Record every comparison, not only the exchanges](diagrams/bubble-last-exchange.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Pass 1
4 1 3 2"] --> B["Compare 4 with 1
1 4 3 2"]
 B --> C["Compare 4 with 3
1 3 4 2"]
 C --> D["Compare 4 with 2
1 3 2 4"]
 D --> E["Pass 2 keeps 1 then 3
Then swaps 3 with 2"]
 E --> F["Pass 3 compares 1 with 2
No swap confirms finish"]
```

</details>

[Editable diagram](diagrams/bubble-last-exchange.mmd) | [SVG](diagrams/bubble-last-exchange.svg)

The trace records actual compared values, pair index, active bound, pass number, swap decision and an immutable array snapshot after each comparison. It does not hide unchanged comparisons. Those comparisons explain why swap count and total work differ.

## Six comparisons for [4,1,3,2]

1. Pass 1, bound 3, j=0. Compare 4 and 1. Swap, giving [1,4,3,2], lastExchange=0.
2. Pass 1, bound 3, j=1. Compare 4 and 3. Swap, giving [1,3,4,2], lastExchange=1.
3. Pass 1, bound 3, j=2. Compare 4 and 2. Swap, giving [1,3,2,4], lastExchange=2. End pass with next bound 2.
4. Pass 2, bound 2, j=0. Compare 1 and 3. No swap, state [1,3,2,4], lastExchange remains 0 for this pass.
5. Pass 2, bound 2, j=1. Compare 3 and 2. Swap, giving [1,2,3,4], lastExchange=1. End pass with next bound 1.
6. Pass 3, bound 1, j=0. Compare 1 and 2. No swap, state [1,2,3,4], lastExchange remains 0. End pass and stop.

The result is six comparisons, four swaps, three passes. The starting inversions are 4/1, 4/3, 4/2 and 3/2. Four required exchanges do not imply four comparisons. The no-swap comparisons are real work too.

## A larger skipped suffix

For [3,1,2,4,5], the first pass makes four comparisons, with the last swap at j=1. Positions 2, 3 and 4 contain [3,4,5], already final. The next pass compares only positions 0 and 1. Total comparisons are five rather than the fixed baseline's ten. The next bound is the left index of the last swapped pair, not the number of swaps.

## Identity as well as value

For [2A,1B,2C,1D], the first pass gives [1B,2A,1D,2C]. The next gives [1B,1D,2A,2C]. A stays before C and B before D. Plain int snapshots cannot identify the two 2s, so the stableItems tests also check object reference order.

## Snapshot costs

One n-value snapshot is retained per comparison. Quadratic comparisons can mean cubic many stored integers and cubic copying work. This is why trace rejects inputs longer than 64 before mutation. Ordinary adaptive sorting has no retained snapshots and uses constant auxiliary space.

Returned lists cannot be edited. Their integers are snapshots, not borrowed array cells, so later input mutation cannot change an earlier record. Tests replay every comparison and full state rather than merely checking the final sorted array.

Run the [demo](../07-sorting-algorithms/src/main/java/atlas/sorting/AdjacentBubbleDemo.java) after the root build. Compare its six records with this trace, then identify the suffix each next pass may skip. Return to the [main note](../07-sorting-algorithms/notes/01-bubble-sort.md) and [pass guide](../patterns/repeated-sorting-passes.md).
