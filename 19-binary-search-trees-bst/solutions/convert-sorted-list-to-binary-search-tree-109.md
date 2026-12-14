[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 109. Convert Sorted List to Binary Search Tree

## The statement

Given the head of a singly linked list in increasing order, build a height-balanced search tree and return its root. Any height-balanced tree is accepted.

## Hints

1. A list cannot be indexed, so finding each middle by walking would make the work quadratic.
2. Turn the problem around: the count of values gives the shape, so build the shape first and fill the values afterwards.
3. The recursion visits left, then the node, then right, which is the order the list is in, so one cursor can hand out the values.

## The solution

```java
/** LeetCode 109. Convert Sorted List to Binary Search Tree. */
public final class Q109 {

    private static BstBalanced.Chain cursor;

    private Q109() {
    }

    /**
     * Builds a height-balanced search tree from a linked list in increasing order.
     *
     * <p>A list cannot be indexed, so the shape is built from the count and the values are filled
     * in afterwards: the recursion walks left, then the node, then right, and the cursor over the
     * list hands out the values in exactly that order. That makes one pass over the list.</p>
     */
    public static BstNode sortedListToBST(BstBalanced.Chain head) {
        cursor = head;
        return build(head == null ? 0 : head.size());
    }

    private static BstNode build(int size) {
        if (size == 0) {
            return null;
        }
        BstNode left = build(size / 2);
        BstNode node = new BstNode(cursor.value);
        cursor = cursor.next;
        node.left = left;
        node.right = build(size - size / 2 - 1);
        return node;
    }
}
```

## What it costs

One pass over the list and one node per value, so the time is the length of the list, and the space is the height of the tree for the recursion plus one cursor.

## On the official examples

- The list -10, -3, 0, 5 and 9 builds the tree whose order before is 0, -3, -10, 9 and 5, which is the answer the statement prints.
- An empty list builds nothing.

## Why the order of the visits matters

The cursor only moves forward, so the values have to be handed out in increasing order. The recursion visits the left subtree before the node, which is exactly that order, and that is why the shape can be built from the count alone.

![Diagram: the list reading](../diagrams/bal-solution-109.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Count the list] --> B[Build the left subtree from half the count]
  B --> C[Take the next value from the cursor]
  C --> D[Build the right subtree from the rest]
  D --> E[The cursor never goes back]
```

</details>

## Where to read next

- [The guide behind the split](../../patterns/divide-and-conquer-analysis.md)
- [The array reading next door](convert-sorted-array-to-binary-search-tree-108.md)
- [The row that teaches the build](../notes/17-sorted-array-to-bst.md)
