[Patterns](../README.md) | [Repository root](../README.md)

# Two-colour bipartite walk

## Central idea and why it works

A graph is bipartite exactly when its vertices can be split into two sides with every edge crossing between them, which is the same as saying a two-colouring exists. An edge says its two ends are on opposite sides, so once one end is coloured the other has no choice: the walk never searches, it forces.

Colour a start one, colour every neighbour the other colour, and continue. An edge whose ends carry the same colour is the contradiction that answers no. A graph with no contradiction has a valid split, and the colouring the walk produced is that split, so the walk is a proof rather than a test.

The obstruction is an odd cycle. An even cycle alternates and closes on the opposite colour, while an odd cycle closes on the same colour and its last edge clashes.

The rules:

- Colour a vertex when it is queued, not when it is taken, so two neighbours cannot colour the same vertex twice.
- Use the colour as the visited mark, so no separate array is needed.
- Return at the first edge whose ends match, because one contradiction answers the whole graph.
- Start a walk from every uncoloured vertex, so a graph in several parts is covered.
- Add both directions when the input is an edge list, because the relation is symmetric.

## Complexity and when to choose it

Each vertex is queued once and each edge read twice, once from each end, so the time is the vertices plus the edges. The space is one colour per vertex plus the queue, and nothing else.

Choose it when the question is whether a graph splits in two, or when the split itself is wanted. Choose a component count when the question is how many parts a graph has, and a cycle walk when the question is whether one exists at all, because neither of those needs colours.

## Template implementation

The compiled walk, verbatim: a vertex is taken, its neighbours read from the graph, and each one forced to the other colour below these lines.

```java
            int vertex = queue.pollFirst();
            int[] neighbours = graph[vertex];
            if (neighbours == null) {
                continue;
            }
            for (int next : neighbours) {
```

## Where it goes wrong

- Colouring a vertex when it is taken rather than when it is queued, so two neighbours try to colour the same vertex.
- Reading the pair in one direction when the statement means a symmetric relation, which answers the wrong question.
- Starting the walk from one vertex only, so a graph in several parts is answered from its first part alone.
- Searching for an odd cycle instead of checking each edge, which answers the same question and costs more.
- Returning the colour array as the answer when the question is a yes or no, which a caller reads as a graph with no vertices when it is empty.
- Numbering from zero for a statement that numbers from one, which reads a vertex outside the graph or misses the last one.
- Treating a self-loop as a normal edge, which no two-colouring can satisfy and which the contradiction already catches if the edge is checked.

![Diagram: the pattern in three steps](diagrams/two-colour-bipartite.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One vertex, one colour"]
 A --> B["Neighbours take the other"]
 B --> C["A clash means no split"]
```

</details>
