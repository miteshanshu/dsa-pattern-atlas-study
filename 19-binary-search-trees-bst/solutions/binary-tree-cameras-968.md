[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 968. Binary Tree Cameras

## The statement

A camera on a node watches that node, its parent and its immediate children. Return the fewest cameras that watch every node of a tree.

## Hints

1. A node's state depends on its children, so the walk goes from the leaves up.
2. Three states are enough: the node has a camera, the node is covered without one, or the node still needs its parent to place one.
3. A node with an uncovered child must take a camera, and a node with a camera among its children is covered; a node with neither waits for its parent.

## The solution

```java
/** LeetCode 968. Binary Tree Cameras. */
public final class Q968 {

    private static final int NEEDS = 0;
    private static final int COVERED = 1;
    private static final int HAS = 2;

    private static int cameras;

    private Q968() {
    }

    /**
     * The fewest cameras that watch every node, where a camera watches its node, its parent and its
     * immediate children.
     *
     * <p>Each call reports its subtree's state from the children up: a node with a camera, a node
     * that is covered without one, or a node that still needs its parent to place one. A node with
     * an uncovered child must take a camera, a node with a camera among its children is covered,
     * and a node with neither waits for its parent.</p>
     */
    public static int minCameraCover(BstNode root) {
        cameras = 0;
        if (walk(root) == NEEDS) {
            cameras++;
        }
        return cameras;
    }

    private static int walk(BstNode node) {
        if (node == null) {
            return COVERED;
        }
        int left = walk(node.left);
        int right = walk(node.right);
        if (left == NEEDS || right == NEEDS) {
            cameras++;
            return HAS;
        }
        if (left == HAS || right == HAS) {
            return COVERED;
        }
        return NEEDS;
    }
}
```

## What it costs

One visit per node and a constant amount of work at each, so the time is the number of nodes and the space is the height of the recursion.

## On the official examples

- The tree 0, 0, 0, 0, 0 needs one camera, placed on a node that watches itself, its parent and its two children.
- The deeper tree of six nodes needs two.

## Why an empty child is covered

An empty subtree holds no node that could be unwatched, so it reports itself as covered. That is what makes a leaf report that it needs its parent: both of its children are empty and covered, so it waits for a camera above it, and the root is the one node that has no parent to wait for.

![Diagram: the camera reading](../diagrams/lb-solution-968.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Ask the children] --> B{Any child needs coverage}
  B -->|yes| C[Place a camera here]
  B -->|no| D{Any child has a camera}
  D -->|yes| E[This node is covered]
  D -->|no| F[Wait for the parent]
```

</details>

## Where to read next

- [The guide behind the report](../../patterns/postorder-tree-dp.md)
- [The sum reading next door](maximum-sum-bst-in-binary-tree-1373.md)
- [The row that teaches the report](../notes/19-largest-bst-in-binary-tree.md)
