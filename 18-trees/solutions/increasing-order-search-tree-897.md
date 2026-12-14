[Trees](../README.md) | [Repository root](../../README.md)

# 897. Increasing Order Search Tree

## The statement

Given a binary search tree, rearrange it so that the smallest value becomes the root, every node has no left child, and every node's right child is the next value in increasing order.

## Hints

1. The increasing order of a search tree is its inorder, so the chain is the inorder written as a list of right references.
2. Keep two references, the head of the chain and the last node added.
3. At each node met in inorder, clear its left child and attach it after the last node.

## The solution

```java
public final class Q897 {

    private static FlatNode head;
    private static FlatNode tail;

    private Q897() {
    }

    public static FlatNode increasingBST(FlatNode root) {
        head = null;
        tail = null;
        append(root);
        return head;
    }

    private static void append(FlatNode node) {
        if (node == null) {
            return;
        }
        append(node.left);
        node.left = null;
        if (head == null) {
            head = node;
        } else {
            tail.right = node;
        }
        tail = node;
        append(node.right);
    }
}
```

## Why it is right

The inorder of a search tree visits every value in increasing order, so appending the nodes in that order builds a chain in increasing order. Clearing each node's left child before appending it is what makes the result a chain rather than a tree. The first node appended is the smallest value, so it becomes the head, and the last node appended keeps a right reference that is cleared by the recursion ending.

## Cost

One visit per node, so the time is linear, and the recursion holds one path, so the extra space is the height. The chain is made of the original nodes, so nothing is copied.

## Edges

- The first example answers the chain one to nine.
- The second example answers the chain one, five, seven.
- A single node answers itself, with no left child.
- The constraints promise at least one node, so the empty case is not required.

![Diagram: the inorder append](../diagrams/flat-solution-897.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk in inorder] --> B[Clear the left child]
  B --> C[Attach after the tail]
  C --> D[The first value is the head]
```

</details>
