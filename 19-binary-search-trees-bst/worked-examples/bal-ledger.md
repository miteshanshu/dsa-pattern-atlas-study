[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The ledger of the seventeenth row

## What this page records

Every reading here comes from running the row's code. The array is the judge's own example, -10, -3, 0, 5 and 9, which is also the row's lesson.

## The two builds

| Reading | Lower middle | Upper middle |
| --- | --- | --- |
| The order before | 0, -10, -3, 5, 9 | 0, -3, -10, 9, 5 |
| The order in order | -10, -3, 0, 5, 9 | -10, -3, 0, 5, 9 |
| Height | 3 | 3 |
| Balanced | yes | yes |

## The counts

| Count | Value |
| --- | --- |
| Values read | 5 |
| Nodes made | 5 |
| Recursive calls | 11 |
| Height | 3 |

## The other shapes

| Question | Answer |
| --- | --- |
| Seven values | both middles build the order 4, 2, 1, 3, 6, 5, 7 at height 3 |
| An empty array | no root, one call, no nodes |
| One value | one node, three calls, height 1 |
| The list form | the upper-middle order, in eleven calls |

## The two problems

| Problem | Example | Answer |
| --- | --- | --- |
| 108 | the array -10, -3, 0, 5, 9 | a balanced tree of height 3 whose order in order is the array |
| 109 | the list -10, -3, 0, 5, 9 | the order before 0, -3, -10, 9, 5, height 3 |

The judge accepts any height-balanced tree, so the lower-middle order is as correct as the upper-middle one; only the printed example matches the upper middle.

![Diagram: the ledger of the lesson array](../diagrams/bal-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The array -10 -3 0 5 9] --> B[Lower middle 0 -10 -3 5 9]
  B --> C[Upper middle 0 -3 -10 9 5]
  C --> D[Both are height three and balanced]
  D --> E[The judge accepts both]
```

</details>

## Where to read next

- [Why the middle balances the tree](../explanations/bal-middle.md)
- [The cost of the build](../explanations/bal-cost.md)
- [Practice route](../problem-sets/bal-practice.md)
