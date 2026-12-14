[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The ledger of the eleventh row

## What this page records

Every number here comes from running the row's code. The lists are small on purpose, and the thousand-value run uses the same code on random values.

## The lesson lists

| Input | Merged | Comparisons | Heap steps |
| --- | --- | --- | --- |
| 1, 4, 7 and 2, 5, 8 and 3, 6, 9 | 1 to 9 | 15 | 9 |
| the single list 1, 2, 3 | 1, 2, 3 | 0 | 3 |
| two empty lists, 2, 3, and 1, 4 | 1, 2, 3, 4 | 3 | 4 |
| 1, 1, 3 and 1, 2, 2 | 1, 1, 1, 2, 2, 3 | 5 | 6 |
| two empty lists | nothing | 0 | 0 |

The heap steps are the values, because every value enters the heap once and leaves once. The empty lists never enter the heap at all, which is why the four-list run holds four entries rather than four lists of nothing.

## The thousand values

The input is eight lists of 125 random values, each sorted before the merge. The heap made 4005 comparisons and 1000 heap steps, and the pair reading touched 4375 values, which is the sum of the sizes merged at each of its seven rounds. Both readings produced the same sorted thousand values.

## The two problems

| Problem | Reading | Answer |
| --- | --- | --- |
| 21 | the lists 1, 2, 4 and 1, 3, 4 | 1, 1, 2, 3, 4, 4 |
| 21 | two empty lists | nothing |
| 21 | an empty list and the list 0 | 0 |
| 313 | the twelfth super ugly number from 2, 7, 13 and 19 | 32 |
| 313 | the first from 2, 3 and 5 | 1 |

Both are checked on random input: the linked merge against the array merge, and the super ugly numbers against an independent heap that pushes every multiple.

![Diagram: the ledger of the merged run](../diagrams/mk-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Three lists cost fifteen comparisons] --> B[One list costs none]
  B --> C[Empty lists never enter the heap]
  C --> D[A thousand values cost 4005 comparisons]
  D --> E[The pair merges touch 4375 values]
```

</details>

## Where to read next

- [One cursor per list](../explanations/mk-cursors.md)
- [Why merging two at a time costs more](../explanations/mk-pairwise.md)
- [Practice route](../problem-sets/mk-practice.md)
