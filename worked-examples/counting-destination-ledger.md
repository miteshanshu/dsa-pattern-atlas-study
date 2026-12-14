# Counting Destination Ledger

![Diagram: counting-destination-ledger](../07-sorting-algorithms/diagrams/counting-destination-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Records: 2A, -1B, 2C, 0D, -1E"] --> B["2A takes slot 3; cursor for 2 becomes 4"]
 B --> C["-1B takes slot 0; cursor for -1 becomes 1"]
 C --> D["2C takes slot 4; cursor for 2 becomes 5"]
 D --> E["0D takes slot 2; cursor for 0 becomes 3"]
 E --> F["-1E takes slot 1; cursor for -1 becomes 2"]
 F --> G["Output: -1B, -1E, 0D, 2A, 2C"]
```

</details>

A dry run needs identities as well as values. Give the five input records labels A through E and keys `[2,-1,2,0,-1]`. The [library demo](../07-sorting-algorithms/src/main/java/atlas/sorting/CountingPositionsDemo.java) keeps labels in a separate array and uses the returned original-index order to move the whole records conceptually.

## Histogram and starts

Choose minimum -1, maximum 2 and bucket budget 4. Width is 4. Counts by keys -1, 0, 1, 2 are `[2,1,0,2]`. Exclusive starts are `[0,2,3,3]`. The last endpoint is 5, equal to the input length. Key 1 owns an empty interval and will never be visited in the input pass.

The cursor array starts as a private copy of those starts. It is mutable working state, unlike the conceptual fixed boundaries below.

| Input index and label | Key | Cursor before | Output slot | Cursor after |
| --- | --- | --- | --- | --- |
| 0, A | 2 | 3 | 3 | 4 |
| 1, B | -1 | 0 | 0 | 1 |
| 2, C | 2 | 4 | 4 | 5 |
| 3, D | 0 | 2 | 2 | 3 |
| 4, E | -1 | 1 | 1 | 2 |

The result index order is `[1,4,3,0,2]`. Read keys in that order to get `[-1,-1,0,2,2]`. Read labels in that order to get `[B,E,D,A,C]`. B still precedes E and A still precedes C. It is not enough to check that the key output is sorted; retaining original indices makes the stability assertion observable.

## State after each placement

After A, only output slot 3 is filled. The smaller-key slots remain holes. That is allowed because the invariant describes partially filled per-key intervals, not a sorted contiguous prefix. After B, slots 0 and 3 are filled. After C, slots 0, 3 and 4 are filled. After D, only slot 1 remains. E fills it. Every step writes an unused slot owned by that key.

Fixed boundaries do not move. After all placements, the cursors are `[2,3,3,5]`, the exclusive group ends. These are no longer the original starts. The trace intentionally retains the original starts instead of exposing this consumed working array. Calling the histogram and starts functions again returns fresh arrays.

## Failures a key-only trace hides

If the implementation writes to start[key] without advancing it, C overwrites A and E overwrites B. The output loses occurrences. If it uses inclusive ends and scans forward with predecrement, equal labels reverse. If it starts all buckets at zero, unrelated keys overwrite one another. If it computes key minus minimum in int before widening, extreme valid signed intervals can wrap.

For an interval near Integer.MAX_VALUE, the keys MAX-1 and MAX need offsets 0 and 1, not a raw `maximum+1` int bound. For the full signed domain, width is 4294967296 and is rejected by the budget contract before allocation. A single key does not make that requested full range cheap.

## Ownership, cost and revision

`trace` accepts at most 64 keys and 256 buckets. It clones stored arrays and returns clones from every accessor. Mutating a returned order or the original keys cannot change the retained trace. The ordinary `stableOrder` does not keep snapshots; it returns just one n-index output after O(n + R) work. The trace's bounded copies are separate teaching output, not an in-place claim.

Predict the exact order for `[0A,-1B,0C,-1D]`, then run the demo with that array. Prove that the expected labels are B,D,A,C. Explain why an empty bucket shares a start with the next bucket and why a partially filled output need not have a globally filled prefix. Compare [frequency counting](../patterns/bounded-key-frequencies.md), [prefix destinations](../patterns/exclusive-prefix-destinations.md) and [other domain reductions](../comparisons/counting-sort-and-domain-reduction.md).

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)
