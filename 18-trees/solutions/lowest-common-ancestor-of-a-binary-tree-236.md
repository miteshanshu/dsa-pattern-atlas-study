[Trees](../README.md) | [Repository root](../../README.md)

# 236. Lowest Common Ancestor of a Binary Tree

## The statement

Given a binary tree and two of its nodes, return their lowest common ancestor: the deepest node that has both of them in its subtree, where a node counts as its own descendant.

## Hints

1. A node that is one of the targets answers with itself.
2. A node that finds a target on both sides is the answer.
3. A node that finds one side empty passes the other side's answer up.

## The solution

```java
public final class Q236 {

    private Q236() {
    }

    public static BalNode lowestCommonAncestor(BalNode root, BalNode first, BalNode second) {
        if (root == null || root == first || root == second) {
            return root;
        }
        BalNode left = lowestCommonAncestor(root.left, first, second);
        BalNode right = lowestCommonAncestor(root.right, first, second);
        if (left != null && right != null) {
            return root;
        }
        return left != null ? left : right;
    }
}
```

## Why it is right

Each call returns the answer for its subtree, or null when neither target is in it. If both sides return something, the two targets are on opposite sides, so this node is the lowest one above both. If only one side returns something, the answer lies in that side and the other side cannot improve on it. When a node is itself a target, it is the lowest ancestor of that target, which is why it answers with itself.

## Cost

One visit per node, so the cost is linear, and the extra space is the height of the tree.

## Edges

- `[3, 5, 1, 6, 2, 0, 8, null, null, 7, 4]` with five and one answers `3`.
- The same tree with five and four answers `5`, because five is an ancestor of four.
- `[1, 2]` with one and two answers `1`.
- Asking for a node and itself answers that node.

![Diagram: both sides found](../diagrams/bal-solution-236.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Ask the left subtree for a match] --> B[Ask the right subtree for a match]
  B --> C[Both sides found, so this node is the answer]
  C --> D[One side found, so pass it up]
```

</details>
