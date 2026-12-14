[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The ledger of the eighth row

## What this page records

Every number here comes from running the row's code. The lesson array is the chapter's small array, and the thousand-value run uses the same code on a random array.

## The lesson array, 3, 2, 1, 5, 6, 4

| k | Answer | Heap | Partition |
| --- | --- | --- | --- |
| 2 | 2 | 6 / 1 | 11 / 7 |
| 1 | 1 | 5 / 0 | 11 / 7 |
| 6 | 6 | 8 / 5 | 12 / 7 |

Each pair is comparisons and swaps. The k of one case makes no swap in the heap, and the k of six fills the heap before it can drop anything, so it costs more than the k of one.

## The repeated values

| Array | k | Answer | Heap | Partition |
| --- | --- | --- | --- | --- |
| 4, 4, 4, 2, 2, 4 | 2 | 2 | 7 / 1 | 12 / 6 |
| 4, 4, 4, 2, 2, 4 | 5 | 4 | 7 / 1 | 12 / 6 |
| 7 | 1 | 7 | 0 / 0 | 0 / 0 |

Equal values count separately, so the second smallest of four copies of 4 and two copies of 2 is 2.

## The thousand values with a k of ten

The answer is 110, and a full sort of the same array agrees with it. The heap made 1214 comparisons and 101 swaps, the partition 2571 comparisons and 1546 swaps.

## The two problems

| Problem | Reading | Answer |
| --- | --- | --- |
| 378 | the three by three matrix with a k of 8 | 13 |
| 378 | the single value minus 5 with a k of 1 | -5 |
| 462 | 1, 2, 3 | 2 moves |
| 462 | 1, 10, 2, 9 | 16 moves |

Both are checked on random input: the matrix against the kth value of its sorted contents, and the moves against the distances to the sorted median.

![Diagram: the ledger of the selection](../diagrams/ks-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Six values and a k of two] --> B[Both readings answer 2]
  B --> C[The heap compares six times, the partition eleven]
  C --> D[A k of one makes no swap in the heap]
  D --> E[A thousand values with a k of ten cost 1214 comparisons]
```

</details>

## Where to read next

- [Why a max heap of size k](../explanations/ks-maxheap.md)
- [The median is a selection](../explanations/ks-median.md)
- [Practice route](../problem-sets/ks-practice.md)
