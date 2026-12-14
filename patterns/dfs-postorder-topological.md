[Patterns](../README.md) | [Repository root](../README.md)

# Depth-first postorder topological order

## Central idea and why it works

A depth-first walk can finish a vertex only after every vertex it points at has finished, because each of those is finished inside its call. So in finishing order an edge always runs from a later entry to an earlier one. Reverse the list and every edge runs forward, which is exactly a topological order.

The walk needs three states rather than a parent, for the same reason the cycle row did: an edge back to a vertex still on the current path closes a loop and there is no order, while an edge to a finished vertex is a diamond and is fine.

The rules:

- Write the vertex on exit, not on entry, so the list is a finishing order.
- Reverse once at the end rather than inserting at the front, which is the same list for one pass of cost.
- Keep a state per vertex: unvisited, on the path, finished.
- Return nothing as soon as an edge meets a vertex on the path, because one loop answers the whole graph.
- Start from every unvisited vertex, so a graph in several parts is covered.

## Complexity and when to choose it

Each vertex is entered once and each edge read once, so the time is the vertices plus the edges. The space is one state per vertex plus the stack, which is as deep as the longest path.

Choose it when a walk is already being made, or when recursion is welcome. Choose Kahn's peel when the graph arrives as counts, when the graph may be deep, or when a shortfall is a clearer signal than a back edge.

## Template implementation

The compiled walk, verbatim: the vertex is written only after every vertex it points at has been finished, and that write is what the reversal turns into an order.

```java
        state[vertex] = 2;
        finished[at] = vertex;
        return at + 1;
```

## Where it goes wrong

- Writing the vertex on entry, which produces preorder and not an order.
- Forgetting to reverse, which gives a line with every edge pointing backwards.
- Treating any second visit as a cycle, which rejects every diamond.
- Recursing on a path longer than the stack allows, where the peel would have finished.
- Answering a partial line when a cycle stops the walk, which a caller reads as valid.

![Diagram: the pattern in three steps](diagrams/dfs-postorder-topological.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Enter a vertex"]
 A --> B["Finish what it points at"]
 B --> C["Write it on exit"]
 C --> D["Reverse the list"]
```

</details>
