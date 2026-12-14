[Patterns](../README.md) | [Repository root](../README.md)

# Undirected cycle detection

## Central idea and why it works

In an undirected graph every edge is stored twice, once from each end, so a walk that treats every visited neighbour as a cycle reports one for any single edge. The fix is one comparison: a visited neighbour is a cycle only when it is not the vertex the walk arrived from. The walk therefore carries a parent with each vertex, in the queue or in the recursion's frame, and returns as soon as the comparison succeeds.

The same question has a second form that walks nothing. A disjoint set keeps one group per connected part, and an edge whose ends are already in one group closes a cycle, because a path already joins them. That form answers which edge is redundant and how many parts the graph has, and it needs no adjacency at all.

The rules:

- Carry the parent with the vertex, not beside it, so the test cannot read a stale one.
- Compare a visited neighbour against the parent and report a cycle for anything else.
- Mark a vertex when it is queued, so each vertex enters the walk once.
- Return as soon as the comparison succeeds, because the question is whether a cycle exists, not how many.
- Read the edges in the order the statement gives when the statement asks which edge is redundant, because the first refusal is then the edge asked for.

## Complexity and when to choose it

A walk costs the vertices and their edges, with a mark per vertex and a parent per vertex in the queue. A disjoint set costs nearly the edges, with one number per vertex and no adjacency.

Choose the walk when the graph is given as adjacency lists, or when reachability is wanted as well. Choose the recursion when the graph is known to be shallow. Choose the set when the graph is given as an edge list and the answer is an edge or a count of parts, because it answers those without building the graph.

## Template implementation

The compiled walk's test, verbatim: a visited neighbour is a cycle only when it is not the vertex the walk arrived from.

```java
                    return true;
                }
            } else if (next != parent) {
                return true;
            }
        }
        return false;
    }
```

## Where it goes wrong

- Reporting a cycle for any visited neighbour, which reports one for every edge of the graph.
- Carrying the parent in a separate array that is written after the queue, so the test reads the wrong vertex.
- Using this test on a directed graph, where a visited neighbour really is a cycle even when it is the parent.
- Checking a vertex when it is taken rather than when it is queued, which lets two neighbours queue the same vertex.
- Returning the first edge of a cycle rather than the last one in the statement's order, when the statement asks for the last.
- Counting groups before every edge has been read, which answers one too many moves.
- Answering the group count for a network with too few connections, which is the case the statement wants as minus one.

![Diagram: the pattern in three steps](diagrams/undirected-cycle-detection.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["An edge, both ends"]
 A --> B["A parent in the walk"]
 B --> C["A visited neighbour is a cycle"]
```

</details>
