# Merge Range Ledger for [4, 1, 3, 2]

![Diagram: merge-range-ledger](../07-sorting-algorithms/diagrams/merge-range-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    N0["4,1,3,2: merge indices 0 through 1"]
    N1["1,4,3,2: merge indices 2 through 3"]
    N2["1,4,2,3: merge both sorted halves"]
    N3["1,2,3,4: five comparisons overall"]
    N4["8 buffer writes plus 8 destination writes"]
    N0 --> N1
    N1 --> N2
    N2 --> N3
    N3 --> N4
```

</details>

This is output from the compiled [RangeMergeDemo](../07-sorting-algorithms/src/main/java/atlas/sorting/RangeMergeDemo.java), not a hand-drawn execution presented as a run. The [main lesson](../07-sorting-algorithms/notes/04-merge-sort.md) explains the complete library and its contracts.

## Follow the actual recursive order

The first two singleton children cover [0,1) and [1,2). Their values are 4 and 1. Copy both to scratch, compare the two heads, write 1 and drain 4. The array becomes [1,4,3,2]. This merge uses one comparison, two buffer writes and two destination writes.

The other two singleton children cover [2,3) and [3,4). Merge 3 with 2 to obtain [1,4,2,3]. Again the cost is one comparison and two writes to each array.

The final children [0,2) and [2,4) are independently sorted. Their heads are 1 and 2, then 4 and 2, then 4 and 3. The first choice consumes left, the next two consume right, and right is exhausted. Drain 4 without another key comparison. The final array is [1,2,3,4]. This merge adds three comparisons and four writes to each array.

```text
[0,1) + [1,2): [4, 1, 3, 2] -> [1, 4, 3, 2]
[2,3) + [3,4): [1, 4, 3, 2] -> [1, 4, 2, 3]
[0,2) + [2,4): [1, 4, 2, 3] -> [1, 2, 3, 4]
Work[comparisons=5, bufferWrites=8, arrayWrites=8, merges=3, skippedMerges=0]
[1, 2, 3, 4]
ordered adaptive: Work[comparisons=3, bufferWrites=0, arrayWrites=0, merges=0, skippedMerges=3]
```

## Reconcile the units

There are three merges, five key comparisons, eight copied buffer slots and eight destination writes. Counting only five comparisons does not mean five total operations. Conversely, adding writes into a comparison counter would make the printed contract false. The sorted final value list has four entries, but the trace retains several full-array snapshots.

The trace snapshots are whole-array states. After the first merge, indices 2 and 3 still hold their original values. After the second, indices 0 and 1 remain unchanged. The tests replay each recorded range with an independent Arrays.sort range oracle, checking both child sortedness and untouched outside positions.

## Understand the second call

The last line runs the adaptive variant on the already sorted array left by the trace. Each of the three internal recursive nodes checks its ordered boundary and skips a merge. There are three comparisons and no merge writes. The n-slot scratch allocation and recursive-call work still exist.

If I ran plain top-down again on that array, it would still copy and rewrite all three ranges. Sorted input alone does not make every merge-sort implementation linear. The boundary skip is an explicit branch with an explicit proof.

## Try a tie across the split

Replace the values with tagged records [2A,1B,2C]. A stable sort returns [1B,2A,2C]. When equal keys meet, choosing the left record preserves original order. Testing only [1,2,2] would not expose a reversal between A and C. The tagged method returns a new reference array containing the original immutable record objects.

## Trace ownership and bounds

The ledger rejects more than 64 values before sorting. Each before/after/result list is detached and immutable. Changing the caller's array after the call does not rewrite the retained evidence. There is no claim of constant-space tracing. At n-1 internal nodes, two full length-n snapshots already require quadratic retained entries.

Revision means reconstructing the exact head decisions, separating comparison and write counts, and explaining why every merge starts with valid ordered children. The source's Divide and Conquer and Two-Pointer Merge mappings are both necessary to justify this run.


[Repository root](../README.md) | [Sorting chapter](../07-sorting-algorithms/README.md)
