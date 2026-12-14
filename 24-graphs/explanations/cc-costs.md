# What a component costs

[The row itself](../notes/06-connected-components.md) · [Chapter 24](../README.md)

![Diagram: what a component costs](../diagrams/cc-costs.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Walk route"] --> B["Vertex once"]
    B --> C["Entry once"]
    C --> D["One label each"]
    D --> E["Join route"]
    E --> F["One union an edge"]
    F --> G["Two numbers each"]
```

</details>

## The walk route

The outer loop reads every vertex once and the walks together read every vertex once and every entry of every list once, so the time is the vertex count plus the entries. The space is one label per vertex plus the queue, which holds at most one component at a time.

For a graph given as a matrix, reading the edges is itself the cost: the table has a cell for every pair, so the time before the first walk is the square of the vertex count, and no representation choice can avoid it while the input is the table.

## The join route

A disjoint set does one find per end of every edge and one union per edge, and each of those is near constant after the two tricks, so the time is the entries times a number under five. The space is two numbers per vertex, the parent and the size, with no queue at all.

That is why the join route wins when the edges arrive one at a time and the question is asked at the end, and why the walk route wins when the components themselves have to be listed rather than counted.

## What the numbers say

On the row's own lesson, eight vertices and six edges, both routes answer three components. The walk reads eight vertices and twelve entries and keeps one label each; the join does six unions and twelve finds and keeps two numbers each.

The difference shows on the biggest input the row's first problem allows, two hundred cities: the table is forty thousand cells, so the reading dominates everything after it, and both routes then cost about the same as each other.

## Where the space goes

The queue of the walk is the widest component, not the graph, so a graph of many small components needs a small queue. The disjoint set has no such flexibility: its two arrays are the vertex count whatever the shape of the graph.
