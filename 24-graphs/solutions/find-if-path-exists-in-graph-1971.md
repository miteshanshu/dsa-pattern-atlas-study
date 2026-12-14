# 1971. Find if Path Exists in Graph

## The statement

A vertex count, a list of undirected pairs, and two vertices. Say whether a path joins the two.

The official examples answer true for a triangle of three vertices asking about two, and false for six vertices in two separate triangles asking from nought to five. The statement's own case is a single vertex with no edges asking about itself, which is true.

## Hints

The pairs are the graph, so the first step is to turn them into rows.

A walk from the source visits every vertex it can reach, and the answer is whether the destination is one of them.

Each vertex is visited once, so the walk costs the entries of its component rather than the whole graph.

## The solution

The lists are built from the pairs first, and then the walk reads them.

```java
AdjacencyList graph = new AdjacencyList(n);
for (int[] edge : edges) {
    require(edge);
    graph.addUndirectedEdge(edge[0], edge[1]);
}
```

Each pair adds one entry to each of its two rows, because the graph is undirected and a path can be walked either way.

The walk keeps a mark per vertex and a frontier of the vertices still to read.

```java
Deque<Integer> frontier = new ArrayDeque<>();
seen[source] = true;
frontier.push(source);
```

The destination is tested when a vertex comes off the frontier, and the rows of that vertex are then read one entry at a time.

```java
for (int next : graph.neighbours(vertex)) {
    if (!seen[next]) {
        seen[next] = true;
        frontier.push(next);
    }
}
```

The mark is set when a vertex enters the frontier rather than when it leaves, so a vertex cannot enter twice and the walk cannot loop.

## What it costs

Building the lists costs one pass over the pairs. The walk costs one read of each row of the component it reaches, so the whole answer is linear in the input, and the space is the entries plus one mark per vertex.

![Diagram: from pairs to lists to a walk](../diagrams/adjlist-solution-1971.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Pairs] --> B[Lists]
    B --> C[Push the source]
    C --> D[Pop a vertex]
    D --> E{Is it the target?}
    E -->|yes| F[True]
    E -->|no| G[Push unseen neighbours]
    G --> D
    D --> H[Frontier empty: false]
```

</details>

## Where to read next

- [The practice route](../problem-sets/adjlist-practice.md)
- [133. Clone Graph](clone-graph-133.md)
- [What the list costs](../explanations/adjlist-costs.md)
- [The row itself](../notes/03-adjacency-list.md)
