[Trees](../README.md) | [Repository root](../../README.md)

# 404. Sum of Left Leaves

## The statement

Given the root of a binary tree, return the sum of all left leaves. A leaf is a node with no children, and a left leaf is a leaf that is the left child of its parent.

## Hints

1. A leaf is decided by the node itself: no left child and no right child.
2. A node cannot tell whether it is a left child, so the walk has to carry that fact down from the parent.
3. The root is never a left leaf, so the walk starts by saying that the node it is holding did not come from the left.

## The solution

```java
public final class Q404 {

    private Q404() {
    }

    /** The sum of the values of every left child that has no children of its own. */
    public static int sumOfLeftLeaves(TreeNode root) {
        return sum(root, false);
    }

    private static int sum(TreeNode node, boolean isLeftChild) {
        if (node == null) {
            return 0;
        }
        if (node.left == null && node.right == null) {
            return isLeftChild ? node.value : 0;
        }
        return sum(node.left, true) + sum(node.right, false);
    }
}
```

## Why it is right

Every node is visited once, and each visit decides one of three things: nothing here, because the node does not exist; a value, because this node is a leaf and it came from the left; or a sum of what its two children answer. The side is passed down as a boolean, so a leaf knows whether its parent reached it through the left link or the right one. The root is passed as not a left child, which is what keeps a single-node tree at zero.

## Cost

One visit per node and one call per edge, so the cost is linear in the number of nodes and the recursion goes as deep as the tree is tall. On a chain of ten thousand nodes the recursion would run out of stack, which is why an iterative walk is the safe form for a tree of unknown shape.

## Edges

- `[3, 9, 20, null, null, 15, 7]` answers twenty-four, because nine is the only left leaf.
- `[1]` answers zero, because the root is not a left child.
- A tree whose only child is on the right answers zero, because a right leaf is not counted.
- A tree with two left leaves at different depths adds both.

![Diagram: carry the side down the walk](../diagrams/tt-solution-404.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Start at the root, not a left child] --> B[Go down, remembering the side]
  B --> C[A node with no children is a leaf]
  C --> D[Add it only when it came from the left]
  D --> E[Otherwise add nothing and keep walking]
```

</details>
