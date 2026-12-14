[Trees](../README.md) | [Repository root](../../README.md)

# 105. Construct Binary Tree from Preorder and Inorder Traversal

## The statement

Given the preorder and the inorder of a binary tree with unique values, build the tree and return its root.

## Hints

1. The first value of the preorder is the root of the whole tree.
2. The root's position in the inorder tells you how many values belong to the left subtree.
3. Record every value's inorder position in a map before you start, so each split is one lookup.

## The solution

```java
public final class Q105 {

    private static int[] pre;
    private static int[] in;
    private static Map<Integer, Integer> where;

    private Q105() {
    }

    public static BldNode buildTree(int[] preorder, int[] inorder) {
        pre = preorder;
        in = inorder;
        where = new HashMap<>();
        for (int at = 0; at < inorder.length; at++) {
            where.put(inorder[at], at);
        }
        return build(0, preorder.length - 1, 0, inorder.length - 1);
    }

    private static BldNode build(int preStart, int preEnd, int inStart, int inEnd) {
        if (preStart > preEnd || inStart > inEnd) {
            return null;
        }
        int root = pre[preStart];
        int split = where.get(root);
        BldNode node = new BldNode(root);
        int leftSize = split - inStart;
        node.left = build(preStart + 1, preStart + leftSize, inStart, split - 1);
        node.right = build(preStart + leftSize + 1, preEnd, split + 1, inEnd);
        return node;
    }
}
```

## Why it is right

The preorder's first value is the root, because a preorder reads a node before its subtrees. In the inorder that same value separates the left subtree's values from the right subtree's, so the number of values before it is the size of the left subtree. The preorder's next `leftSize` values are exactly that subtree, and the values after them are the right subtree, so the two calls receive the pieces that belong to them. Each call therefore builds the tree for its own piece, and the pieces shrink to nothing at a leaf.

## Cost

One lookup and one node per value, so the time is linear in the values, and the map is linear as well. The recursion holds one path, so its own space is the height.

## Edges

- The first example answers `[3,9,20,null,null,15,7]`.
- The second example, a single value, answers one leaf.
- A preorder of one, two, three against an inorder of three, two, one builds a chain down the left.
- The constraints promise at least one value and unique values, so no empty input and no ambiguous split.

![Diagram: the split at the root](../diagrams/bld-solution-105.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Root from the front] --> B[Its inorder position]
  B --> C[Left piece next]
  C --> D[Right piece after]
  D --> E[One lookup per node]
```

</details>
