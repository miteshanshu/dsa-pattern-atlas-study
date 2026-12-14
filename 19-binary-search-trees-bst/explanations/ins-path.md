[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Where a value goes

## One empty place per value

A search tree has exactly one place for a value it does not yet hold. The rule narrows the candidates at every comparison, and when the walk reaches an empty reference there is nothing left to choose between, so the insert has no decision to make beyond following the rule.

On the lesson tree the value ninety compares fifty, seventy and eighty, and eighty's right reference is empty, so ninety becomes eighty's right child. The value ten compares fifty, thirty and twenty, and twenty's left reference is empty. Both take three comparisons, and both arrive as leaves.

## The path is the proof of the cost

Writing the compared values down shows why an insert costs what it costs. The path has one entry per comparison, so its length is the cost, and the last entry is the parent of the new node. A search for the same value walks the same path, which is why an insert and a miss cost the same.

## Why nothing else moves

The new node hangs on an empty reference, so no existing node changes its own links and no existing relation between two nodes changes. That is the whole reason an insert is the easy operation of the three: it adds a leaf and touches one link.

## A duplicate has no place

A value equal to a node cannot go left and cannot go right, because both sides are reserved for values that are strictly smaller or strictly larger. The insert therefore stops on the node that already holds the value and changes nothing, which is also why the problem statements guarantee that the value is new.

![Diagram: the path of an insert](../diagrams/ins-path.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Insert ninety] --> B[Fifty is smaller]
  B --> C[Seventy is smaller]
  C --> D[Eighty is smaller]
  D --> E[Eighty has no right child]
  E --> F[Three comparisons, one new leaf]
```

</details>

## Where to read next

[Why the order decides the shape](ins-shape.md) shows the chain a sorted stream builds, and the [ledger](../worked-examples/ins-ledger.md) records every count this row prints.
