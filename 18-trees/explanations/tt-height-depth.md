[Trees](../README.md) | [Repository root](../../README.md)

# Height and depth

## Two counts on one path

Depth and height both count edges on a path, and both start at zero. The difference is which end of the path they start from. The depth of a node starts at the root and counts down to that node. The height of a node starts at that node and counts down to the deepest leaf below it.

On the lesson tree, node four has depth two, because two edges separate it from the root. It has height zero, because it is a leaf and there is nothing below it. Node one has depth zero and height two, which is the whole tree's height. The two numbers are as far apart as they can be at the two ends of the tree.

## Why the root's height is the tree's height

A tree's height is the longest path from its root down to any leaf. That is exactly the definition of the root's own height, so the two are the same number and there is no separate rule to remember.

Depth has no such summary. There is no "depth of the tree" that means anything useful, because depth is a property of a node rather than of the tree. What is useful is the largest depth, and that is the height again: the deepest node is the one at the end of the longest path.

## Counting each one

Depth is counted on the way down: start at zero at the root and add one for each edge taken. Height is counted on the way back up: a leaf answers zero, and every other node answers one more than the taller of its two children. That is why a walk that reports both carries its depth as an argument and returns its height as a result.

## Where it goes wrong

- Reporting the height of a leaf as one, which counts the leaf itself instead of the edges below it.
- Taking the smaller child's height, which reports the shortest path instead of the longest.
- Calling the root's depth one, which shifts every depth by one.
- Reporting the height of an empty tree as zero, when no path exists at all.

![Diagram: depth down, height up](../diagrams/tt-height-depth.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Depth is counted from the root down] --> B[The root has depth zero]
  B --> C[Height is counted from a node down to a leaf]
  C --> D[A leaf has height zero]
  D --> E[The tree's height is the root's height]
```

</details>
