[Backtracking](../README.md) | [Repository root](../../README.md)

# Why the walk never breaks its own rule

## The property

At every moment of the search, every vertex that holds a colour holds one that none of its coloured neighbours holds. Call that the colouring property of a partial assignment. The search keeps it by construction: a colour is placed only after the neighbours of that vertex have been read, and a colour that one of them holds is refused before it is placed.

## Why it holds at the start and after each step

At the start no vertex holds a colour, so the property is true with nothing to check. Each step either refuses a candidate, which changes nothing, or places a colour that the neighbours do not hold, which keeps the property for the vertex just decided and cannot break it for any other vertex, because a placed colour is only compared with the vertices that are adjacent to it.

The undo at the end of a branch puts the vertex back to holding no colour. That also keeps the property, and it is what makes the next candidate of the same vertex see exactly the state its sibling saw.

## Why no answer is lost

A colour is refused only when a neighbour already holds it. If that neighbour keeps its colour, no completion of the current prefix can be a proper colouring, because the edge between the two vertices already joins two equal colours. So a refusal removes only prefixes that cannot lead to an answer, and the search never throws away a colouring it should have found.

## Why every colouring is reached once

The walk decides the vertices in the order zero, one, two and so on, and at each vertex it tries the colours in increasing order. A colouring is a choice of one colour per vertex, so it corresponds to exactly one path down the tree of choices, and the search follows every path that the rule allows. Two different colourings differ at some vertex, so they take different branches there, and the same colouring is never recorded twice.

## What the property does not give

The property says nothing about how much work the search needs. A graph with no colouring forces the walk through every legal prefix, and the count of those prefixes grows with the number of vertices. On the triangle with two colours the walk makes five calls and undoes four placements; on the complete graph on four vertices with three colours it makes sixteen calls and undoes fifteen. Both end with no answer, and both are small only because the graphs are small.

The property also does not choose the colours for you. It removes candidates, and the order in which the remaining candidates are tried decides how soon a yes is found. The ring with two colours answers in five calls because the first legal branch reaches an answer; a graph whose first legal branch dies late would spend more calls for the same answer.

![Diagram: One colouring, one path](../diagrams/graph-backtracking-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Every placed colour is legal"] --> B["Refusal removes only dead prefixes"]
 B --> C["Each colouring is one path"]
 C --> D["The undo restores the state"]
 D --> E["No answer is lost, none repeats"]
```

</details>

## How the code is held to it

The lesson class is checked in two ways. Every colouring it records is tested against the edges, so a recorded answer that broke the property would fail. And the walk is compared with a reference that writes every assignment of colours as one number and keeps the proper ones, on the ring, the triangle, the complete graph and a path of five vertices at one to three colours, so a lost answer or a repeated one would show as a disagreement.
