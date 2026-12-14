# Depth-First Search

## What the row asks

The previous row walked a graph level by level. This row walks the same graph the other way: from a chosen vertex it follows one edge as far as it can, and only when it cannot go further does it back up and try the next edge.

The frontier decides the order. A queue gives breadth first, a stack gives depth first, and the graph and the mark are the same in both.

## One edge at a time

The walk enters the source, marks it, and then takes the first neighbour that is unmarked and enters that one. It keeps going from there, so the walk is a single path growing until it runs out of unmarked neighbours.

Running out is the moment the walk backs up: it returns to the vertex it came from and takes that vertex's next unmarked neighbour. A vertex is finished when every one of its neighbours has been entered, and it is added to the postorder at that moment.

## The recursion and the stack

The recursive form is the walk written as a method that calls itself, and the call stack is the frontier: the vertex being walked is the frame at the top, and backing up is returning.

The iterative form keeps that frontier in a stack of its own. The order matches the recursion when the neighbours are pushed so that the first one in the row is the first one popped, and the mark is still set when a vertex is pushed rather than when it is popped.

## The two orders

Entering order is preorder: the vertex is read before its neighbours. Leaving order is postorder: the vertex is read after all of its neighbours, so a leaf comes first and the source comes last.

The difference is what each answers. Preorder answers which vertices the walk reached and in what order; postorder answers what is below a vertex, which is why the tree rows of this book use it for sizes, heights and dependency orders.

## Where the two forms differ

The recursive form is shorter and follows the idea exactly, but its depth is the longest path, so a deep graph can exhaust the call stack. The iterative form has no such limit and makes the frontier visible, at the price of pushing the neighbours in the reverse order to keep the same reading.

## The two problems

797 holds a directed acyclic graph as lists and asks for every path from the first vertex to the last. The walk keeps one path, records it at the end, and takes the last vertex back off on the way out, which is what lets one vertex appear on several paths.

802 asks which vertices have every path end at a vertex with no outgoing edge. The walk writes a verdict per vertex and treats a vertex met again while it is still being walked as unsafe, which is how a cycle is found without a separate search.

![Diagram: the walk, the backing up and the two orders](../diagrams/05-depth-first-search.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Enter the source] --> B{Unmarked neighbour?}
    B -->|yes| C[Enter that neighbour]
    C --> B
    B -->|no| D[Leave this vertex]
    D --> E{Back at the source?}
    E -->|no| B
    E -->|yes| F[Walk finished]
    D --> G[Postorder adds it]
```

</details>

## Where to read next

- [The recursion read closely](../explanations/dfs-recursion.md) for the call stack as the frontier.
- [The stack read closely](../explanations/dfs-stack.md) for the iterative form and the push order.
- [What the walk costs](../explanations/dfs-costs.md) for the linear cost and the depth.
- [Depth first against breadth first](../comparisons/dfs-versus-bfs-and-backtracking.md) for when each is the right walk.
- [The walk ledger](../worked-examples/dfs-ledger.md) for this row's numbers and the practice output.
- [The practice route](../problem-sets/dfs-practice.md) for the two problems.
- [The recursion guide](../../patterns/recursive-dfs.md) and [the stack guide](../../patterns/iterative-depth-first-search.md) for the two forms as templates.
- [Chapter 24](../README.md).
