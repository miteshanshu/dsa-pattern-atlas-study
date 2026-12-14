[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The stack that holds the pending left edge

## What the stack means

At any moment the stack holds the nodes whose own value has not been emitted, ordered so that the top is the next value. That set is always a left edge: the deepest node whose value is still pending, its parent, and so on up to a node that is the right child of something already emitted. The stack is therefore one node per level, and its size is the length of that edge.

The invariant is what makes the iterator work: the top of the stack is the smallest value not yet emitted. Pushing a left edge puts the smallest of that subtree on top, and popping removes it, so the next top is the next value of the order.

## The counts on the lesson tree

| Moment | The stack, bottom first | Size |
| --- | --- | --- |
| after construction | 50, 30, 20 | 3 |
| after the first value | 50, 30 | 2 |
| after the second value | 50, 40 | 2 |
| after the third value | 50 | 1 |
| after the fourth value | 70, 60 | 2 |
| after the sixth value | 80 | 1 |
| after the seventh value | empty | 0 |

The fourth step is the interesting one: emitting fifty pushes the left edge of its right subtree, which is seventy and sixty, so the stack grows from one to two before the next value is handed out.

## Why the space is the height

Every node on the stack is an ancestor of the next value, and a tree has as many ancestors as its depth. The stack can therefore never be taller than the tree, and on a balanced tree it is the logarithm of the size. On a chain it is one, because a chain has one left edge at a time.

That is the whole argument for the iterator over the eager form: the eager form's list is the size of the tree, and the iterator's stack is its height.

## The mistakes the invariant catches

A `next` that pushes the left edge of the popped node instead of its right subtree walks backwards. A `next` that pushes the right child only, without its left edge, skips every value below it. A `hasNext` that reports the stack's size rather than emptiness is the same answer said twice, and a `next` that returns the popped value before pushing the next edge hands out the right values in the wrong order only when the caller mixes `next` and `hasNext` calls, which is the case a test must cover.

![Diagram: the pending left edge](../diagrams/it-stack.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The stack holds one left edge] --> B[The top is the next value]
  B --> C[Popping moves to the next edge]
  C --> D[Its size is the height]
```

</details>

## Where to read next

[The two forms](it-lazy.md) compares the iterator with the eager list, and [the ledger](../worked-examples/it-ledger.md) records every count on this page.
