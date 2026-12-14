# Compare Merge Schedules, Storage and Stability

![Diagram: merge-schedules-space-and-stability](../07-sorting-algorithms/diagrams/merge-schedules-space-and-stability.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    N0["Array top-down: linear buffer plus log stack"]
    N1["Array bottom-up: linear buffer, no recursion"]
    N2["Adaptive ordered boundary: skip merge writes"]
    N3["Linked bottom-up: relink using fixed pointers"]
    N4["Full retained trace: quadratic snapshot output"]
    N0 --> N1
    N1 --> N2
    N2 --> N3
    N3 --> N4
```

</details>

The name merge sort does not settle whether input changes, whether ties stay stable, whether sorted input gets cheaper, or how memory is used. I need the representation and the actual loop before making those claims.

[Main lesson](../07-sorting-algorithms/notes/04-merge-sort.md) · [Divide and conquer](../patterns/balanced-range-decomposition.md) · [Two-frontier merge](../patterns/sorted-frontier-merge.md)

## Array versus linked storage

The array library sorts contiguous half-open ranges. It copies a range to one reusable buffer, then writes the merged answer back. Ordinary top-down sorting uses O(n) buffer storage and O(log n) recursive frames. Bottom-up sorting removes the recursive frames, but keeps that same n-slot buffer. Mutating the caller's array is not the same as being in-place.

A linked list can instead detach two runs and relink existing nodes. The Medium 148 native class doubles run widths iteratively, uses one dummy node and a fixed number of pointers, and avoids recursion. Its O(1) extra memory excludes the already existing input nodes. It changes next links and returns a possibly different head. It does not preserve the original topology.

Copying all list values into an array and sorting would be simpler, but would not meet the constant-extra-space follow-up. Likewise, a recursive linked mergesort normally has logarithmic stack memory even if its merge only uses a few pointers. The extra-space claim must cover the whole implementation.

## Ordinary versus adaptive merge scheduling

Plain top-down splits until singletons and merges every parent. Bottom-up starts at singleton runs and merges widths one, two, four and so on. Both use Theta(n log n) ordinary array work regardless of initial order, because they still copy and rewrite every scheduled merged range.

The adaptive top-down method checks the boundary only after sorting both halves. If their concatenation is ordered, it skips that merge. For sorted input, the recursion tree has n-1 internal checks and no merge writes for n>=1. Scratch allocation remains O(n), and the worst case remains O(n log n).

The boundary is a correctness test, not a guess from endpoints. An unsorted original left range can have a small first element and large last element while its interior still needs work. Testing before recursion cannot substitute for proving both children sorted.

## Count the work unit being discussed

For a merge of runs totaling m values, this library writes m buffer slots and m destination slots. It compares two live heads only until one run is empty. Draining values does not compare keys. A power-of-two plain schedule writes n log2(n) slots to each array, but head comparisons depend on values.

The counter does not count allocation initialization, loop guards, boxing, call overhead or garbage collection. It is an operation model, not a timing benchmark. Plain array sort uses constant pointer state inside a merge, but that statement excludes the linear scratch array. A retained trace additionally captures full states at each merge and uses quadratic storage.

## Stability and occurrence preservation are different checks

A stable result must preserve the original relative order of equal keys. Left-first ties establish this when the split preserves contiguous original order and both children are stable. A right-first tie sorts numeric keys but can reverse records. Replacing records with freshly created equal-valued objects can also lose identity, even if keys look correct.

The tagged library tests compare exact object references against Java's stable object-array sort. The linked native tests compare exact original node identities, detect any extra or repeated node by the expected sequence, and require final null termination. Primitive value sorting alone would not catch those mistakes.

An academic functional proof may use an alternating split because its permutation and sortedness proof is convenient. That split need not preserve stable equal-key identity order. It is not evidence that every merge sort is stable. The local implementation keeps contiguous ranges or consecutive linked runs.

## Choose from the requested contract

Stable array sorting with predictable worst-case comparisons can justify a linear merge buffer. Strict constant-extra-space array sorting points to other designs, such as heapsort, at the cost of different stability and access behavior. The later Heap Sort row has its own requirements and remains unfinished.

Two already sorted arrays do not need a full recursive sort. Two-end sorted squares can finish in linear work and only needs its result array. Reverse-pair counting uses sorted halves for a different cross-half predicate, then merges them for the parent's benefit. The two pointers for counting are separate from those that merge values.

Revision means stating mutation, result ownership, stable tie policy, ordinary state, peak scratch and retained output before comparing asymptotic time. No universal fastest or smallest-space claim follows from recognizing the algorithm's name.


[Repository root](../README.md) | [Sorting chapter](../07-sorting-algorithms/README.md)
