# 684 Redundant Connection

[The row itself](../notes/11-cycle-detection-in-undirected-graph.md) · [The practice pair](../problem-sets/cycle-practice.md) · [Chapter 24](../README.md)

![Diagram: the redundant connection route](../diagrams/cycle-solution-684.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Read an edge"] --> B["Find both roots"]
    B --> C["Already joined?"]
    C --> D["Answer that edge"]
```

</details>

## The problem

A graph that is a tree plus one edge, given as a list of edges over vertices numbered from one. Removing one edge makes it a tree again, and the question asks which edge to remove, choosing the last one in the list when more than one would do.

## The route

The compiled Q684 hands the edges to the disjoint set, which joins the ends of each edge until an edge arrives whose ends are already in one group:

```java
            int left = root(parent, edge[0]);
            int right = root(parent, edge[1]);
            if (left == right) {
```

Reading in order is the whole of the answer. The set reports the first edge it cannot join, and because the list is read in the order the statement gives, that first refusal is the last edge of the cycle in the statement's own order.

## Why the refusal is the answer

An edge whose ends are already joined adds a second path between them, and a second path is a cycle. Removing that edge leaves the graph connected with one fewer edge, which on a graph of n vertices and n edges is a tree.

The set never has to find the cycle itself, and it never has to check whether the graph stays connected, because a tree plus one edge minus that edge is connected by construction.

## The official examples

The first board is a triangle and answers the pair two and three, which is the edge that closes it. The second board is a longer tree with an extra edge and answers the pair one and four.

Both are covered by the practice tests, with two parallel edges that answer the second one, and with a star whose extra edge closes a cycle through two of its arms.

## Costs

Each edge costs two finds and at most one join, so the time is nearly linear in the edges and the space is one number per vertex. The graph is never built as adjacency lists, which is why the set is the shorter answer to a statement that gives edges.

The vertices are numbered from one, so the parent array is one longer than the count of vertices and index zero is unused. That is the only concession the code makes to the statement's numbering.
