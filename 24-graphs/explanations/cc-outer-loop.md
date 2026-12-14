# The outer loop read closely

[The row itself](../notes/06-connected-components.md) · [Chapter 24](../README.md)

![Diagram: the outer loop read closely](../diagrams/cc-outer-loop.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Vertex 0"] --> B["No label: component 0"]
    B --> C["Walk marks 0, 1, 2"]
    C --> D["Vertex 3"]
    D --> E["No label: component 1"]
    E --> F["Walk marks 3, 4"]
    F --> G["Vertex 5"]
    G --> H["No label: component 2"]
```

</details>

## What the loop does

The loop reads the vertices from zero upward and asks one question of each: has a walk already reached this vertex. A yes means the vertex is already counted, and the loop moves on. A no means nothing so far can reach it, so the vertex is the first member of a component nobody has counted, and a walk from it marks the whole component.

The walk is the previous row's walk, unchanged. Breadth first and depth first give the same components, because the mark does not care in what order the members are found, only that every one of them is found.

## Why the label replaces the mark

A yes or no mark answers whether a vertex was reached. A component id answers the same question and says which group reached it, so one array replaces three: the ids give the count as one more than the largest id, the sizes as a count per id, and the membership as the id itself.

That is why the label is written when the vertex enters the walk rather than when it leaves: a vertex belongs to the component that first reached it, and that is decided on the way in.

## What the loop costs

The loop itself reads every vertex once, so its own cost is the vertex count. The walks together read every vertex once and every entry of every list once, because a vertex that has a label is never entered again, so the total is the same linear cost as a single walk from a source that reaches everything.

## Where it stops working

On a directed graph, a walk from one vertex reaches only what it can reach by following the arrows, and a vertex that reaches back is a different question. The loop would then count the sets that reach each other rather than the components, which is the strongly connected question and belongs to a later row.
