[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Postorder reports or testing every subtree

## The two readings

| Reading | What it asks | Cost |
| --- | --- | --- |
| Postorder reports | each node once, from the leaves up | one visit per node |
| Testing every subtree | every subtree, with bounds carried down | a walk per node |

Both answer the same question, and only the first uses what the children already computed.

## Where the second reading is still useful

Testing one subtree with bounds is the right tool when only one subtree has to be judged, which is the validation question of an earlier row. It is the wrong tool for finding the largest one, because it throws away the answers it computed on the way down.

| Question | Reading |
| --- | --- |
| Is this tree a search tree | bounds carried down, one pass |
| Which subtree is the largest search tree | reports carried up, one pass |
| Is every subtree a search tree | reports carried up, one pass |

## The state a report can carry

The report is not fixed. It can carry a size, a sum, a state, or a count, depending on the question.

| Question | What the report carries |
| --- | --- |
| Largest search subtree | search flag, size, smallest, largest |
| Largest sum of a search subtree | the same, with the sum |
| Fewest cameras on a tree | one of three states |

The camera question shows how far the idea stretches: nothing about the report is a value range, and the state says whether the node has a camera, is covered without one, or still needs its parent to place one.

![Diagram: the two readings and the state a report can carry](../diagrams/lb-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Bounds carried down judge one tree] --> B[Reports carried up find the largest one]
  B --> C[The report can carry a size and a sum]
  C --> D[Or a state, as the camera question does]
  D --> E[Both readings visit each node once]
```

</details>

## Where to read next

- [The report that goes up the tree](../explanations/lb-report.md)
- [The ledger of this row](../worked-examples/lb-ledger.md)
- [The row that teaches the report](../notes/19-largest-bst-in-binary-tree.md)
