[Trees](../README.md) | [Repository root](../../README.md)

# 09. Minimum Depth

## The problem in one line

The minimum depth of a tree is the number of nodes on the shortest path from the root down to a leaf, and a leaf is a node with no children at all.

## Why the trap is the whole lesson

The [maximum depth lesson](08-maximum-depth.md) could take the larger of two subtrees, because a missing child never made a path shorter. The minimum is the other way round: a missing child looks like a path of length zero, so a node with only one child would report a depth of two if the recursion took the smaller side blindly.

A node with one child is not a leaf. So the recursion has three cases: no children at all means one, one child means one plus that child's answer, and two children means one plus the smaller of the two.

## The two forms on the lesson tree

On a five-node tree, one with two and three below it and four and five below two, the nearest leaf is three, so the minimum depth is two while the longest path is three. The queue meets three at the second level and stops, having read three nodes of five; the recursion reads all five and answers the same two.

On a tree whose root has a left subtree and no right child, the queue answers three and the recursion answers three, and a blind `min` would have answered two.

## The code

The recursion, with the one-child case written out:

```java
    private int walk(MinNode node) {
        if (node == null) {
            return 0;
        }
        visits++;
        if (node.left == null) {
            return 1 + walk(node.right);
        }
        if (node.right == null) {
            return 1 + walk(node.left);
        }
        return 1 + Math.min(walk(node.left), walk(node.right));
    }
```

The queue form, which stops at the first leaf, and the array-form oracle are in [Minimum](../src/main/java/atlas/atmin/Minimum.java) and [MinOracle](../src/main/java/atlas/atmin/MinOracle.java).

## What it costs

The recursion reads every node, because it cannot know which side is shorter without finishing both. The queue reads only as far as the nearest leaf, which on a bushy tree is far fewer nodes, so the queue is the better form for this question even though both are linear in the worst case.

## Where it goes wrong

- Taking the smaller of the two subtree answers without checking for a missing child, which makes a one-child node look like a leaf.
- Returning zero for a node with one child.
- Counting edges instead of nodes.
- Letting the queue read deeper levels after a leaf has been found.

The [queue page](../explanations/mind-queue.md) and the [recursion page](../explanations/mind-recursion.md) take the two forms apart, and the [comparison](../comparisons/mind-forms.md) sets them side by side.

![Diagram: the shortest path to a leaf](../diagrams/09-minimum-depth.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The minimum depth is the shortest root to leaf path] --> B[A leaf is a node with no children]
  B --> C[A node with one child is not a leaf]
  C --> D[So the recursion must follow the only child]
  D --> E[A queue meets the nearest leaf first]
```

</details>
