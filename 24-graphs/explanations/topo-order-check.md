# Is this line an order?

## The question

An order is easy to produce and easy to get wrong, so the row carries a check: given the graph and a line of vertices, is every edge pointing forward?

The check is what makes the other two methods testable. Without it, a wrong order looks exactly like a right one until something downstream breaks.

## What the check needs

Three things, in order: the line must name every vertex exactly once, every name must be a vertex, and every edge must run from an earlier place to a later one. The first two are one condition, a permutation; the third is one comparison per edge.

## A place for every vertex

The natural way to write it is a table from vertex to position. Fill the table from the line, then ask each edge whether its first end sits before its second. If any edge fails, the line is not an order.

## The check as a test

The row uses the check three ways. It confirms both methods on random graphs, it confirms the answer to a practice problem, and it lets a test state a property rather than one expected array, which matters because the same graph has many correct orders.

## What it does not check

The check says nothing about whether a graph has an order at all. A graph with a cycle has none, and the check will reject every line offered; the two methods answer that case by returning nothing.

![Diagram: a line and its edges](../diagrams/topo-order-check.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Line of vertices"] --> B["Every vertex once?"]
    B --> C["Every edge forward?"]
    C --> D["It is an order"]
```

</details>

## Why it earns its place

A line that keeps every promise is the only thing the two methods are asked to produce, so a check written from the definition is a second opinion that costs one pass over the edges. The row leans on it wherever the answer is not unique.
