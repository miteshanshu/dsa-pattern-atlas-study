[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 889. Construct Binary Tree from Preorder and Postorder Traversal

## The statement

Given the preorder and the postorder of the same binary tree with distinct values, rebuild the tree. Any tree whose two orders match is accepted.

## Hints

1. The first value of the preorder is the root, and the last value of the postorder is the same root.
2. The value after the root in the preorder is the root of the left subtree; its position in the postorder says how many values that subtree holds.
3. That count cuts the postorder, and the right subtree takes what is left of it.

## The solution

```java
/** LeetCode 889. Construct Binary Tree from Preorder and Postorder Traversal. */
public final class Q889 {

    private static int index;
    private static final Map<Integer, Integer> POSITIONS = new HashMap<>();

    private Q889() {
    }

    /**
     * Builds the tree from the two orders, where the first value of the preorder is the root and
     * the value after it starts the left subtree.
     *
     * <p>With no inorder there is no count to cut at, so the left subtree's size comes from the
     * postorder instead: the value after the root in the preorder is the root of the left subtree,
     * and its position in the postorder says how many values that subtree holds.</p>
     */
    public static BstNode constructFromPrePost(int[] preorder, int[] postorder) {
        index = 0;
        POSITIONS.clear();
        for (int i = 0; i < postorder.length; i++) {
            POSITIONS.put(postorder[i], i);
        }
        return build(preorder, postorder, 0, postorder.length - 1);
    }

    private static BstNode build(int[] preorder, int[] postorder, int low, int high) {
        if (low > high || index == preorder.length) {
            return null;
        }
        BstNode node = new BstNode(preorder[index]);
        index++;
        if (low == high) {
            return node;
        }
        int middle = POSITIONS.get(preorder[index]);
        node.left = build(preorder, postorder, low, middle);
        node.right = build(preorder, postorder, middle + 1, high - 1);
        return node;
    }
}
```

## What it costs

One pass over each order and one map lookup per node, so the time is the number of values and the space is the map plus the height of the recursion.

## On the official examples

- The orders 1, 2, 4, 5, 3, 6, 7 and 4, 5, 2, 6, 7, 3, 1 rebuild a tree of height three whose two orders are exactly the ones given.
- A single value in both orders rebuilds one node.

## Why two orders are not always enough

Without the inorder the two orders can describe more than one tree when a node has a single child, because the child's side is not written down. The statement accepts any tree whose orders match, and the rebuild takes the left side first, which is one of the accepted answers.

![Diagram: the two-order reading](../diagrams/rb-solution-889.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The first preorder value is the root] --> B[The next value starts the left subtree]
  B --> C[Its postorder position counts that subtree]
  C --> D[Cut the postorder there]
  D --> E[Recurse on the two sides]
```

</details>

## Where to read next

- [The guide behind the rebuild](../../patterns/inorder-balanced-reconstruction.md)
- [The balance reading next door](balance-a-binary-search-tree-1382.md)
- [The row that teaches the rebuild](../notes/18-balance-bst.md)
