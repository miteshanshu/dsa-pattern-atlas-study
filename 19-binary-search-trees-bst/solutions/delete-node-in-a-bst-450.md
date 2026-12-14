[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 450. Delete Node in a BST

## The statement

Given the root of a search tree and a key, remove the node that holds the key and return the root of the tree.

## Hints

1. Descend as a search does until the key is found.
2. No left child returns the right subtree, and no right child returns the left one.
3. Two children are replaced by the smallest value of the right subtree, and that value is then removed from the right subtree.

## The solution

```java
public final class Q450 {

    private Q450() {
    }

    public static BstNode deleteNode(BstNode root, int key) {
        if (root == null) {
            return null;
        }
        if (key < root.value) {
            root.left = deleteNode(root.left, key);
        } else if (key > root.value) {
            root.right = deleteNode(root.right, key);
        } else {
            if (root.left == null) {
                return root.right;
            }
            if (root.right == null) {
                return root.left;
            }
            BstNode next = root.right;
            while (next.left != null) {
                next = next.left;
            }
            BstNode lifted = new BstNode(next.value, root.left, root.right);
            lifted.right = deleteNode(lifted.right, next.value);
            return lifted;
        }
        return root;
    }
}
```

## What it costs

One descent to find the key, plus one more descent when the node has two children, so the time is the depth of the tree in the usual case and the space is the depth of the recursion.

## On the official examples

- `[5, 3, 6, 2, 4, null, 7]` with the key three gives `[5, 4, 6, 2, null, null, 7]`, because four is the smallest value on the right of three.
- The same tree with the key zero is unchanged, because zero is not in it.

## What to watch

- Returning null for a missing key, which drops the whole tree.
- Lifting one child of a two-child node, which breaks the order for the other side.
- Forgetting to remove the successor after copying its value, which leaves it in the tree twice.

![Diagram: three becomes four](../diagrams/del-solution-450.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Find the key] --> B[No left child returns the right]
  B --> C[No right child returns the left]
  C --> D[Two children take the successor]
  D --> E[Three becomes four]
```

</details>

## Where to read next

[2196](../solutions/create-binary-tree-from-descriptions-2196.md) builds a tree out of the same links.
