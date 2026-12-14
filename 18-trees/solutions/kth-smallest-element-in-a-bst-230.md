[Trees](../README.md) | [Repository root](../../README.md)

# 230. Kth Smallest Element in a BST

## The statement

Given a search tree and a number k, return the k-th smallest value, counting from one.

## Hints

1. The inorder of a search tree is sorted, so the k-th value read is the answer.
2. Count the values as they are read and return as soon as the count reaches k.
3. The same walk with threads needs no stack and can stop the moment it finds the answer.

## The solution

```java
public final class Q230 {

    private Q230() {
    }

    public static int kthSmallest(MorNode root, int k) {
        MorNode current = root;
        int seen = 0;
        while (current != null) {
            if (current.left == null) {
                seen++;
                if (seen == k) {
                    return current.value;
                }
                current = current.right;
            } else {
                MorNode last = current.left;
                while (last.right != null && last.right != current) {
                    last = last.right;
                }
                if (last.right == null) {
                    last.right = current;
                    current = current.left;
                } else {
                    last.right = null;
                    seen++;
                    if (seen == k) {
                        return current.value;
                    }
                    current = current.right;
                }
            }
        }
        return -1;
    }
}
```

## Why it is right

A search tree's inorder is its values in increasing order, so the value read at position k is the k-th smallest. The walk reads each node exactly once, at the moment its left subtree is finished, which is why the counter matches the position in the order. Returning at the count of k stops the walk before the rest of the tree is read, which is the advantage over reading the whole order into a list.

## Cost

At most one pass over the nodes, so the time is linear in the worst case and much less when k is small. The threads keep the extra space constant.

## Edges

- The first example answers one, the smallest value.
- The second example answers three.
- A single node answers its own value whatever k is, since k must be one.
- k is promised to be no larger than the number of nodes.

![Diagram: the count to k](../diagrams/mor-solution-230.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read in order] --> B[Count each value]
  B --> C[Return at k]
  C --> D[The walk stops early]
```

</details>
