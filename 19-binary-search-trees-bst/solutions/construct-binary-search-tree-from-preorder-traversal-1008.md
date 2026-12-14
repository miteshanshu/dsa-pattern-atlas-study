[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 1008. Construct Binary Search Tree from Preorder Traversal

## The statement

Given the preorder of a search tree, build the tree and return its root. The sequence is guaranteed to come from a search tree, and its values are distinct.

## Hints

1. The first value is the root, and everything after it belongs to its left subtree until a value larger than the root appears.
2. Keep a pointer into the sequence and one upper bound, so a call that meets a value above its bound returns without consuming it.
3. The left call takes the node's own value as its bound and the right call keeps the bound it was given.

## The solution

```java
/** LeetCode 1008. Construct Binary Search Tree from Preorder Traversal. */
public final class Q1008 {

    private static int index;

    private Q1008() {
    }

    /**
     * Builds the tree the preorder names.
     *
     * <p>The sequence is read once with a pointer, and the bound decides where a subtree ends:
     * a value above the bound cannot belong to it, so the call returns without moving the pointer
     * and the caller's right subtree picks the value up.</p>
     */
    public static BstNode bstFromPreorder(int[] preorder) {
        index = 0;
        return build(preorder, Integer.MAX_VALUE);
    }

    private static BstNode build(int[] preorder, int bound) {
        if (index == preorder.length || preorder[index] > bound) {
            return null;
        }
        BstNode node = new BstNode(preorder[index]);
        index++;
        node.left = build(preorder, node.value);
        node.right = build(preorder, bound);
        return node;
    }
}
```

## What it costs

One read per value and one comparison per value, so the time is the length of the sequence, and the space is the height of the tree for the recursion.

## On the official examples

- The sequence 8, 5, 1, 7, 10 and 12 builds the tree whose order in order is 1, 5, 7, 8, 10 and 12, which is the answer the statement prints.
- The sequence 1 and 3 builds a root of 1 with a single right child of 3.

## Why the bound is the whole rule

The pointer has already passed every value below the current node, so no value can arrive that is too small. The bound is the only end that can still refuse a value, and it is what makes one pass enough.

![Diagram: the bound reading](../diagrams/pre-solution-1008.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Take the next value] --> B{Above the bound}
  B -->|yes| C[Return without consuming it]
  B -->|no| D[Make it a node and move the pointer]
  D --> E[Left call takes its value]
  E --> F[Right call keeps the bound]
```

</details>

## Where to read next

- [The guide behind this reading](../../patterns/upper-bound-recursion.md)
- [The two-order reading next door](construct-binary-tree-from-preorder-and-inorder-traversal-105.md)
- [The row that teaches the pass](../notes/16-construct-bst-from-preorder.md)
