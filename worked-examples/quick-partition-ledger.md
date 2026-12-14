# Quick Sort Partition Ledger

![Diagram: 05-quick-ledger](../07-sorting-algorithms/diagrams/05-quick-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["3 1 3 5 2 3; pivot 3"] --> B["1 3 3 5 2 3; small value placed"]
 B --> C["1 3 3 3 2 5; large value placed"]
 C --> D["1 2 3 3 3 5; equal band indices 2 to 4"]
 D --> E["Partition left range 1 2 around 1"]
 E --> F["Sorted; 8 examined values across 2 partitions"]
```

</details>

This ledger records the actual FIRST-policy implementation, not a rearrangement chosen only to look tidy. Run `PivotPartitionDemo` from the sorting module after the Java build. The main note contains the complete six-iteration first partition.

## First partition

Input `[3,1,3,5,2,3]`, pivot 3. The scan sees 3,1,3,5,3,2. It performs six `Integer.compare` calls. The three exchanges are positions 0/1,3/5 and 1/4. The output is `[1,2,3,3,3,5]`, with equal band `[2,5)`. The equal values are finished, while `[0,2)` and `[5,6)` are the remaining children.

The right child is shorter and already trivial. The current frame loops on the left child. Its first pivot is 1. It examines 1, then 2. Moving 2 toits right region is a self-exchange and is not counted as a swap. The new equal band is `[0,1)`. Both children are trivial.

## Actual totals

Eight examined values, eight key comparisons, three non-self exchanges, two partitions and one simultaneous nontrivial frame. That is six array writes from counted exchanges. The trace stores detached immutable lists before and after each partition plus a final result. Changing the original array later does not rewrite the record.

## All-equal contrast

Twelve 7 sunder MEDIAN_OF_THREE need one partition. Examined=12, sampling comparisons=3, total key comparisons=15, swaps=0 and maxFrames=1. The equal band covers the entire array. There is no recursive child work.

## Bad-pivot contrast

For descending distinct input and FIRST, each pivot is the largest active value for this exchange order. The equal band is at the right edge. The remaining values are still descending. The examined lengths are n,n-1,...,2, totaling n(n+1)/2-1. The larger child runs in the same frame, so maxFrames remains 1. Tests verify the exact formula at n=2000. This is not a timing claim.

## What the ledger does not show

The first partition happened to leave both sides ordered in the small example. That is not a postcondition. A different input can leave each side mixed. The equal-key order is not stable. A complete-array trace uses more storage than ordinary sorting. A fixed seed reproduces a path but is not an expected-time measurement.

Use [contracts](../comparisons/quick-partition-contracts.md) to decide unfinished ranges and [divide and conquer](../patterns/partition-divide-and-conquer.md) to justify their independence. Sources [Princeton](https://algs4.cs.princeton.edu/23quicksort/) and [Open Data Structures](https://opendatastructures.org/ods-java/11_1_Comparison_Based_Sorti.html); all numeric ledgers here come from this repository's implementation and counter tests.

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)
