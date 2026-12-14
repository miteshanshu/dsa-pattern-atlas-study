[Trees](../README.md) | [Repository root](../../README.md)

# 226. Invert Binary Tree

## The statement

Given the root of a binary tree, invert the tree and return its root. Inverting means that the left and right child of every node exchange places.

## Hints

1. Only references change. No value moves and no node is created.
2. The two children of a node can be swapped before or after their own subtrees are inverted, because the swaps do not depend on each other.
3. A node with no children, and the empty tree, are already inverted.

## The solution

```java
public final class Q226 {

    private Q226() {
    }

    /** The same tree with the left and right child of every node exchanged. */
    public static BinNode invertTree(BinNode root) {
        if (root == null) {
            return null;
        }
        BinNode left = invertTree(root.left);
        BinNode right = invertTree(root.right);
        root.left = right;
        root.right = left;
        return root;
    }
}
```

## Why it is right

Every node is visited once, and each visit inverts its two subtrees and then exchanges the references it holds. Because the two subtrees are inverted independently, the result is the mirror image of the whole tree: a node that was the left child is now the right child at every depth. The empty tree returns itself, so the recursion has a base that needs no special case beyond the null check.

## Cost

One visit per node and one reference exchange per visit, so the cost is linear in the number of nodes and the recursion goes as deep as the tree is tall. On a chain the recursion is as long as the chain, which is the case to watch in a language without a large stack.

## Edges

- `[4, 2, 7, 1, 3, 6, 9]` answers `[4, 7, 2, 9, 6, 3, 1]`, which is the mirror of the whole tree.
- `[2, 1, 3]` answers `[2, 3, 1]`.
- The empty tree answers the empty tree.
- A single node answers itself, and a chain that leans left answers a chain that leans right.

![Diagram: swap the two references](../diagrams/rp-solution-226.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Invert the left child] --> B[Invert the right child]
  B --> C[Swap the two references]
  C --> D[Return this node]
```

</details>
