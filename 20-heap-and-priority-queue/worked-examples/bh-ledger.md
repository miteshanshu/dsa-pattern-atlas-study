[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The ledger of the fifth row

## What this page records

Every reading here comes from running the row's code. The two lesson arrays are the chapter's values written in two orders, and the thousand-value comparison is the same code on a random array.

## The lesson arrays

| Array | After the build | Repairs | Comparisons | Swaps |
| --- | --- | --- | --- | --- |
| 80, 70, 60, 50, 40, 30, 20 | 20, 40, 30, 50, 70, 80, 60 | 3 | 8 | 4 |
| 50, 30, 70, 20, 40, 60, 80 | 20, 30, 60, 50, 40, 70, 80 | 3 | 8 | 4 |

## The small shapes

| Array | First index with a child | Repairs | Comparisons | Swaps |
| --- | --- | --- | --- | --- |
| 3, 2 | 0 | 1 | 1 | 1 |
| 7 | none | 0 | 0 | 0 |
| empty | none | 0 | 0 | 0 |

## The second build

Building the same array twice makes eight comparisons and four swaps the first time, and six comparisons and no swaps the second, because the array is already a heap and every repair stops at its first comparison.

## The two problems

| Problem | Reading | Answer |
| --- | --- | --- |
| 1054 | the barcodes 1, 1, 1, 2, 2, 2 | 1, 2, 1, 2, 1, 2 |
| 1054 | the barcodes 1, 1, 1, 1, 2, 2, 3, 3 | 1, 3, 1, 2, 1, 2, 3, 1 |
| 2406 | five intervals | 3 groups |
| 2406 | four intervals that do not touch | 1 group |
| 2406 | two intervals that share an end | 2 groups |

Both readings are checked on random input: the barcodes for a valid arrangement whenever one exists, and the groups against the busiest point of the intervals.

![Diagram: the ledger of the build](../diagrams/bh-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Seven values, three repairs] --> B[Eight comparisons and four swaps]
  B --> C[The descending array and the mixed one cost the same]
  C --> D[A single value needs no repair]
  D --> E[A second build changes nothing]
```

</details>

## Where to read next

- [Why the bottom half is already done](../explanations/bh-half.md)
- [What the build costs](../explanations/bh-cost.md)
- [Practice route](../problem-sets/bh-practice.md)
