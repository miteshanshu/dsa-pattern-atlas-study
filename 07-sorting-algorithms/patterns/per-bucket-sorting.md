# Per-Bucket Sorting

[Sorting chapter](../README.md) | [Repository root](../../README.md) | [Value Distribution](value-distribution.md)

## Finish the order that distribution leaves open

Distribution can put 42, 38 and 30 in one coarse range. Their bucket number says where the group belongs, not how to order its members. A local sort is required before concatenating that group. The recognition clue is a small independently sortable slice after a coarse partition.

![Diagram: per-bucket-sorting](../diagrams/per-bucket-sorting.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Local slice: 42, 38, 30"] --> B["Save 38<br/>Shift larger predecessor 42"]
 B --> C["Sorted prefix: 38, 42<br/>Uninserted: 30"]
 C --> D["Save 30<br/>Shift 42 and 38 within slice"]
 D --> E["Sorted slice: 30, 38, 42<br/>Strict shifts keep equal ties stable"]
```

</details>

## Stable insertion as the local template

For each half-open slice [start,end), grow a sorted prefix inside that slice only. Save the next original position. Move larger-key predecessors right while j is greater than start. Write the saved position into the gap. Never cross start, which belongs to a different bucket.

In `[42,38,30]`, save 38, shift 42 and write 38 to get `[38,42,30]`. Save 30, shift 42 and 38 and write 30 to get `[30,38,42]`. The prefix invariant proves the local result sorted. Combined with ordered ranges, it proves the global result sorted. The full [Java template](../src/main/java/atlas/sorting/DistributionBuckets.java) sorts original positions so associated payloads can follow the final order.

Shift on strictly greater keys, not greater-or-equal. Equal keys were scattered in input order. Strict insertion preserves that order. If a later equal key were moved ahead, the numeric result might look correct while a record payload silently changed its tie order.

## Time is a sum of local costs

A slice of m values needs O(m squared) worst-case insertion work and O(1) extra sorting space. Across buckets, local time is O(sum m_j squared). Add O(n+b) for distribution and traversal. Balanced occupancies help; a descending crowded slice can dominate everything. An already sorted or all-equal crowded slice is cheaper than that upper bound, which is why an occupancy formula is not an exact count.

For independent equal-probability membership, E[sum m_j squared]=n+n(n-1)/b. Choosing b proportional to n makes expected total work linear. Merely observing an average bucket size of one is not a proof of constant expected squared occupancy.

A stable merge sort inside each bucket protects large slices with O(m log m) worst-case local work, at the cost of merge workspace and overhead. A heap sort can reduce local workspace but loses stability. These are deliberate policy choices. Do not switch algorithms silently and retain insertion-sort claims.

## Boundaries and alternatives

One bucket reduces this implementation to insertion sorting the whole input. More buckets than keys create many empty slices. A tiny numeric range with duplicates may be better handled by counting exact keys. Wide fixed-width integers may suit radix sort. Unknown arbitrary comparable objects usually call for a comparison sort from the beginning.

Local sorting is unnecessary when the output only needs a bucket summary. Maximum Gap keeps minima and maxima because a width bound excludes the winning gap from the interior. Contains Duplicate III checks at most neighboring cells and maintains a time window. Neither should be described as a full sort.

## Practice and revision

Trace the [worked ledger](../worked-examples/bucket-distribution-ledger.md), then implement the [Height Checker solution](../solutions/bucket-height-checker-1051.md). Deliberately replace strict insertion with a non-strict condition and inspect labeled equal-key positions. Test one descending bucket, empty buckets, duplicate keys and nonuniform clusters. Explain which test checks stability, which checks slice boundaries and which demonstrates the quadratic worst case.


## Template implementation

This exact excerpt comes from the compiled [DistributionBuckets library](../src/main/java/atlas/sorting/DistributionBuckets.java). It uses the domain checks and slice arrays explained above. Run the complete library and demo rather than this fragment alone.

```java
        for (int b = 0; b < bucketCount; b++) {
            for (int i = starts[b] + 1; i < starts[b + 1]; i++) {
                int position = result[i], j = i;
                while (j > starts[b] && keys[result[j - 1]] > keys[position]) {
                    result[j] = result[j - 1];
                    j--;
                }
                result[j] = position;
            }
        }
```
