[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 11. Merge K Sorted Lists

## The problem in one line

Every list is already sorted, so the smallest value not yet taken is the front of one of them, and a min heap of those fronts says which one in a single read.

## The two readings

| Reading | What it keeps | Work |
| --- | --- | --- |
| one heap of cursors | the front of every list | the values times the logarithm of the lists |
| merging two lists at a time | one merged list, growing | the values times the logarithm of the lists, with a larger constant |

The heap reading holds one cursor per list, and every value enters the heap exactly once. The pair reading merges two lists, then merges that result with the next list, so a value that survives every round is compared once per round.

## On the lesson lists

The lists are 1, 4, 7 and 2, 5, 8 and 3, 6, 9, so the merged run is 1 to 9.

| Input | Merged | Comparisons | Heap steps |
| --- | --- | --- | --- |
| three lists of three | 1 to 9 | 15 | 9 |
| one list of three | 1, 2, 3 | 0 | 3 |
| four lists, two of them empty | 1, 2, 3, 4 | 3 | 4 |
| two lists with repeated values | 1, 1, 1, 2, 2, 3 | 5 | 6 |
| two empty lists | nothing | 0 | 0 |

A heap step is one value going into the heap, so the count of heap steps is the count of values. One list needs no comparison at all, because a heap of one value has no parent to compare with and no child to repair against.

## The code

```java
        for (int out = 0; out < total; out++) {
            merged[out] = value[0];
            int which = list[0];
            if (at[0] < lists[which].length) {
                value[0] = lists[which][at[0]];
                at[0]++;
                heapSteps++;
```

The heap holds three parallel arrays rather than a class per entry: the front value, which list it came from, and how far that list has been read. The root is the smallest front, so the value is taken from the root and the same list moves on by one place, which leaves the root ready for one repair down.

## What it costs

The heap holds at most one value per list, so a repair costs the logarithm of the number of lists, and the whole merge costs the values times that logarithm. On a thousand values in eight lists of 125 the heap made 4005 comparisons, and merging two at a time touched 4375 values, which is the count of values it had to compare at most once each.

![Diagram: one cursor per list in a min heap](../diagrams/11-merge-k-sorted-lists.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Each list is already sorted] --> B[The smallest untaken value is a list front]
  B --> C[Keep every front in a min heap]
  C --> D[Take the root and move that list on]
  D --> E[One heap step per value]
  E --> F[The merged run comes out in order]
```

</details>

## Where to read next

- [One cursor per list](../explanations/mk-cursors.md)
- [Why merging two at a time costs more](../explanations/mk-pairwise.md)
- [Heap, pair merge or a sort](../comparisons/mk-forms.md)
- [The ledger of this row](../worked-examples/mk-ledger.md)
- [Practice route](../problem-sets/mk-practice.md)
- [The guide this row writes](../../patterns/k-way-merge-by-heap.md)
