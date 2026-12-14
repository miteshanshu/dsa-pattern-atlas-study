[Trees](../README.md) | [Repository root](../../README.md)

# 94. Binary Tree Inorder Traversal

## The statement

Given the root of a binary tree, return the inorder traversal of its nodes' values, which is the left subtree, then the node, then the right subtree.

## Hints

1. The order is decided by where the value is recorded: between the two calls means inorder.
2. The leftmost node is the first value, so the walk has to go as far left as it can before recording anything.
3. The stack form and the threaded form both answer the same list, and writing two of them is the cheapest check.

## The solution

```java
public final class Q94 {

    private Q94() {
    }

    /** The values of the tree in inorder. */
    public static List<Integer> inorderTraversal(InNode root) {
        List<Integer> order = new ArrayList<>();
        collect(root, order);
        return order;
    }

    private static void collect(InNode node, List<Integer> order) {
        if (node == null) {
            return;
        }
        collect(node.left, order);
        order.add(node.value);
        collect(node.right, order);
    }
}
```

## Why it is right

Each node is recorded after its left subtree and before its right subtree, which is the definition of inorder. The null check is the base case, and because the recording sits between the two calls, the order comes out with every left subtree before its node and every node before its right subtree.

## Cost

One visit per node, so the cost is linear. The recursion is as deep as the tree is tall, so a chain of n nodes needs n frames; the stack form needs an array of the same size, and the threaded form needs two references.

## Edges

- `[1, null, 2, 3]` answers `[1, 3, 2]`, because three is the left child of two.
- `[1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9]` answers `[4, 2, 6, 5, 7, 1, 3, 9, 8]`.
- The empty tree answers an empty list, and a single node answers itself.
- A tree whose only child is on the right answers the root before that child.

![Diagram: left, node, right](../diagrams/in-solution-94.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk the left child] --> B[Record the node]
  B --> C[Walk the right child]
  C --> D[Return the list]
```

</details>
