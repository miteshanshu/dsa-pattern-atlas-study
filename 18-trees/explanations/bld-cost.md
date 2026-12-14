[Trees](../README.md) | [Repository root](../../README.md)

# What a build costs

## One node, one lookup

Each value becomes one node and costs one lookup of its position, so a tree of `n` values costs `n` lookups and `n` node constructions. The map is built once, in one pass over the inorder, so it costs `n` insertions.

## The shapes do not matter

A chain and a balanced tree cost the same number of lookups, because the count is per node and not per level. What the shape changes is the recursion's own depth: a chain of values nests `n` calls, and a balanced tree nests the height.

## Without the map

A scan for the split reads the inorder piece at every call. On a balanced tree the pieces halve, so the scans add up to a little more than `n` per level and the total is `n` times the height. On a chain every piece is nearly the whole array, so the scans add up to `n` squared. The map is what removes that term.

## Space

The map holds one entry per value, so it is linear. The recursion holds one path of calls, so its own space is the height. The tree itself holds one node per value, which is the answer rather than an extra cost.

## The lesson's numbers

The five-value lesson costs five lookups, five nodes and a map of five entries. A left chain of three values costs three of each. An empty pair costs nothing at all, because the first call returns before any lookup.

![Diagram: what a build costs](../diagrams/bld-cost.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One lookup per node] --> B[One map entry per value]
  B --> C[A chain nests deep]
  C --> D[A scan would cost more]
```

</details>
