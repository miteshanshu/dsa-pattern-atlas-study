[Trees](../README.md) | [Repository root](../../README.md)

# 543. Diameter of Binary Tree

## The statement

Given the root of a binary tree, return the length of its diameter, which is the number of edges on the longest path between any two nodes. The path need not pass through the root.

## Hints

1. A path through a node uses one subtree on the left and one on the right, so its length is the two depths added.
2. The answer is the largest such sum anywhere in the tree, not the one at the root.
3. The same walk still has to return a depth to the node above, so it carries two numbers.

## The solution

```java
public final class Q543 {

    private int best;

    public int diameterOfBinaryTree(DepthNode root) {
        best = 0;
        depth(root);
        return best;
    }

    private int depth(DepthNode node) {
        if (node == null) {
            return 0;
        }
        int left = depth(node.left);
        int right = depth(node.right);
        if (left + right > best) {
            best = left + right;
        }
        return 1 + Math.max(left, right);
    }
}
```

## Why it is right

Each call returns the depth of its subtree, which is what the node above needs, and on the way it records the longest path that turns at this node, which is the two subtree depths added. Every path in a tree turns at exactly one node, so taking the largest sum over all nodes gives the longest path in the tree.

## Cost

One visit per node, so the cost is linear, and the extra space is the height of the tree.

## Edges

- `[1, 2, 3, 4, 5]` answers `3`.
- `[1, 2]` answers `1`, and the empty tree answers `0`.
- A single node answers `0`, because a path needs two nodes.
- A left chain of four nodes answers `3`, which is its number of edges.

![Diagram: depth plus best path](../diagrams/md-solution-543.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Ask the left subtree for its depth] --> B[Ask the right subtree for its depth]
  B --> C[The path through this node is the two added]
  C --> D[Keep the best path seen so far]
  D --> E[Return one plus the larger depth]
```

</details>
