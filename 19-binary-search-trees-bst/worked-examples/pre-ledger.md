[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The ledger of the sixteenth row

## What this page records

Every reading here comes from running the row's code. The tree is the chapter's lesson tree of seven values, and its preorder is the sequence the build reads.

## The lesson build

| Reading | Value |
| --- | --- |
| The sequence | 50, 30, 20, 40, 70, 60, 80 |
| The order in order | 20, 30, 40, 50, 60, 70, 80 |
| Values read | 7 |
| Recursive calls | 15 |
| Comparisons against a bound | 13 |

## The two builds

| Build | Lesson tree | Chain of seven |
| --- | --- | --- |
| Upper bound, comparisons | 13 | 13 |
| Insertion, comparisons | 10 | 21 |
| Insertion, height | 2 | 6 |

## The other shapes

| Question | Answer |
| --- | --- |
| An empty sequence | no root, one call, no comparisons |
| One value | one node, three calls, one comparison |
| A repeated value | it lands on the left, because the bound refuses only what is above it |

## The two problems

| Problem | Example | Answer |
| --- | --- | --- |
| 1008 | the sequence 8, 5, 1, 7, 10, 12 | the order in order 1, 5, 7, 8, 10, 12 |
| 1008 | the sequence 1, 3 | a root of 1 with a right child of 3 |
| 105 | preorder 3, 9, 20, 15, 7 with inorder 9, 3, 15, 20, 7 | the preorder of the built tree is the sequence given |

The two-order reading is checked on the same random trees as the bound reading, and both give back the order they were given.

![Diagram: the ledger of the lesson tree](../diagrams/pre-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The sequence 50 30 20 40 70 60 80] --> B[Fifteen calls and thirteen comparisons]
  B --> C[The order 20 to 80]
  C --> D[Insertion takes ten comparisons here]
  D --> E[And twenty one on a chain]
```

</details>

## Where to read next

- [Why one bound is enough](../explanations/pre-bound.md)
- [The cost on two shapes](../explanations/pre-cost.md)
- [Practice route](../problem-sets/pre-practice.md)
