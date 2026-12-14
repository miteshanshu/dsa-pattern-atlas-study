[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The ledger of the thirteenth row

## What this page records

Every number here comes from running the row's code. The runs are small on purpose, and the thousand-value run uses the same code on random values.

## The lesson runs

| Run | Medians | Pushes | Moves | Shifts |
| --- | --- | --- | --- | --- |
| 1, 2, 3, 4, 5 | 1, 1.5, 2, 2.5, 3 | 11 | 6 | 0 |
| 5, 4, 3, 2, 1 | 5, 4.5, 4, 3.5, 3 | 7 | 2 | 10 |
| the single value 7 | 7 | 1 | 0 | 0 |
| 2, 2, 2 | 2, 2, 2 | 4 | 1 | 0 |

The pushes and moves belong to the two heaps and the shifts to the sorted array. Every run ends with both readings agreeing on the median, which is what makes the counts comparable at all.

## The thousand values

A thousand random values gave 2002 pushes and 1002 moves to the two heaps, and 247703 shifts to the sorted array, with the two readings agreeing on the median after every single add.

## The two problems

| Problem | Reading | Answer |
| --- | --- | --- |
| 295 | adds of 1, 2, 3, 4 and 5, median asked after each | 1, 1.5, 2, 2.5 and 3 |
| 295 | the pair 2 and 3 | 2.5 |
| 1882 | servers 3, 3, 2 for the tasks 1, 2, 3, 2, 1, 2 | 2, 2, 0, 2, 1, 2 |
| 1882 | servers 5, 1, 4, 3, 2 for seven tasks | 1, 4, 1, 4, 1, 3, 2 |
| 1882 | one server and the tasks 4 and 1 | the same server twice |

Both are checked on random input: the finder against the sorted middle after every add, and the servers against a reading that scans every server for the best free one.

![Diagram: the ledger of the two readings](../diagrams/ms-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Five ascending adds cost 11 pushes and 6 moves] --> B[The same five descending cost 7 and 2]
  B --> C[A thousand adds cost 2002 pushes and 1002 moves]
  C --> D[The sorted array shifted 247703 places]
  D --> E[Both readings give the same medians]
```

</details>

## Where to read next

- [Why two heaps face each other](../explanations/ms-two-heaps.md)
- [The sorted array beside them](../explanations/ms-sorted-array.md)
- [Practice route](../problem-sets/ms-practice.md)
