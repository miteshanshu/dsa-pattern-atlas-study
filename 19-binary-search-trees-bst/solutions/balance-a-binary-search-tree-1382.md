[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 1382. Balance a Binary Search Tree

## The statement

Given a search tree, return a height-balanced search tree with the same values. Any balanced answer is accepted.

## Hints

1. Read the tree in order: a search tree gives its values sorted, which is the only thing a balance has to keep.
2. Rebuild from the middle of that order, so the two halves differ by at most one.
3. Carry the range as two indexes rather than copying the halves.

## The solution

```java
/** LeetCode 1382. Balance a Binary Search Tree. */
public final class Q1382 {

    private Q1382() {
    }

    /**
     * Returns a height-balanced tree holding the same values.
     *
     * <p>The order in order is the values in increasing order, so reading the tree once and
     * rebuilding from the middle of the range gives a balanced tree of the smallest possible
     * height.</p>
     */
    public static BstNode balanceBST(BstNode root) {
        List<Integer> order = new ArrayList<>();
        collect(root, order);
        return build(order, 0, order.size() - 1);
    }

    private static void collect(BstNode node, List<Integer> order) {
        if (node == null) {
            return;
        }
        collect(node.left, order);
        order.add(node.value);
        collect(node.right, order);
    }

    private static BstNode build(List<Integer> order, int low, int high) {
        if (low > high) {
            return null;
        }
        int middle = (low + high) >>> 1;
        BstNode node = new BstNode(order.get(middle));
        node.left = build(order, low, middle - 1);
        node.right = build(order, middle + 1, high);
        return node;
    }
}
```

## What it costs

One visit per node to collect the order and one node per value to rebuild it, so the time is the count of nodes and the space is the order plus the height.

## On the official examples

- The chain 1, 2, 3 and 4 becomes a tree of height three whose order in order is 1, 2, 3, 4. The statement prints 2, 1, 3 and 4 and says 3, 1, 4 and 2 is also correct, which is the same point the previous row makes about two middles.
- The tree 2 with children 1 and 3 is already balanced, and the rebuild returns the same shape.

## Why this is the short answer

A rotation reading would keep the nodes and move the links, which costs no extra space and needs a longer argument. The rebuild spends the space and needs one sentence: the order is sorted, and the middle of a sorted range balances.

![Diagram: the balance reading](../diagrams/rb-solution-1382.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk the tree in order] --> B[The values are sorted]
  B --> C[Take the middle of the range]
  C --> D[Recurse on both halves]
  D --> E[Every node is made again]
```

</details>

## Where to read next

- [The guide behind the rebuild](../../patterns/inorder-balanced-reconstruction.md)
- [The two-order reading next door](construct-binary-tree-from-preorder-and-postorder-traversal-889.md)
- [The row that teaches the rebuild](../notes/18-balance-bst.md)
