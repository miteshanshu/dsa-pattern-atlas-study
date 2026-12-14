[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The two edges

## Two branches, four steps

On the lesson tree the smallest value is reached by comparing fifty, then thirty, then twenty, and the largest by comparing fifty, then seventy, then eighty. Each end costs two steps and the two together cost four, on a tree of seven nodes.

The walk in order would cost seven visits for the same two answers, and the difference is the rule: a comparison against the root already tells the walk that everything smaller than fifty is on the left, so the right side is not the place to look for the smallest value.

## Why neither edge needs the other side

The smallest value cannot be on the right of any node, because everything on the right is larger than that node. The same argument applies at every step down the left edge, so no node on the right of the path can ever be the answer. The two ends are independent searches, and neither one reads a node the other reads, apart from the root.

## What the edge looks like

The left edge is a list of values that strictly decrease, from the root down to the smallest. The right edge is a list that strictly increases. On the lesson tree those lists are fifty, thirty, twenty and fifty, seventy, eighty, and both are two edges long.

## The empty tree

An empty tree has no smallest value and no largest one. The row's engine refuses the question rather than returning a placeholder, because a placeholder would be indistinguishable from a real value and would make every later comparison wrong.

![Diagram: the two edges](../diagrams/ext-edges.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Fifty, then thirty, then twenty] --> B[Two edges to the smallest]
  B --> C[Fifty, then seventy, then eighty]
  C --> D[Two edges to the largest]
  D --> E[Both ends in four steps]
```

</details>

## Where to read next

[What the shape does to the cost](ext-chain.md) shows a chain where one end is free, and the [ledger](../worked-examples/ext-ledger.md) records every count this row prints.
