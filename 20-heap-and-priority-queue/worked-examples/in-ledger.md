[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The ledger of the third row

## What this page records

Every reading here comes from running the row's code. The stream is the chapter's seven lesson values pushed one at a time, and the last two readings are the worst case and the equal case.

## The stream

| Push | Array afterwards | Comparisons | Swaps |
| --- | --- | --- | --- |
| 50 | 50 | 0 | 0 |
| 30 | 30, 50 | 1 | 1 |
| 70 | 30, 50, 70 | 1 | 0 |
| 20 | 20, 30, 70, 50 | 2 | 2 |
| 40 | 20, 30, 70, 50, 40 | 1 | 0 |
| 60 | 20, 30, 60, 50, 40, 70 | 2 | 1 |
| 80 | 20, 30, 60, 50, 40, 70, 80 | 1 | 0 |

The heap holds the rule after every push, the smallest value is 20 and the size is seven.

## The two edge cases

| Push | Array afterwards | Comparisons | Swaps |
| --- | --- | --- | --- |
| 5 into the seven values | 5, 20, 60, 30, 40, 70, 80, 50 | 3 | 3 |
| 5 again | 5, 5, 60, 20, 40, 70, 80, 50, 30 | 3 | 2 |

The smallest value climbs every level; the equal value stops one swap early, because an equal parent is already in order.

## The two problems

| Problem | Reading | Answer |
| --- | --- | --- |
| 2208 | the values 5, 19, 8 and 1 | 3 |
| 2208 | the values 3, 8 and 20 | 3 |
| 2208 | one value | 1 |
| 3264 | 2, 1, 3, 5, 6 with five rounds and a multiplier of 2 | 8, 4, 6, 5, 6 |
| 3264 | 1, 2 with three rounds and a multiplier of 4 | 16, 8 |
| 3264 | 1, 1 with one round and a multiplier of 2 | 2, 1 |
| 3264 | 3, 1, 4 with no rounds | 3, 1, 4 |

Both readings are checked on random input: the halving against every sequence of operations up to the answer, and the multiplying against a direct scan for the smallest value.

![Diagram: the ledger of the stream](../diagrams/in-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Seven pushes build the heap] --> B[The first value makes no comparison]
  B --> C[The smallest value walks every level]
  C --> D[An equal parent stops the walk]
  D --> E[The array ends as 20 30 60 50 40 70 80]
```

</details>

## Where to read next

- [Why the walk goes up](../explanations/in-up.md)
- [What a push costs](../explanations/in-cost.md)
- [Practice route](../problem-sets/in-practice.md)
