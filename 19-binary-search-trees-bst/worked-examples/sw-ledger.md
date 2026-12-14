[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The ledger of the fifteenth row

## What this page records

Every reading on this page comes from running the row's code, not from working it out by hand. The tree is the chapter's lesson tree of seven values, 50, 30, 70, 20, 40, 60 and 80, with two of its values exchanged.

## The broken tree

| Reading | Value |
| --- | --- |
| The order | 60, 30, 40, 50, 20, 70, 80 |
| Descents | 2 |
| Adjacent pairs compared | 6 |
| Larger misplaced value | 60 |
| Smaller misplaced value | 20 |
| Neighbours in the order | no |
| The repaired order | 20, 30, 40, 50, 60, 70, 80 |

## The other shapes

| Question | Answer |
| --- | --- |
| A chain with two neighbours exchanged | order 10, 30, 20, one descent, two comparisons |
| An empty tree | no comparisons, nothing found |
| The array form on the lesson order | two descents, first 60, second 20 |

The array form repairs by position and gives back the same sorted order as the walk, which is the cross-check this row relies on.

## The two problems

| Problem | Example | Answer |
| --- | --- | --- |
| 98 | the tree 2 with children 1 and 3 | a search tree |
| 98 | the tree 5 with 1 and 4, where 4 has 3 and 6 | not a search tree |
| 501 | the tree 1 with a right child 2 that has a left child 2 | the value 2 |

The validation reading agrees with the bounds reading on every shape the row checked, and the mode reading agrees with a map count on every shape that is a search tree.

![Diagram: the ledger of the lesson tree](../diagrams/sw-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The lesson order 60 30 40 50 20 70 80] --> B[Two descents]
  B --> C[Larger 60 and smaller 20]
  C --> D[Exchange them]
  D --> E[The order 20 to 80]
```

</details>

## Where to read next

- [The pass that remembers one value](../explanations/sw-pass.md)
- [Why both ends are kept](../explanations/sw-ends.md)
- [Practice route](../problem-sets/sw-practice.md)
