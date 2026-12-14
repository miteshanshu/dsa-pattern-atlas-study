[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The ledger of the nineteenth row

## What this page records

Every reading here comes from running the row's code. The lesson tree is the one the row walks, and the chapter's own lesson tree is the shape that is a search tree whole.

## The lesson tree

| Reading | Value |
| --- | --- |
| Nodes visited | 6 |
| Largest search subtree | 3 nodes |
| Its sum | 14 |
| The whole tree | not a search tree |

## The whole chapter tree

| Reading | Value |
| --- | --- |
| Nodes visited | 7 |
| Largest search subtree | 7 nodes |
| Its sum | 350 |

## The other shapes

| Question | Answer |
| --- | --- |
| One value | one node, sum 1 |
| An empty tree | nothing, no visits |
| Three negative values | the largest search subtree is one node, and the best sum is 0 because an empty tree beats every negative sum |

## The two problems

| Problem | Example | Answer |
| --- | --- | --- |
| 1373 | the tree 1, 4, 3, 2, 4, 2, 5, 4, 6 | 20 |
| 1373 | the tree 4, 3, 1, 2 | 2 |
| 1373 | the tree -4, -2, -5 | 0 |
| 968 | the tree 0, 0, 0, 0, 0 | 1 |
| 968 | the deeper tree of six nodes | 2 |

The sum reading is checked against the engine on random shapes, and the camera reading against a brute force over every set of cameras on small trees.

![Diagram: the ledger of the lesson tree](../diagrams/lb-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The lesson tree of six nodes] --> B[Three nodes form the largest search tree]
  B --> C[Their sum is fourteen]
  C --> D[The chapter tree is a search tree whole]
  D --> E[Seven nodes and a sum of 350]
```

</details>

## Where to read next

- [The report that goes up the tree](../explanations/lb-report.md)
- [Why one pass is enough](../explanations/lb-cost.md)
- [Practice route](../problem-sets/lb-practice.md)
