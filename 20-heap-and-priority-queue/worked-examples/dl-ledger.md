[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The ledger of the fourth row

## What this page records

Every reading here comes from running the row's code. The heap is the one the third row's stream produced, emptied one poll at a time.

## Emptying the lesson heap

| Poll | Array afterwards | Comparisons | Swaps |
| --- | --- | --- | --- |
| 20 | 30, 40, 60, 50, 80, 70 | 4 | 2 |
| 30 | 40, 50, 60, 70, 80 | 4 | 2 |
| 40 | 50, 70, 60, 80 | 3 | 2 |
| 50 | 60, 70, 80 | 2 | 1 |
| 60 | 70, 80 | 1 | 1 |
| 70 | 80 | 0 | 0 |
| 80 | empty | 0 | 0 |

Seven polls, seven values in order, and the rule holds after every one of them.

## The small shapes

| Heap | Poll | Comparisons | Swaps | Left |
| --- | --- | --- | --- | --- |
| 5, 9 | 5 | 0 | 0 | 9 |
| 4 | 4 | 0 | 0 | empty |

## The two problems

| Problem | Reading | Answer |
| --- | --- | --- |
| 2542 | 1, 3, 3, 2 with 2, 1, 3, 4 and k of three | 12 |
| 2542 | 4, 2, 3, 1, 1 with 7, 5, 10, 9, 6 and k of one | 30 |
| 857 | qualities 10, 20, 5 with wages 70, 50, 30 and k of two | 105.0 |
| 857 | qualities 3, 1, 10, 10, 1 with wages 4, 8, 2, 2, 7 and k of three | 30.666666666666664 |
| 857 | qualities 10, 20 with wages 70, 50 and k of one | 50.0 |

Both readings are checked against every group of k on random input, the score against every subsequence and the cost against every set of workers.

![Diagram: the ledger of the emptying](../diagrams/dl-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Seven polls empty the heap] --> B[The counts fall as the heap shrinks]
  B --> C[Four comparisons and two swaps first]
  C --> D[A pair needs no comparison]
  D --> E[The last poll leaves an empty array]
```

</details>

## Where to read next

- [Why the last value fills the hole](../explanations/dl-move.md)
- [What a removal costs](../explanations/dl-cost.md)
- [Practice route](../problem-sets/dl-practice.md)
