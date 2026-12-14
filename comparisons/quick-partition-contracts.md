# Partition Return Contracts

![Diagram: 05-quick-contracts](../07-sorting-algorithms/diagrams/05-quick-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["Alternative partition contracts"]
 N1["Lomuto final index: exclude that index"]
 N2["Hoare boundary: retain both boundary sides"]
 N3["Three-way equal band: exclude the band"]
 N4["Derive recursion from that specific contract"]
 N0 --- N1
 N1 --- N2
 N2 --- N3
 N3 --- N4
```

</details>

Two functions called partition can return different kinds of information. Their recursion bounds are not interchangeable. I write down the postcondition first, then derive which ranges are unfinished.

| Scheme and chosen convention | Postcondition | Unfinished half-open ranges |
| --- | --- | --- |
| Lomuto with last pivot and <=test | Pivot at p; left <=pivot, right >pivot | `[lo,p)` and `[p+1,hi)` |
| Hoare with inclusive returned j | Left `[lo,j]` <=pivot; right `[j+1,hi)` >=pivot; pivot not necessarily final | `[lo,j+1)` and `[j+1,hi)` |
| This three-way partition | `[lo,lt)`<pivot, `[lt,gt)`==pivot, `[gt,hi)`>pivot | `[lo,lt)` and `[gt,hi)` |

These are named conventions, not a claim that every implementation uses the same comparisons. For example, changing Lomuto's <=to<changes where equal keys go but still returns a final pivot occurrence. Hoare must ensure its returned split makes progress for the chosen starting pointers and pivot selection.

## Concrete contrast

With `[2,1,2]`, a standard last-pivot Lomuto<=partition returns 2 and leaves the two-element left side unfinished. This three-way partition around 2 returns equal band `[1,3)` and leaves only a singleton left side. On n all-equal values, that Lomuto rule repeatedly leaves n-1 values and does quadratic work. A correct equal-stopping two-way scan can split duplicates much more evenly; do not say every two-way scheme degenerates on all-equal input.

A Hoare boundary is not an item certified in its final location. Excluding it as if it were a Lomuto pivot can leave an unsorted occurrence. Including a Lomuto final pivot in a child can prevent progress. Including the whole three-way equal band wastes work or loops.

## Choose the contract from the problem

For only two categories, a predicate boundary is enough. For three labels, one fixed-label pass is enough. For a complete general sort with duplicate keys, the equal band avoids re-sorting every copy of the pivot. For stable index-aware counting, use the buffered stable split in [315](../solutions/smaller-right-stable-partition-315.md), not these unstable exchanges.

All these single-pass partitions use O(m) time on m values and constant state when swapping in place. The complete sort's cost also depends on pivot balance and recursion strategy. Stability is a separate property. [Merge sort](../07-sorting-algorithms/notes/04-merge-sort.md) chooses the left occurrence on equal keys to preserve order; quicksort's swaps do not promise that.

## Mistakes and revision

A correct local loop can still feed incorrect recursion bounds. Prove a nonempty finished region or a strict split, test empty and singleton children, and inspect duplicate-only input. The actual [template](../07-sorting-algorithms/src/main/java/atlas/sorting/PivotPartitionTemplates.java) returns `Band`, not int, so the two boundaries stay visible. [Four-region guide](../patterns/four-region-partitioning.md) supplies the invariant and [pivot guide](../patterns/quick-pivot-selection.md) separates balance from correctness.

[Princeton](https://algs4.cs.princeton.edu/23quicksort/) explicitly distinguishes Hoare's boundary behavior from a final pivot position. [Open Data Structures](https://opendatastructures.org/ods-java/11_1_Comparison_Based_Sorti.html) supports the three-way contract. The Lomuto table is a direct postcondition derivation for the named last-pivot<=variant, not copied code or a claim about all implementations.

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)
