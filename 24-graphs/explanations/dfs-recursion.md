# The recursion read closely

## The call stack is the frontier

A recursive walk is a method that calls itself once per unmarked neighbour. The vertex being walked is the frame at the top of the call stack, and the vertices waiting to be finished are the frames below it.

Backing up is returning from a call: the frame at the top is done and the frame below it takes its next neighbour. That is the whole of depth-first search, and the stack of the machine is doing the bookkeeping.

## The mark on the way in

The mark is set at the moment a vertex is entered, before its neighbours are read. Set it on the way out instead and a cycle sends the walk round again until the stack overflows.

The mark is also what turns the walk from a tree walk into a graph walk: on a tree the parent is the only neighbour already entered, and on a graph there may be many.

## The preorder and the postorder

Reading a vertex when it is entered gives the preorder, which is the order the walk reached things. Reading it after its neighbours have been finished gives the postorder, which is the order the walk left things.

The postorder is the one that answers what is below a vertex: everything under it in the walk has already been read by the time it is read itself.

## The limit

The depth of the recursion is the length of the longest path the walk follows, so a graph with a long chain and a small stack is a real failure mode. The iterative form of the next page removes that limit at the price of writing the stack out.

![Diagram: the call stack as the frontier](../diagrams/dfs-recursion.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Enter and mark] --> B[Take the first unmarked neighbour]
    B --> C[Call the walk again]
    C --> D[Return when nothing is left]
    D --> E[Add to the postorder]
    E --> F[Back up one frame]
```

</details>

## Where to read next

- [The row itself](../notes/05-depth-first-search.md).
- [The stack read closely](dfs-stack.md).
- [The recursion guide](../../patterns/recursive-dfs.md).
- [Chapter 24](../README.md).
