[Trees](../README.md) | [Repository root](../../README.md)

# Reading the two heights

## Why following the left spine is enough

In a complete tree every level but the last is full, and the last is filled from the left. So the height of any subtree is the number of left edges below it, plus one: if a left child exists, the level below is not empty, and the spine continues. Following left children until there is none gives the height in one pass down that side, without touching the other.

## The comparison

At a node, the left height and the right height differ by at most one, because the tree is complete. Two cases follow.

- Equal heights: the left subtree is full to the bottom, so it is perfect and its count is known.
- Left taller by one: the right subtree is full to its own bottom, so it is perfect, and the left one is the side that still has a partial last level.

## Why only one side is counted

The perfect side is answered by its height alone: a perfect tree of height `h` has two to the `h` minus one nodes. The other side is the only place where the last level can be partial, so the walk descends into it and repeats. The count of the perfect side is added without visiting its nodes.

## The base cases

An empty tree answers zero, and a single node answers one, because both of its heights are zero and the perfect side is empty.

## The counting

Each visit compares two heights and adds one perfect subtree, so a tree counted in `v` visits uses `v` perfect subtrees. The lesson's six nodes take three visits, and a perfect seven-node tree also takes three, because only the rightmost path is walked.

![Diagram: the two heights](../diagrams/count-heights.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Height follows the left spine] --> B[Compare the two]
  B --> C[Equal: the left is perfect]
  C --> D[Taller: the right is perfect]
  D --> E[Count the other side]
```

</details>
