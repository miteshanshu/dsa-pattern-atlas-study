[Trees](../README.md) | [Repository root](../../README.md)

# 106. Construct Binary Tree from Inorder and Postorder Traversal

## The statement

Given the inorder and the postorder of a binary tree with unique values, build the tree and return its root.

## Hints

1. The last value of the postorder is the root of the whole tree.
2. The root's position in the inorder still gives the two subtree sizes.
3. The right subtree's values sit immediately before the root in the postorder, so build the right side first.

## The solution

```java
public final class Q106 {

    private static int[] in;
    private static int[] post;
    private static Map<Integer, Integer> where;

    private Q106() {
    }

    public static BldNode buildTree(int[] inorder, int[] postorder) {
        in = inorder;
        post = postorder;
        where = new HashMap<>();
        for (int at = 0; at < inorder.length; at++) {
            where.put(inorder[at], at);
        }
        return build(0, inorder.length - 1, postorder.length - 1);
    }

    private static BldNode build(int inStart, int inEnd, int postEnd) {
        if (inStart > inEnd || postEnd < 0) {
            return null;
        }
        int root = post[postEnd];
        int split = where.get(root);
        BldNode node = new BldNode(root);
        int rightSize = inEnd - split;
        node.right = build(split + 1, inEnd, postEnd - 1);
        node.left = build(inStart, split - 1, postEnd - rightSize - 1);
        return node;
    }
}
```

## Why it is right

A postorder reads both subtrees before the node, so its last value is the root. The inorder places that value between the two subtrees, which gives both sizes. In the postorder the right subtree occupies the values immediately before the root, so the right call takes the piece that ends one step back, and the left call takes the piece before it. Every call receives the pieces that belong to it, and a leaf is a call whose two pieces are empty.

## Cost

One lookup and one node per value, so the time is linear, and the map is linear. The recursion holds one path, so its own space is the height, and a chain of values makes that path as long as the values.

## Edges

- The first example answers `[3,9,20,null,null,15,7]`.
- The second example, a single value, answers one leaf.
- An inorder of one, two, three against a postorder of three, two, one builds a chain down the right.
- The constraints promise at least one value and unique values, so no empty input and no ambiguous split.

![Diagram: the root at the back](../diagrams/bld-solution-106.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Root from the back] --> B[Right piece touches it]
  B --> C[Build the right first]
  C --> D[Then the left]
  D --> E[One lookup per node]
```

</details>
