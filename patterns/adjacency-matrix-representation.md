# Adjacency matrix representation

[Lesson](../24-graphs/notes/02-adjacency-matrix.md) · [Repository](../README.md)

![Diagram: adjacency matrix representation](diagrams/adjacency-matrix-representation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
A["Clue: many pair questions over one graph"] --> B["Table of n rows and n columns"]
B --> C["Cell a,b: is there an edge a to b"]
C --> D{"Undirected?"}
D -->|"yes"| E["Fill both cells, table symmetric"]
D -->|"no"| F["Fill one cell"]
B --> G["Lookup costs one cell"]
B --> H["Walk costs one row"]
B --> I["Space costs n squared"]
```

</details>

## Recognition and preconditions

Use this when the graph is small or dense, when the same graph is asked many pair questions, or when the answer for every pair is wanted at once. The precondition is that the vertices can be numbered from zero to n minus one, because the table is indexed by number rather than by label, and that the graph fits in memory as n squared cells.

## Template implementation

The compiled [AdjacencyMatrix](../24-graphs/src/main/java/atlas/graphs/AdjacencyMatrix.java) is the template. addEdge fills one cell for a directed edge, addUndirectedEdge fills two, hasEdge reads one cell, neighbours reads a whole row, and the vertex check refuses a number outside the table.

```java
    public void addEdge(int from, int to) {
        check(from);
        check(to);
        if (!cells[from][to]) {
            cells[from][to] = true;
            edges++;
        }
    }
```

## Why the table works

The cell at row a and column b is the edge from a to b, so the table is the graph written out in full: every ordered pair has a cell whether or not the pair is joined. A directed edge fills one cell and an undirected edge fills two, which is why an undirected table reads the same across its diagonal and a directed one need not. Because the cell is addressed rather than searched, a lookup costs one read at any size, and because a row holds every possible neighbour, walking costs the vertex count.

## Costs and variants

The space is the square of the vertex count and the edge lookup is constant, which is the trade. Replacing the booleans with numbers gives a weighted matrix, where a sentinel stands for no edge and a number for its weight; the same three nested loops then compute all-pairs shortest paths instead of reachability. A table of bits rather than booleans divides the space by eight without changing the idea.

## Failure conditions and alternatives

A table sized for a hundred thousand vertices is ten billion cells, so a sparse graph wants the neighbour list of the next row instead. A graph whose vertices carry names rather than numbers needs a mapping from name to index, and that mapping is part of the representation. Two edges between the same pair cannot be held at all, which is the set property rather than a fault. Walking a row of a sparse graph reads mostly false cells, so a walk-heavy row on a sparse graph is slow here even though the lookup is fast.

## Practice and related patterns

Run the [row's practice pair](../24-graphs/problem-sets/am-practice.md). Compare [three ways to hold a graph](../24-graphs/comparisons/am-forms.md), then read [what the table costs](../24-graphs/explanations/am-costs.md). The next row of the chapter holds the same graph as a list of neighbours.
