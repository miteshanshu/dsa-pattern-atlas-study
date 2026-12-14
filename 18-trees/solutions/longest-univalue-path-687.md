[Trees](../README.md) | [Repository root](../../README.md)

# 687. Longest Univalue Path

## The statement

Given the root of a binary tree, return the length of the longest path in which every node has the same value. The length is counted in edges, and the path need not pass through the root.

## Hints

1. A path through a node can use a side only when that side's child has the same value as the node.
2. Each subtree returns the longest run that can still continue upward.
3. The answer is the largest pair of matching sides added anywhere, counted in edges.

## The solution

```java
public final class Q687 {

    private int best;

    public int longestUnivaluePath(PathNode root) {
        best = 0;
        run(root);
        return best;
    }

    private int run(PathNode node) {
        if (node == null) {
            return 0;
        }
        int left = run(node.left);
        int right = run(node.right);
        int through = 0;
        int upward = 0;
        if (node.left != null && node.left.value == node.value) {
            through += left + 1;
            upward = Math.max(upward, left + 1);
        }
        if (node.right != null && node.right.value == node.value) {
            through += right + 1;
            upward = Math.max(upward, right + 1);
        }
        if (through > best) {
            best = through;
        }
        return upward;
    }
}
```

## Why it is right

A run that turns at a node uses both sides only when each side's child matches the node's value, and each such side contributes its own run plus the one edge to the node. A run that continues upward may use only one side, so the returned value is the longer matching side. Taking the largest pair over all nodes gives the longest run in the tree, because every run turns at exactly one node.

## Cost

One visit per node, so the cost is linear, and the extra space is the height of the tree.

## Edges

- `[5, 4, 5, 1, 1, null, 5]` answers `2`.
- `[1, 4, 5, 4, 4, null, 5]` answers `2`.
- The empty tree and a single node answer `0`, because a path needs an edge.
- `[1, 1, 1]` answers `2`, and `[1, 2, 3]` answers `0`.

![Diagram: matching sides only](../diagrams/diam-solution-687.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Ask each subtree for its run] --> B[Keep a side only if the child has the same value]
  B --> C[Update the best with both sides added]
  C --> D[Return the longer matching side]
```

</details>
