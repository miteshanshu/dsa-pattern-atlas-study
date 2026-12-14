# The stack read closely

## The same walk, written out

The iterative form keeps its own stack of vertices still to be read. The source is pushed and marked, and each pass pops a vertex, reads it, and pushes its unmarked neighbours.

Nothing else changes: the mark is still set when a vertex is pushed, so a vertex cannot be pushed twice, and the walk still finishes when the stack is empty.

## The push order

A stack takes the newest first, so the neighbour pushed last is the one read next. To make the iterative walk read a row in the same order the recursion does, the neighbours are pushed from the end of the row to the beginning.

Push them in the natural order and the walk is still depth first, but it follows the last neighbour of each row first, so its preorder is a mirror of the recursion's on every vertex with two or more unread neighbours.

## Why the order matters

On a tree the two orders give the same set and different sequences. On a graph with cycles they can give different trees of the walk, which is why a row that states an order has to state which one it means.

The set of vertices reached never changes: both forms reach exactly the vertices the source can reach, because both follow every edge from every vertex they enter.

## When to prefer it

The iterative form is the safe one when the graph can be deep, because the depth is bounded by the array rather than by the call stack. It is also the form to reach for when the walk needs to be paused, resumed, or interleaved with something else, because the frontier is a value rather than a machine state.

![Diagram: the explicit stack and the push order](../diagrams/dfs-stack.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart LR
    A[Push the source] --> B[Pop a vertex]
    B --> C[Read it]
    C --> D[Push unmarked neighbours]
    D --> E[Newest is read next]
    E --> B
```

</details>

## Where to read next

- [The row itself](../notes/05-depth-first-search.md).
- [The recursion read closely](dfs-recursion.md).
- [The stack guide](../../patterns/iterative-depth-first-search.md).
- [Chapter 24](../README.md).
