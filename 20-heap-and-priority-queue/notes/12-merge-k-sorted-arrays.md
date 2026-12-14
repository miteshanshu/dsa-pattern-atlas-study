[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 12. Merge K Sorted Arrays

## The problem in one line

Every array is already sorted and all of them are in memory, so the merge can keep one cursor per array in a min heap or merge the arrays in pairs round by round.

## The two readings

| Reading | What it keeps | Work |
| --- | --- | --- |
| one heap of cursors | the front of every array | the values times the logarithm of the arrays |
| a tournament of pairs | half as many arrays per round | the values times the logarithm of the arrays, with a smaller constant |

The heap holds one entry per array: the front value, which array it came from, and how far that array has been read. The tournament merges array one with array two, three with four, and so on, so the number of arrays halves every round and a value is compared once per round.

## On the lesson arrays

The arrays are 1, 4, 7 and 2, 5, 8 and 3, 6, 9, so the merged run is 1 to 9.

| Input | Merged | Heap | Tournament |
| --- | --- | --- | --- |
| three arrays of three | 1 to 9 | 15 / 9 | 13 |
| one array of three | 1, 2, 3 | 0 / 3 | 0 |
| four arrays, two of them empty | 1, 2, 3, 4 | 3 / 4 | 3 |
| two arrays with repeated values | 1, 1, 1, 2, 2, 3 | 5 / 6 | 5 |
| two empty arrays | nothing | 0 / 0 | 0 |

Each heap pair is comparisons and heap steps, and a heap step is one value going into the heap, so the heap steps are the values. One array needs no comparison from either reading: a heap of one has no parent to compare with, and a tournament of one has no round to play.

## The code

```java
        for (int out = 0; out < total; out++) {
            merged[out] = value[0];
            int which = source[0];
            if (at[0] < arrays[which].length) {
                value[0] = arrays[which][at[0]];
                at[0]++;
                heapSteps++;
```

The heap holds three parallel arrays, the front value, the array it came from and how far that array has been read, and the answer is written straight into one array of the total length.

## What it costs

The heap holds at most one value per array, so a repair costs the logarithm of the number of arrays. The tournament copies values into a new array on every round, so it holds up to the whole input twice, and its comparisons fall because a value is compared once per round rather than once per heap level. On a thousand values in eight arrays of 125 the heap made 3948 comparisons and the tournament 2985.

![Diagram: a heap of cursors, or a tournament of pairs](../diagrams/12-merge-k-sorted-arrays.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Every array is already sorted] --> B[The smallest untaken value is an array front]
  B --> C[One heap of cursors takes each value once]
  C --> D[Or merge the arrays in pairs, round by round]
  D --> E[A value is compared once per round]
  E --> F[Arrays in memory favour the pairs]
```

</details>

## Where to read next

- [One cursor per array](../explanations/ma-heap.md)
- [The tournament of pairs](../explanations/ma-tournament.md)
- [Heap, tournament or a sort](../comparisons/ma-forms.md)
- [The ledger of this row](../worked-examples/ma-ledger.md)
- [Practice route](../problem-sets/ma-practice.md)
- [The guide this row reuses](../../07-sorting-algorithms/patterns/one-head-per-source.md)
