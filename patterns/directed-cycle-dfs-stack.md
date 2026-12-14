[Patterns](../README.md) | [Repository root](../README.md)

# Directed cycle by a colour walk

## Central idea and why it works

A directed edge is stored once, so the parent exception of the undirected row does not hold: a visited neighbour really can close a cycle. The walk therefore keeps three states per vertex. White is unvisited, grey means the vertex is on the path the walk is currently walking, and black means the walk has finished with it and left.

An edge to a grey vertex closes a cycle, because the walk is standing on a path that already contains that vertex. An edge to a black vertex does not, because the walk left it by every edge it has. The recursion carries the path for free, since the grey vertices are exactly the frames on the stack, which is why this form needs no explicit stack.

The rules:

- Paint a vertex grey when the walk enters it, before looking at its edges.
- Report a cycle the moment an edge reaches a grey vertex.
- Paint a vertex black after every edge out of it has been followed, never before.
- Start a fresh walk from every white vertex, so a graph in several parts is covered.
- Return as soon as a cycle is found, because the question is whether one exists.

## Complexity and when to choose it

Each vertex is entered once and each edge followed once, so the time is the vertices plus the edges. The space is one colour per vertex plus the recursion's depth, which can be the number of vertices on a long path.

Choose it when the graph is given as adjacency lists and the answer is a yes or no, and when the graph is known to be shallow. Choose the peel when the graph may be deep, or when a topological order is wanted as well, because the peel answers both and costs no stack.

## Template implementation

The compiled walk's test, verbatim: an edge to a vertex the walk is still standing on closes a cycle.

```java
            if (colour[next] == 1) {
                return true;
            }
```

## Where it goes wrong

- Keeping one visited mark instead of three states, which cannot tell a vertex on the current path from one already finished.
- Painting a vertex black on entry, which makes every edge to it look finished and misses every cycle.
- Painting a vertex black before following its edges, which hides a cycle that closes below it.
- Using the undirected parent exception here, which misses a two-vertex cycle.
- Starting the walk from one vertex only, so a cycle in another part of the graph is never seen.
- Reporting a cycle for an edge to a black vertex, which is a path that meets an explored part rather than a loop.

![Diagram: the pattern in three steps](diagrams/directed-cycle-dfs-stack.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A directed edge, once"]
 A --> B["Grey on the path"]
 B --> C["Grey neighbour is a cycle"]
```

</details>
