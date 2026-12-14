[Trees](../README.md) | [Repository root](../../README.md)

# 110. Balanced Binary Tree

## The statement

Given a binary tree, decide whether it is height-balanced: at every node, the heights of the two subtrees differ by at most one.

## Hints

1. Every node needs its two subtree heights, which is the same walk the depth lessons use.
2. Recomputing a height at every node makes the walk quadratic; carry the failure back instead.
3. A negative height is a convenient way to say that a subtree is already unbalanced.

## The solution

```java
public final class Q110 {

    private Q110() {
    }

    public static boolean isBalanced(MinNode root) {
        return height(root) >= 0;
    }

    private static int height(MinNode node) {
        if (node == null) {
            return 0;
        }
        int left = height(node.left);
        int right = height(node.right);
        if (left < 0 || right < 0 || Math.abs(left - right) > 1) {
            return -1;
        }
        return 1 + Math.max(left, right);
    }
}
```

## Why it is right

Each call returns the height of its subtree, or minus one if that subtree is already unbalanced somewhere. A node is therefore unbalanced exactly when one of its sides reports failure or its own two heights differ by more than one, which is the definition applied at every node in one pass.

## Cost

One visit per node, so the cost is linear, and the extra space is the height of the tree. Recomputing a height at each node instead would be quadratic.

## Edges

- `[3, 9, 20, null, null, 15, 7]` answers `true`.
- `[1, 2, 2, 3, 3, null, null, 4, 4]` answers `false`.
- The empty tree answers `true`, and a single node answers `true`.
- A chain answers `false`, because its root's two sides differ by more than one.

![Diagram: heights with a failure value](../diagrams/mind-solution-110.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Ask each subtree for its height] --> B[If either side is unbalanced, report it upward]
  B --> C[If the two heights differ by more than one, report it]
  C --> D[Otherwise return one plus the larger]
```

</details>
