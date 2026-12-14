# The set that refuses

[The row itself](../notes/11-cycle-detection-in-undirected-graph.md) · [Chapter 24](../README.md)

![Diagram: the set that refuses](../diagrams/cycle-dsu.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Read an edge"] --> B["Find both roots"]
    B --> C["Same root?"]
    C --> D["Yes: a cycle"]
```

</details>

## Groups instead of marks

A disjoint set keeps one group per connected part of the graph. Reading an edge, the set finds the group of each end and joins them when they differ; when they are already the same, a path between the two ends already exists, so this edge makes a second one.

That is the same statement as the walk's, read the other way round. The walk says a visited neighbour that is not the parent closes a cycle; the set says two ends in one group close one. Neither needs the other.

## What the set does not need

It does not need the graph as adjacency lists, because it never looks at a vertex's neighbours. It does not need a mark, because the group number is the mark. It does not need a parent in a queue, because the parent array it does keep is the forest of groups rather than a walk's history.

That is why the set is the shorter code for an edge list, and why the row's practice pair is written in terms of edges rather than vertices.

## The two answers it gives

The first is the edge that closes the cycle, which the set can name because it reads the edges in order and the one that fails is the one the statement asks for. The second is the number of groups left at the end, which is the number of parts the graph has and therefore one more than the connections a network needs.

Both answers come from the same read, which is why the two practice problems share a class in the row's code rather than each having their own walk.

## The cost

Each edge costs two finds, and a find walks up the parent chain, so the work is nearly linear in the edges. The space is one number per vertex, which is the smallest of the row's three forms.

The set can be given the path shortening the chapter's earlier row described, and the row's code keeps the plain find so the technique is visible. On the sizes these statements use, the difference is not measurable, and the plainer version is the one to write under an interviewer's eye.
