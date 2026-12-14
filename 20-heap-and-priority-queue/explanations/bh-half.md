[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Why the bottom half is already done

## The indexes decide it

The array form of a complete tree gives index i its children at 2i+1 and 2i+2. A child exists only while its index is inside the array, so the last node with a child is the largest i for which 2i+1 is still inside, which is n/2-1.

| n | The last node with a child | Leaves |
| --- | --- | --- |
| 7 | 2 | 3, 4, 5 and 6 |
| 2 | 0 | 1 |
| 1 | none | the only node |
| 0 | none | none |

## A leaf is a heap of one

A node with no children cannot break the rule, because the rule compares a parent with its children and there are none. So every leaf is a heap on its own, and the second half of the array is a forest of heaps that need no work.

## Why the loop runs backwards

Repairing a node needs both of its subtrees to be heaps already. Going from the last node with a child down to the root guarantees exactly that: every node is repaired after its children, which is the same reason a postorder walk visits children first.

| Order | What the repair meets |
| --- | --- |
| Left to right from the root | subtrees that have not been repaired yet |
| Right to left from the middle | subtrees that are already heaps |

![Diagram: the last node with a child](../diagrams/bh-half.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Index i has children at 2i+1 and 2i+2] --> B[A child exists only while that index is in range]
  B --> C[So the last node with a child is the middle minus one]
  C --> D[Everything after it is a leaf]
  D --> E[And a leaf is a heap of one]
```

</details>

## Where to read next

- [What the build costs](bh-cost.md)
- [A build or a push for every value](../comparisons/bh-forms.md)
- [The row that teaches the build](../notes/05-build-heap.md)
