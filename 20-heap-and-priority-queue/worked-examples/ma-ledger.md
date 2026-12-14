[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The ledger of the twelfth row

## What this page records

Every number here comes from running the row's code. The arrays are small on purpose, and the thousand-value run uses the same code on random values.

## The lesson arrays

| Input | Merged | Heap | Tournament |
| --- | --- | --- | --- |
| 1, 4, 7 and 2, 5, 8 and 3, 6, 9 | 1 to 9 | 15 / 9 | 13 |
| the single array 1, 2, 3 | 1, 2, 3 | 0 / 3 | 0 |
| two empty arrays, 2, 3, and 1, 4 | 1, 2, 3, 4 | 3 / 4 | 3 |
| 1, 1, 3 and 1, 2, 2 | 1, 1, 1, 2, 2, 3 | 5 / 6 | 5 |
| two empty arrays | nothing | 0 / 0 | 0 |

The heap steps are the values, because every value enters the heap once and leaves once, and the tournament never touches the heap. The empty arrays are skipped by both readings, which is why the four-array run holds four entries rather than four arrays of nothing.

## The thousand values

The input is eight arrays of 125 random values, each sorted before the merge. The heap made 3948 comparisons and 1000 heap steps, the tournament made 2985 comparisons, and both produced the same sorted thousand values.

## The two problems

| Problem | Reading | Answer |
| --- | --- | --- |
| 4 | the arrays 1, 3 and 2 | 2 |
| 4 | the arrays 1, 2 and 3, 4 | 2.5 |
| 4 | an empty array and the single value 1 | 1 |
| 786 | 1, 2, 3, 5 at the third place | 2 over 5 |
| 786 | 1, 7 at the first place | 1 over 7 |
| 786 | 1, 2, 3, 5 at the sixth place | 2 over 3 |

Both are checked on random input: the walking median against a full merge, and the kth fraction against every fraction tried by brute force.

![Diagram: the ledger of the merged array](../diagrams/ma-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Three arrays cost fifteen comparisons in the heap] --> B[The pairs cost thirteen]
  B --> C[One array costs neither reading a comparison]
  C --> D[A thousand values cost 3948 against 2985]
  D --> E[Both readings give the same sorted array]
```

</details>

## Where to read next

- [One cursor per array](../explanations/ma-heap.md)
- [The tournament of pairs](../explanations/ma-tournament.md)
- [Practice route](../problem-sets/ma-practice.md)
