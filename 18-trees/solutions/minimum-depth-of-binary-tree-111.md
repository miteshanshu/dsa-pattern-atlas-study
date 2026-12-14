[Trees](../README.md) | [Repository root](../../README.md)

# 111. Minimum Depth of Binary Tree

## The statement

Given a binary tree, return its minimum depth, which is the number of nodes along the shortest path from the root down to the nearest leaf. A leaf is a node with no children.

## Hints

1. A queue reads levels in order, so the first leaf it meets is on the shortest path.
2. A node with one child is not a leaf, so the recursion cannot take a missing side as zero.
3. The queue can return as soon as it finds a leaf, and the recursion cannot.

## The solution

```java
public final class Q111 {

    private Q111() {
    }

    public static int minDepth(MinNode root) {
        if (root == null) {
            return 0;
        }
        Deque<MinNode> queue = new ArrayDeque<>();
        queue.add(root);
        int depth = 0;
        while (!queue.isEmpty()) {
            int width = queue.size();
            depth++;
            for (int at = 0; at < width; at++) {
                MinNode node = queue.remove();
                if (node.left == null && node.right == null) {
                    return depth;
                }
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
        }
        return depth;
    }
}
```

## Why it is right

Each pass reads exactly one level, because the queue holds the children of the level before and the size fixes the width. Levels are read from the root downwards, so the first node with no children that the walk meets sits at the smallest possible depth, and returning there gives the shortest path.

## Cost

The worst case is one visit per node, but the walk stops at the first leaf, so on a tree with a short branch it reads far fewer. The queue holds at most one level.

## Edges

- `[3, 9, 20, null, null, 15, 7]` answers `2`, because nine is a leaf at the second level.
- A right chain of five nodes answers `5`.
- The empty tree answers `0`, and a single node answers `1`.
- A root with one child three levels down answers `3`, not `2`.

![Diagram: stop at the first leaf](../diagrams/mind-solution-111.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read one level of the queue] --> B[Stop if a node has no children]
  B --> C[Otherwise push its children]
  C --> D[Count the level and repeat]
```

</details>
