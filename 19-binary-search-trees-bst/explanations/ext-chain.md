[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# What the shape does to the two edges

## The same values, two costs

A tree built from a sorted stream is a right chain: every value is larger than the one before it, so every value goes to the right. On a chain of seven values the left edge is a single node, the root, so the smallest value costs nothing to find, and the right edge is six edges long, so the largest value costs six steps.

A balanced tree of the same seven values costs two steps on each side, which is the better pair of numbers.

## Why one end can be free

The smallest value costs nothing when the root has no left child, because the root is then the leftmost node. That happens on any tree whose root is the smallest value, which a sorted stream guarantees. The same is true of the largest value on a tree whose root is the largest, which a stream in decreasing order builds.

So the two ends of one tree can cost very different amounts, and the difference is a property of the shape rather than of the values.

## Why it matters

- An end that costs nothing tells you the root is that end, which is a useful check on a shape.
- An end that costs the height tells you the tree is a chain on that side, which is the shape a search cannot afford.
- The two costs together bound how unbalanced the tree is at its extremes, which is why the rows that follow care about the shape.

## The empty tree again

A tree with no nodes has no edges at all, so neither end exists. That case has to be refused or handled separately, because a loop over an edge assumes there is a first node to stand on.

![Diagram: one end free, one end long](../diagrams/ext-chain.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A sorted stream] --> B[One long right edge]
  B --> C[The smallest is the root]
  C --> D[The largest is six edges away]
  D --> E[One end is free, the other is not]
```

</details>

## Where to read next

[The two forms](../comparisons/ext-forms.md) compares the loop with the recursion, and [the practice route](../problem-sets/ext-practice.md) uses both problems of the row.
