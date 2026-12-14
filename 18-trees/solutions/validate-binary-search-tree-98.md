[Trees](../README.md) | [Repository root](../../README.md)

# 98. Validate Binary Search Tree

## The statement

Given the root of a binary tree, decide whether it is a valid binary search tree: every value in a left subtree is strictly less than its node's value, and every value in a right subtree is strictly greater.

## Hints

1. Comparing a node with its own children is not enough; a deep value can be out of place.
2. Carry the allowed range down, or return the range a subtree covers up.
3. Equal values are not allowed, so both comparisons are strict.

## The solution

```java
public final class Q98 {

    private Q98() {
    }

    public static boolean isValidBST(BalNode root) {
        return valid(root, null, null);
    }

    private static boolean valid(BalNode node, Integer low, Integer high) {
        if (node == null) {
            return true;
        }
        if (low != null && node.value <= low) {
            return false;
        }
        if (high != null && node.value >= high) {
            return false;
        }
        return valid(node.left, low, node.value) && valid(node.right, node.value, high);
    }
}
```

## Why it is right

Every node is checked against the open range its ancestors allow: the left child's range ends at the node's value and the right child's starts there. A value outside its range breaks the search property somewhere above it, which is exactly what the check rejects, and the empty tree satisfies every range.

## Cost

One visit per node, so the cost is linear, and the extra space is the height of the tree. Rechecking a subtree at each node instead would be quadratic.

## Edges

- `[2, 1, 3]` answers `true`, and `[5, 1, 4, null, null, 3, 6]` answers `false`.
- The empty tree answers `true`, and a single node answers `true`.
- `[2, 2, 2]` answers `false`, because the comparison is strict.
- `[3, 2, null, 1]` answers `true`, a left chain in decreasing order.

![Diagram: a range per node](../diagrams/bal-solution-98.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Carry the allowed range down] --> B[The left side must stay below the node]
  B --> C[The right side must stay above it]
  C --> D[Any value outside its range fails the check]
```

</details>
