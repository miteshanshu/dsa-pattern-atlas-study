# Keep one rank interval

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)

## A rank question does not need both branches

Selection asks for the value that would occupy a chosen sorted position. The rank counts duplicates. It does not ask for every position to be sorted. Start with the [three-region partition](three-region-rank-partition.md), then use its equal band to decide which values can still contain the answer.

The source technique is Selection Algorithm. This guide uses the runnable [RankSelection class](../07-sorting-algorithms/src/main/java/atlas/sorting/RankSelection.java). The [main note](../07-sorting-algorithms/notes/15-quickselect.md) includes the complete compiled source, API contracts, practice links and costs. Read array indexing and partition postconditions before changing bounds.

![Diagram: rank-interval](../07-sorting-algorithms/diagrams/rank-interval.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
block-beta
 columns 1
 A["After partition: equal band lt to gt<br/>Compare absolute target rank"]
 space
 B["Case rank below lt<br/>Keep the left interval"]
 space
 C["Case rank from lt through gt-1<br/>Return the pivot value"]
 space
 D["Case rank at least gt<br/>Keep the right interval"]
```

</details>

## Keep the target absolute

For n values, kth smallest with one-based k becomes rank `k - 1`. Kth largest becomes `n - k`. The target rank does not change while the active interval shrinks. After a partition returns equal band `[lt, gt)`, a target below `lt` keeps `[lo, lt)`. A target at or above `gt` keeps `[gt, hi)`. A target in between returns the pivot value.

Suppose `[7, 2, 7, 4, 1, 7, 9]` is partitioned around 7 into equal band `[3, 6)`. Rank 1 keeps the left side, rank 3 is done and rank 6 keeps the right side. These are mutually exclusive cases. They are not operations to perform in order. The [worked example](../worked-examples/quickselect-equal-band.md) follows the two continuing cases.

Values before the active interval are no greater than active candidates, and values after it are no smaller. This is true initially because there are no outside values. Partition preserves that order. A continuation keeps the target inside the interval and removes a nonempty pivot band, so it must terminate. The final value has the requested global rank even when its surrounding sides are unsorted.

## Separate pivot choice from rank correctness

Any pivot drawn from the active values preserves correctness. Its quality controls work. Uniform random pivot selection gives expected O(n) total partition work, but has an O(n²) worst case. A fixed seed is for reproducibility, not an adversarial guarantee. A deterministic first-pivot trace makes the states easy to follow but can also take quadratic work.

The library also includes a worst-case linear method. It sorts groups of at most five, moves one median per group into a prefix, recursively selects a median of that prefix, then partitions the full active interval around that value. Sorting a five-value group costs a constant. Selecting the median prefix costs T(ceil(n/5)); the surviving strict side costs at most T(7n/10 + O(1)). Together with O(n) local work this gives O(n) worst-case time. The recursive pivot prefix shrinks geometrically, so the stack is O(log n), while the answer-side loop avoids a second chain of stack frames.

This bound still holds with ties. Half the group medians are no greater than the selected median, and every corresponding full group contributes three values no greater than it. A right continuation discards all of those values. The symmetric count applies to a left continuation. Equal-band removal is essential here; no assumption that all values are distinct is needed.

Do not replace the recursive selection of the median prefix with repeatedly taking medians of successive groups and assume the same proof still applies. The exact pivot guarantee belongs to the exact construction. Do not label median-of-three as a worst-case linear safeguard either.

## Selecting a prefix is a related contract

To return exactly k smallest values, partition at index `k - 1` and copy the first k values. They need not be sorted. If the boundary cuts through equal values, keeping exactly k positions handles multiplicity correctly. Filtering every value below or equal to the boundary can return too many items. A k of zero returns an empty result without selecting rank -1.

For [973](../solutions/quickselect-points-973.md), records move together and the key is squared distance. For [347](../solutions/quickselect-frequency-347.md), count first and select among distinct value/frequency records. For [215](../solutions/quickselect-rank-215.md), the key is the array value itself. A heap is preferable for an ongoing stream; sorting is convenient for many rank queries. [The comparison](../comparisons/rank-selection-sort-heap.md) keeps those preconditions explicit.

## Failure conditions and revision

Reject invalid rank before mutation. Preserve the input only when the API promises a clone. Do not mix one-based rank, zero-based index and descending rank inside the loop. Do not use a Hoare split boundary as though it were a final pivot position. Do not assume a selected prefix is sorted or stable.

For revision, prove strict interval shrinkage, derive `n - k`, explain how a single equal band answers several rank positions and give separate space costs for an in-place loop, a preserving wrapper, the deterministic pivot stack and a snapshot trace. The seven [JUnit methods](../07-sorting-algorithms/src/test/java/atlas/sorting/RankSelectionTest.java) test these contracts against independent oracles.


## Template implementation

This method is copied exactly from the tested [RankSelection class](../07-sorting-algorithms/src/main/java/atlas/sorting/RankSelection.java). Its Band record, swap helper and imports are defined in that complete class, embedded in the main note.

```java
    private static int selectRandom(int[] a, int rank, SplittableRandom random) {
        int lo = 0, hi = a.length;
        while (hi - lo > 1) {
            int pivot = a[lo + random.nextInt(hi - lo)];
            Band band = partition(a, lo, hi, pivot);
            if (rank < band.from()) hi = band.from();
            else if (rank >= band.until()) lo = band.until();
            else return a[rank];
        }
        return a[lo];
    }
```
