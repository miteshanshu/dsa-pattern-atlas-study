[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 105. Construct Binary Tree from Preorder and Inorder Traversal

## The statement

Given the preorder and the inorder of the same binary tree, build the tree and return its root. The values are distinct and each value of one order appears in the other.

## Hints

1. The first value of the preorder is the root, and its position in the inorder says how many values the left subtree holds.
2. That count is what the bound was in the search tree question: the two orders are cut at the same place, so the left subtree takes the next count values of the preorder.
3. Remember each value's position in the inorder in a map, so finding the cut costs nothing per call.

## The solution

```java
/** LeetCode 105. Construct Binary Tree from Preorder and Inorder Traversal. */
public final class Q105 {

    private static int index;
    private static final Map<Integer, Integer> POSITIONS = new HashMap<>();

    private Q105() {
    }

    /**
     * Builds the tree from the two orders.
     *
     * <p>The first value of the preorder is the root, and its position in the inorder says how many
     * values the left subtree holds. That count is what replaces the bound: the two orders are cut
     * at the same place, so the left subtree takes the next count values of the preorder and the
     * right subtree takes the rest.</p>
     */
    public static BstNode buildTree(int[] preorder, int[] inorder) {
        index = 0;
        POSITIONS.clear();
        for (int i = 0; i < inorder.length; i++) {
            POSITIONS.put(inorder[i], i);
        }
        return build(preorder, 0, inorder.length - 1);
    }

    private static BstNode build(int[] preorder, int low, int high) {
        if (low > high || index == preorder.length) {
            return null;
        }
        int value = preorder[index];
        index++;
        BstNode node = new BstNode(value);
        int middle = POSITIONS.get(value);
        node.left = build(preorder, low, middle - 1);
        node.right = build(preorder, middle + 1, high);
        return node;
    }
}
```

## What it costs

One read per value and one map lookup per call, so the time is the number of values and the space is the map plus the height of the recursion.

## On the official examples

- The preorder 3, 9, 20, 15 and 7 with the inorder 9, 3, 15, 20 and 7 builds the tree the statement prints: a root of 3 with a left child of 9 and a right child of 20, whose children are 15 and 7.
- The single value -1 in both orders builds one node.

## Why the count replaces the bound

The search tree question could refuse a value with one number because the ordering rule said which side it belonged to. Without that rule the two orders have to say it instead: the root's position in the inorder is the count of values in its left subtree, and that count cuts both orders at the same place.

![Diagram: the count reading](../diagrams/pre-solution-105.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Remember each position in the inorder] --> B[The first preorder value is the root]
  B --> C[Its inorder position counts the left subtree]
  C --> D[Cut both orders at that count]
  D --> E[Recurse on the two sides]
```

</details>

## Where to read next

- [The guide behind the bound reading](../../patterns/upper-bound-recursion.md)
- [The one-order reading next door](construct-binary-search-tree-from-preorder-traversal-1008.md)
- [The row that teaches the pass](../notes/16-construct-bst-from-preorder.md)
