# Graph vertices and edges

[Lesson](../24-graphs/notes/01-graph-basics.md) · [Repository](../README.md)

![Diagram: graph vertices and edges](diagrams/graph-vertices-and-edges.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
A["Clue: things joined in pairs"] --> B["Vertices as labels"]
A --> C["Edges as pairs"]
C --> D{"Directed?"}
D -->|"no"| E["One degree per vertex"]
D -->|"yes"| F["Out degree and in degree"]
E --> G["Self-loop adds two"]
E --> H["Degrees sum to twice the edges"]
F --> I["Each column sums to the edges"]
```

</details>

## Recognition and preconditions

Use this when the problem is about what a graph is rather than where to walk in it: counting how many edge ends touch a vertex, deciding which vertex carries a particular count, or refusing a count that has no meaning in the kind of graph given. The precondition is that every edge names two vertices that exist or can be created, and that a repeated pair means the same edge.

## Template implementation

The compiled [Graph](../24-graphs/src/main/java/atlas/graphs/Graph.java) is the template. addVertex keeps one entry per label, addEdge records both directions for an undirected graph and one for a directed one, and the in and out counts are kept apart so a directed graph can refuse a single degree. Q1791 and Q997 are the two counts applied.

```java
    public void addEdge(String from, String to) {
        addVertex(from);
        addVertex(to);
        if (hasEdge(from, to)) {
            return;
        }
        edges.add(new String[] {from, to});
        neighbours.get(from).add(to);
        outDegree.merge(from, 1, Integer::sum);
        inDegree.merge(to, 1, Integer::sum);
        if (!directed) {
            neighbours.get(to).add(from);
            outDegree.merge(to, 1, Integer::sum);
            inDegree.merge(from, 1, Integer::sum);
        }
    }
```

## Why the two counts work

Every edge has two ends. In an undirected graph both ends belong to vertices that reach each other, so the degrees add up to twice the number of edges, and a self-loop contributes two to one vertex because both of its ends are there. In a directed graph every edge has exactly one tail and one head, so the out degrees add up to the number of edges and so do the in degrees. Those identities are what let a count answer a question about a structure nobody built.

## Costs and variants

Keeping the neighbours and the counts costs one entry per edge end plus one per vertex, and adding an edge costs a set insertion at each end. A degree count alone needs no neighbours at all, which is what both practice problems do. The matrix and the list of neighbours are the two representations the next rows of the chapter cover.

## Failure conditions and alternatives

Counting a repeated pair as a new edge inflates every degree, and counting a self-loop as one end breaks the sum identity. Asking for one degree in a directed graph is a question with two answers, so it is refused rather than guessed. A graph that learns its vertices only from edges cannot report an isolated vertex, which is why addVertex exists on its own.

## Practice and related patterns

Run the [row's practice pair](../24-graphs/problem-sets/gb-practice.md). Compare [four readings of an edge](../24-graphs/comparisons/gb-forms.md), then read [what a direction changes](../24-graphs/explanations/gb-directions.md). Later rows of the chapter add the representations and the walks.
