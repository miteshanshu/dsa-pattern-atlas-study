[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 897. Increasing Order Search Tree

## The statement

Rearrange a binary search tree in order so that the leftmost value becomes the root, every node has no left child, and every node has one right child.

## Hints

1. The order of the new chain is the order of the walk, so the walk decides the sequence of links.
2. Keep the tail of the chain built so far, hang each value on its right, and clear the value's left link before moving on.
3. Read the right child before the link to it is replaced, because the walk still needs it.

## The solution

```java
public final class Q897 {

    private Q897() {
    }

    /**
     * Rewrites the shape so that the order runs down a single right chain.
     *
     * <p>The walk in order is the order the chain must have, so the rewrite is the walk itself:
     * each value is read in order, its left link is cleared and it is hung on the tail of the
     * chain so far. No value moves, and every value ends with no left child and at most one right
     * child.</p>
     */
    public static BstNode increasingBST(BstNode root) {
        BstNode dummy = new BstNode(0);
        relink(root, new BstNode[] {dummy});
        return dummy.right;
    }

    private static void relink(BstNode node, BstNode[] tail) {
        if (node == null) {
            return;
        }
        relink(node.left, tail);
        node.left = null;
        tail[0].right = node;
        tail[0] = node;
        relink(node.right, tail);
    }
}
```

## What it costs

Every node is visited once, and each visit makes one link and clears one, so the time is linear in the size and the space is the height of the walk. No value is copied and no value moves.

## On the official examples

- The thirteen-node tree comes back as a chain from one to nine, because that is its order.
- The tree `[5, 1, 7]` comes back as a chain of one, five and seven.

## What to watch

- Building new nodes when the links can be reused, which costs a node per value for nothing.
- Keeping the left link, which leaves the chain with two children.
- Reading the right child after the link has been replaced, which loses the rest of the tree.

![Diagram: hang each value on the tail](../diagrams/kth-solution-897.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk the tree in order] --> B[Clear the left link]
  B --> C[Hang the value on the tail]
  C --> D[Move the tail to the value]
  D --> E[A chain that keeps the order]
```

</details>

## Where to read next

[653](two-sum-iv-input-is-a-bst-653.md) reads the order without rewriting it.
