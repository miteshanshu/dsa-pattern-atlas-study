[Trees](../README.md) | [Repository root](../../README.md)

# The height with a sentinel

## Two answers in one number

A height is never negative, so minus one is free to mean something else: this subtree is unbalanced. That is the trick that lets one walk answer a yes or no question while still returning a number the node above can use.

At every node the walk asks both sides, and then it has three reasons to report the sentinel: the left side reported it, the right side reported it, or the two heights differ by more than one. Otherwise it returns one plus the larger height, exactly as the [maximum depth lesson](../notes/08-maximum-depth.md) does.

## Why one pass is enough

The balance of a subtree depends only on the heights of its two sides, and those heights are what the walk returns. So a node never needs to ask again: by the time it is visited, both of its sides have already answered with everything the question needs.

A top-down check would ask for a height at every node and measure the same subtree repeatedly, which is quadratic on a chain and on any lopsided tree.

## What the counters say

On the lesson tree the walk reports six visits and no sentinel, because every node's two sides are within one of each other. On the lopsided tree it reports the sentinel twice: once where the difference is first seen, and once more as it travels up to the root.

## Where it goes wrong

- Treating the sentinel as a height, so the node above compares minus one with a real number.
- Checking only the root.
- Forgetting that an empty side is height zero, which is what makes a one-child node unbalanced when its child has children.
- Recomputing heights instead of returning them.

![Diagram: heights with a sentinel](../diagrams/bal-height.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Ask the left subtree for its height] --> B[Ask the right subtree for its height]
  B --> C[If either is negative, pass the sentinel up]
  C --> D[If the two differ by more than one, pass the sentinel up]
  D --> E[Otherwise return one plus the larger]
```

</details>
