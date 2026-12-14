# Three colours

[The row itself](../notes/12-cycle-detection-in-directed-graph.md) · [Chapter 24](../README.md)

![Diagram: three colours](../diagrams/dircycle-colours.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["White: unvisited"] --> B["Grey: on the path"]
    B --> C["Black: finished"]
    C --> D["Only grey is a cycle"]
```

</details>

## Why one mark is not enough

A single visited mark answers whether a vertex has been reached, which is what a reachability question needs. It cannot answer whether the walk is still standing on the vertex, and that is the question a directed cycle turns on.

A path that leaves a vertex and later meets it again closes a cycle. A path that meets a vertex the walk already finished does not, because the walk has already left it by every edge it has. One mark cannot tell those two apart; two marks can.

## The grey edge

Grey means the vertex is on the current path. When the walk looks at a neighbour and finds it grey, the neighbour is above it on the path it is walking, so the edge it just followed closes a loop. That is the test, and it is the only test.

Black means the walk has finished with the vertex: every edge out of it has been followed and none of them came back. An edge to a black vertex is an edge to somewhere already explored, which is useful and is not a cycle.

## What the recursion carries

The recursion carries the path implicitly: the grey vertices are exactly the frames on the stack. That is why the colour can be written and read without an explicit stack, and why the recursion is the shorter form of the two.

An explicit stack would need to know when to paint a vertex black, which is the moment it is popped. The recursion gets that for free, which is the one place in this chapter where the recursion is simpler than the queue.

## The compiled tail of the walk

The compiled walk paints the vertex black and answers that no cycle was found under it:

```java
                    return true;
                }
            }
            colour[vertex] = 2;
            return false;
        }
```

The grey test sits above those lines, and the black painting sits below it, so a vertex is grey for exactly as long as its own call is running.

## What it costs

One number per vertex, and one comparison per edge. The walk visits every vertex once and follows every edge once, so the time is the graph and the space is the colour array plus the depth of the recursion, which can be the number of vertices on a long path.

That depth is the risk the peel does not have, and it is why the second form of this row exists.
