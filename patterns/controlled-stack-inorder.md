[Patterns](../README.md) | [Repository root](../README.md)

# Controlled Stack-Based Inorder

## Central idea and why it works

The walk in order is a loop over a stack that holds the pending left edge. The loop can be cut into a constructor, a `hasNext` and a `next`, which turns the walk into an iterator without changing the order it produces or the space it uses.

The invariant is the whole design: the top of the stack is the smallest value not yet emitted. Pushing a left edge puts that subtree's smallest value on top, popping removes it, and pushing the left edge of the popped node's right subtree restores the invariant for the next value.

The rules:

- Push the left edge of the root in the constructor, so the first value is ready before the first call.
- Pop the top in `next` and emit its value.
- Push the left edge of the popped node's right subtree before returning.
- Answer `hasNext` from the stack's emptiness, not from a count.
- Refuse a `next` when the stack is empty, rather than returning a placeholder.

## Complexity and when to choose it

Over the whole walk the iterator costs one push and one pop per node, so the average of one call is constant. The space is the height of the tree, because the stack holds one node per level of the pending left edge.

Choose it when the caller needs the values one at a time, when the tree is too large to read whole, or when the walk has to be interleaved with other work. Choose the eager list when the order is needed more than once or its size has to be known up front. Choose the recursive walk when the whole order is consumed in one pass and clarity matters more than pausing.

## Template implementation

The push that keeps the invariant:

```java
    private void pushLeft(BstNode node) {
        while (node != null) {
            stack.push(node);
            node = node.left;
        }
    }
```

The call that emits a value and prepares the next:

```java
        BstNode node = stack.pop();
        pushLeft(node.right);
        return node.value;
```

## Where it goes wrong

- Pushing the popped node's left edge instead of its right subtree's, which walks backwards.
- Pushing the right child alone, which skips the values below it.
- Reading the tree into a list inside the constructor when the caller asked for the height in space.
- Letting the tree change between two values, which leaves the stack describing a tree that no longer exists.
- Returning a placeholder when the stack is empty, which the caller cannot tell from a real value.

The rules are taken apart on [the fourteenth lesson](../19-binary-search-trees-bst/notes/14-bst-iterator.md), and [the stack](../19-binary-search-trees-bst/explanations/it-stack.md) shows the contents after every value.

![Diagram: the controlled stack](../patterns/diagrams/controlled-stack-inorder.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Push the left edge] --> B[The top is the next value]
  B --> C[Pop and emit]
  C --> D[Push the right subtree's left edge]
  D --> E[The stack is the height]
```

</details>
