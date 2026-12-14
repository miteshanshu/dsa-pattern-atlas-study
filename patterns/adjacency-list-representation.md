# Adjacency list representation

[Lesson](../24-graphs/notes/03-adjacency-list.md) · [Repository](../README.md)

![Diagram: adjacency list representation](diagrams/adjacency-list-representation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
A["Clue: the graph is walked, and mostly unjoined"] --> B["One list per vertex"]
B --> C["Entry per neighbour, in the order added"]
C --> D{"Undirected?"}
D -->|"yes"| E["Two entries, one each way"]
D -->|"no"| F["One entry at the tail"]
B --> G["Walk costs the degree"]
B --> H["Lookup scans one row"]
B --> I["Space costs the entries"]
```

</details>

## Recognition and preconditions

Use this when the graph is mostly unjoined, when the work is walking the neighbours of a vertex, or when the graph is copied as a structure. The precondition is that the vertices can be numbered from zero to n minus one, because a row is found by number, and that the neighbours of a vertex are read as a collection rather than searched one pair at a time.

The tell in a problem statement is a graph given as pairs or as lists with no promise about density, and a question that asks about what is reachable from a vertex rather than whether one particular pair is joined.

## Template implementation

The compiled [AdjacencyList](../24-graphs/src/main/java/atlas/graphs/AdjacencyList.java) is the template. A row is a list, addEdge appends one entry and refuses a repeat, addUndirectedEdge appends two, neighbours and rows hand out read-only copies, and the vertex check refuses a number outside the list.

```java
    public void addEdge(int from, int to) {
        check(from);
        check(to);
        if (!rows.get(from).contains(to)) {
            rows.get(from).add(to);
            entering[to]++;
            entries++;
        }
    }
```

The arriving count is kept beside the rows because a list of out-neighbours cannot answer what enters a vertex without reading every row. That count is what makes the in degree a constant-time read rather than a scan.

## Costs and variants

The space is one entry per directed edge, two per undirected one, plus one list per vertex, so the representation follows the edges rather than the square of the vertex count. A walk costs the degree of the vertex it starts from, and a lookup costs a scan of one row.

Replacing the values with weighted pairs gives a weighted list, where each entry carries its edge's weight. Sorting each row after building it turns the lookup into a binary search at the cost of the sort. Keeping a second list per vertex, or a count as this template does, is what makes the arriving side readable at all.

## Failure conditions and alternatives

A graph that is asked about many pairs wants the table of the previous row, where a lookup is one cell and the space is the price. A graph held only to count something over all its edges wants the edge list, which needs no rows at all.

Two edges between the same pair cannot be held in one row without a counter per entry, which is the set property rather than a fault. Reading what enters a vertex is a scan unless a second structure is kept, so a problem that asks both ways needs both. A very dense graph gains nothing from lists, because every row is close to the vertex count and the table's fast lookup is then worth its space.

## Practice and related patterns

Run the [row's practice pair](../24-graphs/problem-sets/adjlist-practice.md). Compare [three ways to hold a graph](../24-graphs/comparisons/adjlist-versus-matrix-and-edge-list.md), then read [what the list costs](../24-graphs/explanations/adjlist-costs.md). The rows after this one hold the graph this way and spend their pages on the walks.
