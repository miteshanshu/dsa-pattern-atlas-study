[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The ledger of the sixth row

## What this page records

Every number here comes from running the row's code. The three lesson arrays hold the chapter's seven values in three orders, and the thousand-value run is the same code on a random array.

## The seven values in three orders

| Array | Build | Extraction |
| --- | --- | --- |
| 80, 70, 60, 50, 40, 30, 20 | 6 / 0 | 12 / 11 |
| 50, 30, 70, 20, 40, 60, 80 | 8 / 4 | 10 / 11 |
| 20, 30, 40, 50, 60, 70, 80 | 8 / 4 | 13 / 12 |

Each pair is comparisons and swaps. All three come out as 20, 30, 40, 50, 60, 70, 80, and the totals are 18 and 11, 18 and 15, 21 and 16.

## The small shapes

| Array | Result | Comparisons |
| --- | --- | --- |
| 4, 4, 2, 2, 2, 9 | 2, 2, 2, 4, 4, 9 | 15 |
| 7 | 7 | 0 |
| empty | empty | 0 |

## The thousand values

The build made 1928 comparisons and 787 swaps, the extraction 15030 comparisons and 8360 swaps, and the total 16958 and 9147. The array came out sorted and the total stayed under twice the count times its logarithm, which is 19931.

## The two problems

| Problem | Reading | Answer |
| --- | --- | --- |
| 1636 | 1, 1, 2, 2, 2, 3 | 3, 1, 1, 2, 2, 2 |
| 1636 | 2, 3, 1, 3, 2 | 1, 3, 3, 2, 2 |
| 692 | six words, k of 2 | i, love |
| 692 | ten words, k of 4 | the, is, sunny, day |

Both are checked on random input against a model that sorts the distinct values directly, so the heap is compared with a reading that never uses one.

![Diagram: the ledger of the sort](../diagrams/hs-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Three orders of the same seven values] --> B[All three come out sorted]
  B --> C[The descending build swaps nothing]
  C --> D[The ascending order costs the most]
  D --> E[A thousand values cost 16958 comparisons]
```

</details>

## Where to read next

- [Why the two phases fit together](../explanations/hs-two-phases.md)
- [What the sort costs](../explanations/hs-cost.md)
- [Practice route](../problem-sets/hs-practice.md)
