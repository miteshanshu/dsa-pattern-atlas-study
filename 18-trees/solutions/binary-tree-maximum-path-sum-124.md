[Trees](../README.md) | [Repository root](../../README.md)

# 124. Binary Tree Maximum Path Sum

## The statement

A path is a sequence of nodes where each neighbouring pair is joined by an edge, and no node appears twice. Given the root of a binary tree, return the largest sum of node values along any non-empty path. The path need not pass through the root.

## Hints

1. A path that turns at a node is that node's value plus the best gain from each side.
2. A subtree offers its parent the best gain that goes through it, which is its value plus the larger side.
3. A negative gain is worse than no branch at all, so clamp it to zero.

## The solution

```java
public final class Q124 {

    private int best;

    public int maxPathSum(PathNode root) {
        best = Integer.MIN_VALUE;
        gain(root);
        return best;
    }

    private int gain(PathNode node) {
        if (node == null) {
            return 0;
        }
        int left = Math.max(0, gain(node.left));
        int right = Math.max(0, gain(node.right));
        if (node.value + left + right > best) {
            best = node.value + left + right;
        }
        return node.value + Math.max(left, right);
    }
}
```

## Why it is right

Every path turns at exactly one node, so the largest path is the largest value of `node plus both gains` over all nodes. The gain a subtree returns is the best a path through its parent can take from that side, and clamping it at zero drops branches that would only lose value. Starting the best below any possible answer keeps an all-negative tree correct.

## Cost

One visit per node, so the cost is linear, and the extra space is the height of the tree.

## Edges

- `[1, 2, 3]` answers `6`.
- `[-10, 9, 20, null, null, 15, 7]` answers `42`.
- A single node of `-3` answers `-3`, not `0`.
- `[-2, -1]` answers `-1`, because the single larger value beats any longer path.

![Diagram: gains with a clamp](../diagrams/diam-solution-124.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Ask each subtree for its gain] --> B[Clamp a negative gain to zero]
  B --> C[Update the best with value plus both gains]
  C --> D[Return value plus the larger gain]
```

</details>
