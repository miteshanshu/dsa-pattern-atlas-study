[Patterns](../README.md) | [Repository root](../README.md)

# Inorder + Balanced Reconstruction

![Diagram: the order read and the tree rebuilt](diagrams/inorder-balanced-reconstruction.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read the tree in order] --> B[The values come out sorted]
  B --> C[Take the middle of the range as the node]
  C --> D[Recurse on the two halves]
  D --> E[The height is the smallest the count allows]
```

</details>

## Central idea and why it works

A search tree holds two things: the values in order, and the shape that arranges them. A shape can be wrong and the values still right, which is exactly the situation a balance question describes, so the reading separates them.

- The order in order of a search tree is its values in increasing order, so one walk collects everything that has to be kept.
- A sorted sequence builds a height-balanced tree by taking the middle of each range as the node, because the middle has as many values below it as above.
- So the rebuild is the balance: no rotations, no measuring, and the height that comes out is the smallest the count allows.

The old shape is discarded. That is the trade the reading makes: the whole order in space, in exchange for a shorter argument and a simpler proof.

## Complexity and when to choose it

The walk costs one visit per node, the rebuild one node per value, so the time is linear in the count. The space is the collected order plus the height of the recursion.

Choose it when the whole tree may be replaced and the values are what matters: a balance question, a rebuild after a sequence of insertions, or a shape that has to be flattened into its order and built again.

It is the wrong tool when the tree must be kept in place, since it allocates every node again, and when the tree is too large to copy. In those cases the rotation reading is the one to reach for, which keeps the nodes and changes only the links on the path.

## Template implementation

```java
    /** Reads the tree in order and rebuilds it balanced, resetting the counts of the last build. */
    public BstNode rebalance() {
        order.clear();
        calls = 0;
        nodes = 0;
        collect(root);
        int[] values = new int[order.size()];
        for (int i = 0; i < values.length; i++) {
            values[i] = order.get(i);
        }
        return build(values, 0, values.length - 1);
    }
```

## Where it goes wrong

- Rebuilding from the order but inserting the values one by one, which rebuilds the same bad shape when the order is sorted.
- Taking the first value of each range as the node, which builds a chain and calls it a rebuild.
- Copying the two halves of the range instead of passing two indexes, which makes the rebuild quadratic.
- Forgetting that the values are sorted, and searching the order for the middle, which costs a search the order never needed.
- Claiming the rebuild keeps the nodes, when it allocates every one of them again.

The two practice readings of this row show both sides: [Balance a Binary Search Tree](../19-binary-search-trees-bst/solutions/balance-a-binary-search-tree-1382.md) uses the order of a search tree, and [Construct Binary Tree from Preorder and Postorder Traversal](../19-binary-search-trees-bst/solutions/construct-binary-tree-from-preorder-and-postorder-traversal-889.md) rebuilds from two orders that are not sorted at all.
