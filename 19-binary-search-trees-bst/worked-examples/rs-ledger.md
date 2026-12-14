[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The ledger of the twentieth row

## What this page records

Every reading here comes from running the row's code. The lesson tree is the chapter's own, and the chain is the shape that makes pruning cost nothing.

## The lesson tree

The tree 50, 30, 70, 20, 40, 60, 80.

| Reading | Sum | Visits | Prunes |
| --- | --- | --- | --- |
| Range 30 to 60 | 180 | 6 | 2 |
| The same range, full walk | 180 | 7 | 0 |
| Range 10 to 90 | 350 | 7 | 0 |
| Range 100 to 200 | 0 | 3 | 3 |

## The other shapes

| Shape | Reading | Value |
| --- | --- | --- |
| One node, 7, range 7 to 7 | sum | 7 |
| One node, 7, range 7 to 7 | visits | 1 |
| An empty tree | sum | 0 |
| An empty tree | visits | 0 |
| Chain of seven, range 6 to 7 | sum | 13 |
| Chain of seven, range 6 to 7 | visits | 7 |
| Chain of seven, range 6 to 7 | prunes | 5 |

## The two problems

| Problem | Reading | Answer |
| --- | --- | --- |
| 230 | third smallest of the lesson tree | 40 |
| 230 | first smallest of the lesson tree | 20 |
| 230 | seventh smallest of the lesson tree | 80 |
| 96 | one value | 1 |
| 96 | three values | 5 |
| 96 | five values | 42 |
| 96 | nineteen values | 1767263190 |

Both readings are checked against a brute force on random shapes: the range sum against a walk that tests every node, and the count against a recursion that tries every root.

![Diagram: the ledger of the lesson tree](../diagrams/rs-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Lesson tree, range 30 to 60] --> B[Sum 180 in six visits]
  B --> C[Two subtrees pruned]
  C --> D[The full walk needs seven visits]
  D --> E[A range of 100 to 200 sums nothing in three]
```

</details>

## Where to read next

- [The rule that rules a subtree out](../explanations/rs-report.md)
- [What pruning saves](../explanations/rs-cost.md)
- [Practice route](../problem-sets/rs-practice.md)
