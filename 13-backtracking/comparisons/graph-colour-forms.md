[Backtracking](../README.md) | [Repository root](../../README.md)

# Four readings of one graph

## The forms

The row is one graph read four ways.

- The colour walk decides one vertex per call and refuses a colour that a neighbour wears.
- The assignment filter writes every assignment of colours as one number and keeps the proper ones.
- The degree reading collects the ends that no edge leaves, which is the destination of a chain.
- The component reading measures each connected piece and adds the pairs that fall across two pieces.

![Diagram: Four readings of one graph](../diagrams/graph-colour-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One graph, one rule"] --> B["Colour vertex by vertex"]
 B --> C["Or write every assignment"]
 C --> D["Or read the degrees"]
 D --> E["Or measure the components"]
 E --> F["Four readings of one graph"]
```

</details>

## Where they differ

The walk builds only assignments that still obey the rule, so its work follows the partial colourings that survive. The assignment filter builds every assignment, proper or not, so its work is the colours raised to the vertices: eighty one for four vertices and three colours, and a million and forty eight thousand for ten vertices and four colours. That waste is what makes it a useful reference, because it shares no state with the walk.

The degree reading looks at one side of every edge and answers a vertex rather than a count. The component reading looks at both sides of every edge once and answers a count that grows with the square of the vertices, which is why it is carried in a long.

## What each one costs

The walk costs one call per partial colouring and one comparison per neighbour at every call. The filter costs one pass over every assignment. The degree reading costs one pass over the edges to collect the outgoing ends and a second pass to find the arrival that is not among them. The component reading costs one pass over the edges and one pass over the vertices.

## Which one to reach for

Reach for the walk when the answer is the set of colourings, or when a rule has to be obeyed at every step. Reach for the filter when the count has to be checked without trusting the walk. Reach for the degree reading when the question is about the shape of the edges alone, and for the component reading when the question is about what can reach what.

## What is not compared here

This page does not compare the walk with the polynomial tests for special graphs, such as the two colour test by a single traversal or the four colour theorem for planar graphs. Those belong to graph theory rather than to a search, and this row keeps to the search.
