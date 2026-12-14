# Practice

## What the row practises

The row makes one sorted pass over a list and reads an answer off the pieces it builds. The practice carries that shape in two settings: merging two sorted lists by key while summing the keys they share, and compacting a sorted array in place.

## 2570. Merge Two 2D Arrays by Summing Values

Two lists of key-value pairs, each sorted by key, merged into one list with equal keys summed.

Hints:

1. Both lists are sorted by key, so the smallest key not yet written is at one of the two fronts.
2. One pointer per list, and write the smaller key.
3. Equal keys are one output with the two values added, and both pointers move.

[The solution](../solutions/merge-two-2d-arrays-by-summing-values-2570.md)

## 26. Remove Duplicates from Sorted Array

A sorted array, compacted in place so each value appears once, and the count of values kept.

Hints:

1. The array is sorted, so equal values sit together.
2. Keep a write pointer behind a read pointer.
3. Write only when the value read differs from the last value written.

[The solution](../solutions/remove-duplicates-from-sorted-array-26.md)

## What the two share with the row

Both are one pass over an already sorted sequence with a write position that never moves backwards, which is the merge's scan without the interval ends: nothing read has to be revisited, and the answer is the state at the end of the pass.

## Where to read next

- [The lesson](../notes/10-interval-union-length.md)
- [The ledger](../worked-examples/uni-ledger.md)

![Diagram: the practice](../diagrams/uni-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[2570: one pointer per list] --> B[Write the smaller key]
    B[Write the smaller key] --> C[26: a write pointer behind]
    C[26: a write pointer behind] --> D[Write only a new value]
```

</details>
