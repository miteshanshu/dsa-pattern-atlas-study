[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The ledger of the tenth row

## What this page records

Every number here comes from running the row's code. The points are small on purpose, and the thousand-point run uses the same code on random coordinates.

## The lesson points

| Points | k | Answer | Heap | Partition |
| --- | --- | --- | --- | --- |
| 1, 3 and minus 2, 2 and 5, 5 | 1 | the second point | 2 / 2 | 4 / 3 |
| the same three points | 2 | the first and the second | 2 / 2 | 4 / 3 |
| four points with equal distances | 2 | the first and the second | 3 / 2 | 9 / 4 |
| the same four points | 4 | all four | 4 / 6 | 12 / 6 |

Each pair is comparisons and swaps. Equal distances keep the earlier point, because a later point with the same distance is not nearer than the root and is dropped.

## The thousand points

With a k of ten both readings choose the same ten points: the ones at places 99, 159, 409, 590, 851, 919, 938, 945, 971 and 977. The heap made 1270 comparisons and 185 swaps, the partition 1451 comparisons and 443 swaps.

## The two problems

| Problem | Reading | Answer |
| --- | --- | --- |
| 1642 | heights 4, 2, 7, 6, 9, 14, 12 with five bricks and one ladder | building 4 |
| 1642 | heights 4, 12, 2, 7, 3, 18, 20, 3, 19 with ten bricks and two ladders | building 7 |
| 1642 | heights 14, 3, 19, 3 with seventeen bricks and no ladder | building 3 |
| 630 | four courses | 3 courses |
| 630 | a single course | 1 course |
| 630 | the pair 3 by day 2 and 4 by day 3 | 0 courses |

Both are checked on random input against a reading that tries every placement of the ladders, and against one that tries every subset of courses.

![Diagram: the ledger of the nearest points](../diagrams/kc-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Three points and a k of one] --> B[Both readings choose the second point]
  B --> C[Equal distances keep the earlier point]
  C --> D[A thousand points with a k of ten cost 1270 comparisons]
  D --> E[The same bounded heap answers the two practice problems]
```

</details>

## Where to read next

- [Why a max heap of the k nearest](../explanations/kc-heap.md)
- [How a partition keeps the near side](../explanations/kc-partition.md)
- [Practice route](../problem-sets/kc-practice.md)
