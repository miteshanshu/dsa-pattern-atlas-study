[Trees](../README.md) | [Repository root](../../README.md)

# 2236. Root Equals Sum of Children

## The statement

You are given the root of a binary tree that consists of exactly three nodes: the root, its left child and its right child. Return true if the root's value equals the sum of its two children's values, and false otherwise.

## Hints

1. The tree has three nodes, so the whole answer is in the root and its two links. No walk is needed.
2. Read the left child's value and the right child's value, add them, and compare the sum with the root.
3. The statement fixes the shape, so decide what a tree of one node or four nodes should do before you write the comparison.

## The solution

```java
public final class Q2236 {

    private Q2236() {
    }

    /** Whether the root's value is the sum of its two children's values. */
    public static boolean checkTree(TreeNode root) {
        if (root == null) {
            throw new IllegalArgumentException("null root");
        }
        if (root.left == null || root.right == null) {
            throw new IllegalArgumentException("the tree must have three nodes");
        }
        if (root.left.left != null || root.left.right != null
                || root.right.left != null || root.right.right != null) {
            throw new IllegalArgumentException("the tree must have three nodes");
        }
        return root.value == root.left.value + root.right.value;
    }
}
```

## Why it is right

The problem's tree has exactly three nodes, so the only values that can matter are the root's and its two children's. The check refuses a tree that is missing a child or that has a grandchild, because such a tree is not the shape the statement describes, and answering for it would be answering a different question. For a tree of the stated shape, the comparison is the whole problem.

## Cost

One comparison and three reads, so the cost is constant time and constant extra space, whatever the values are.

## Edges

- `[10, 4, 6]` answers true, because ten is four plus six.
- `[5, 3, 1]` answers false, because five is not four.
- A root of zero with two zero children answers true, because zero is zero plus zero.
- A single node and a tree with a grandchild are refused, because the statement fixes the shape.

![Diagram: compare the root with its children](../diagrams/tt-solution-2236.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read the root's value] --> B[Read the left child's value]
  B --> C[Read the right child's value]
  C --> D[Add the two children]
  D --> E[Compare the sum with the root]
```

</details>
