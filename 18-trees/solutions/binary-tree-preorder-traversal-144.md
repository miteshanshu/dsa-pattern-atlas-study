[Trees](../README.md) | [Repository root](../../README.md)

# 144. Binary Tree Preorder Traversal

## The statement

Given the root of a binary tree, return the preorder traversal of its nodes' values, which is the node first, then its left subtree, then its right subtree.

## Hints

1. The order is decided by where the value is recorded: before the two calls means preorder.
2. An empty child is not a node, so it adds nothing to the list.
3. If you write the stack form, push the right child before the left one.

## The solution

```java
public final class Q144 {

    private Q144() {
    }

    /** The values of the tree in preorder. */
    public static List<Integer> preorderTraversal(PreNode root) {
        List<Integer> order = new ArrayList<>();
        collect(root, order);
        return order;
    }

    private static void collect(PreNode node, List<Integer> order) {
        if (node == null) {
            return;
        }
        order.add(node.value);
        collect(node.left, order);
        collect(node.right, order);
    }
}
```

## Why it is right

Each node is recorded once, at the moment the walk reaches it, and then its two subtrees are walked in order. That is the definition of preorder, so the list is the traversal by construction. The null check is the base case, and it is the only one the walk needs.

## Cost

One visit per node, so the cost is linear in the number of nodes. The recursion is as deep as the tree is tall, so a chain needs a stack as long as the chain; the stack form trades that for an array of the same size.

## Edges

- `[1, null, 2, 3]` answers `[1, 2, 3]`, because two is the right child and three is its left child.
- `[1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9]` answers `[1, 2, 4, 5, 6, 7, 3, 8, 9]`.
- The empty tree answers an empty list, and a single node answers itself.
- A tree whose only children lean right still reads node then right.

![Diagram: record, left, right](../diagrams/po-solution-144.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Record the node] --> B[Walk the left child]
  B --> C[Walk the right child]
  C --> D[Return the list]
```

</details>
