[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The ledger of the seventh row

## What this page records

Every number here comes from running the row's code. The lesson array is the chapter's small array, and the thousand-value run uses the same code on a random array.

## The lesson array, 3, 2, 1, 5, 6, 4

| k | Answer | Heap | Partition |
| --- | --- | --- | --- |
| 2 | 5 | 7 / 3 | 12 / 7 |
| 1 | 6 | 5 / 0 | 12 / 7 |
| 6 | 1 | 5 / 2 | 11 / 7 |

Each pair is comparisons and swaps. The k of one case makes no swap in the heap, because the largest value only ever replaces the root and stops there.

## The repeated values

| Array | k | Answer | Heap | Partition |
| --- | --- | --- | --- | --- |
| 4, 4, 4, 2, 2, 4 | 2 | 4 | 5 / 0 | 17 / 8 |
| 4, 4, 4, 2, 2, 4 | 5 | 2 | 5 / 0 | 17 / 8 |
| 7 | 1 | 7 | 0 / 0 | 0 / 0 |

Equal values count separately, so the second largest of four copies of 4 and two copies of 2 is still 4.

## The thousand values with a k of ten

The answer is 9859, and a full sort of the same array agrees with it. The heap made 1194 comparisons and 83 swaps, the partition 2574 comparisons and 997 swaps.

## The two problems

| Problem | Reading | Answer |
| --- | --- | --- |
| 1471 | 1, 2, 3, 4, 5 with k of 2 | 5 and 1 |
| 1471 | 1, 1, 3, 5, 5 with k of 2 | 5 and 5 |
| 1471 | 6, 7, 11, 7, 6, 8 with k of 5 | 11, 8, 6, 6 and 7 |
| 2099 | 2, 1, 3, 3 with k of 2 | 3 and 3 |
| 2099 | minus 1, minus 2, 3, 4 with k of 3 | -1, 3 and 4 |

Both are checked on random input: the strongest values against the k largest distances from the centre, and the subsequence against the k largest values of the array.

![Diagram: the ledger of the selection](../diagrams/kl-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Six values and a k of two] --> B[Both readings answer 5]
  B --> C[The heap compares seven times, the partition twelve]
  C --> D[A k of one makes no swap in the heap]
  D --> E[A thousand values with a k of ten cost 1194 comparisons]
```

</details>

## Where to read next

- [Why a min heap of size k](../explanations/kl-heap.md)
- [How a partition finds the place](../explanations/kl-partition.md)
- [Practice route](../problem-sets/kl-practice.md)
