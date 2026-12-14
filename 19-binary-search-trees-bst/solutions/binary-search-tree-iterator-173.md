[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 173. Binary Search Tree Iterator

## The statement

Build an iterator over a search tree that returns the values in increasing order, with `next` returning the next value and `hasNext` saying whether one remains. The average cost of one call has to be constant and the space has to be the height of the tree.

## Hints

1. The walk in order is a loop over a stack that holds the pending left edge, so an iterator is that loop stopped between two values.
2. The constructor pushes the left edge of the root, which puts the smallest value on top.
3. A call to next pops the top and then pushes the left edge of its right subtree, which is the next value of the order.

## The solution

```java
/**
 * 173. Binary Search Tree Iterator.
 *
 * <p>The iterator is the walk in order stopped between two values: a stack holds the pending left
 * edges, so the next value is always on top and the space is the height of the tree.</p>
 */
public final class Q173 {

    private final Deque<BstNode> stack = new ArrayDeque<>();

    /** Prepares the iterator over the tree's values in order. */
    public Q173(BstNode root) {
        pushLeft(root);
    }

    private void pushLeft(BstNode node) {
        while (node != null) {
            stack.push(node);
            node = node.left;
        }
    }

    /** Whether a value remains. */
    public boolean hasNext() {
        return !stack.isEmpty();
    }

    /** The next value of the order. */
    public int next() {
        BstNode node = stack.pop();
        pushLeft(node.right);
        return node.value;
    }
}
```

## What it costs

One push per node over the whole walk and one pop per value, so the average of one call is constant. The space is the height of the tree, because the stack holds one node per level of the pending left edge.

## On the official examples

- The tree of seven values answers 3, then 7, then 9, 15 and 20, and reports that nothing remains.
- The lesson tree answers 20 and then 30, with five values still to come.

## What to watch

- Pushing the popped node's left edge again, which walks backwards.
- Pushing only the right child, which skips every value below it.
- Reporting the stack's size from hasNext, which is the same answer said twice.
- Answering after the values run out, which the judge calls without warning.

## Where to read next

[284](../solutions/peeking-iterator-284.md) adds a value seen before it is consumed.

![Diagram: one stack holds the left edge](../diagrams/it-solution-173.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Push the left edge of the root] --> B[Next pops the top]
  B --> C[Push the left edge of its right subtree]
  C --> D[HasNext is the stack not empty]
```

</details>
