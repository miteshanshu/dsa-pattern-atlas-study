# Graph Basics

## What the row asks

A graph is two things: a set of vertices and a set of edges, where each edge joins two vertices. Everything later in this chapter, the searches, the shortest paths, the spanning trees, is built on those two things and on the counts they produce.

This row fixes the vocabulary and the counts. A vertex is a labelled thing, a person, a city, a cell. An edge is a pair of vertices, and the kind of graph decides what that pair means: whether the edge can be walked in one direction only or in both.

## The two parts

The order of a graph is its number of vertices and its size is its number of edges. Both are counts of things that were added, so a vertex added twice is still one vertex, and an edge added twice is still one edge: a graph is a set of each, not a list.

That is why the code refuses to double count. Adding a vertex that is already there changes nothing, and adding an edge that is already there changes nothing either. A graph that counted repeats would answer the degree questions wrongly, and the degree questions are what the practice problems in this row ask.

## What an edge means

An undirected edge joins its two ends and can be walked either way. It counts once towards the degree of each end, and the degree of a vertex is the number of edge ends that touch it.

A directed edge leaves one vertex and enters another. It cannot be walked backwards, so every vertex carries two counts rather than one: the edges leaving it, its out degree, and the edges entering it, its in degree. One directed edge moves both counts at once, one up at each end.

![Diagram: the two parts of a graph, and the two kinds of edge](../diagrams/01-graph-basics.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Graph: vertices and edges] --> B[Vertex: a labelled thing]
    A --> C[Edge: a pair of vertices]
    C --> D{Directed?}
    D -->|no| E[Walked either way]
    D -->|yes| F[Leaves one end, enters the other]
    E --> G[One degree per vertex]
    F --> H[Out degree and in degree]
```

</details>

## The degree counts

Two counts are worth keeping because they hold whatever the graph looks like.

In an undirected graph every edge has two ends, so the degrees of all the vertices add up to twice the number of edges. A self-loop, an edge whose two ends are the same vertex, is the case that makes this true: it touches its vertex twice, so it adds two to that degree.

In a directed graph every edge has exactly one tail and one head, so the out degrees add up to the number of edges and so do the in degrees.

## What the code keeps

`atlas.graphs.Graph` holds three things: the neighbours of each vertex for walking forwards, the in degree and the out degree of each vertex for counting, and the edges themselves for reporting. A repeated edge is refused as a repeat, and a directed graph refuses to answer for a single degree, because the question has no answer in a directed graph.

The two practice problems are the two counts this row teaches. 1791 asks for the centre of a star, which is the one vertex whose undirected degree is the number of vertices minus one. 997 asks for the town judge, which is the one vertex whose in degree is the number of people minus one and whose out degree is zero.

## Where to read next

- [Vertices, edges and the two counts](../explanations/gb-parts.md)
- [What a direction changes](../explanations/gb-directions.md)
- [Four readings of an edge](../comparisons/gb-forms.md)
- [The counts ledger](../worked-examples/gb-ledger.md)
- [The practice route](../problem-sets/gb-practice.md)
- [The guide](../../patterns/graph-vertices-and-edges.md)
