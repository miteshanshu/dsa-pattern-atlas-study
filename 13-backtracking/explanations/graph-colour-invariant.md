[Backtracking](../README.md) | [Repository root](../../README.md)

# Why every proper colouring appears once

## The claim

The walk records every assignment of the colours to the vertices in which no edge joins two vertices of the same colour, and it records each of them once.

![Diagram: One colouring, one path](../diagrams/graph-colour-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A proper colouring"] --> B["Each vertex holds one colour"]
 B --> C["Its colour differs from every neighbour"]
 C --> D["So the rule allows that choice"]
 D --> E["The walk follows that one path"]
 E --> F["Recorded once, and no other"]
```

</details>

## Why no answer is lost

Take a proper colouring and read its vertices in order. When the walk reaches a vertex, the colour that colouring gives it differs from every neighbour that is already coloured, because the whole assignment is proper, so the rule allows the choice. The walk therefore follows the colouring to its last vertex and records it.

## Why nothing else is recorded

The walk records an assignment only when every vertex holds a colour. At that point each vertex passed the rule when it was decided, and a vertex is only compared with the neighbours that were already coloured, so every edge has been checked exactly once. An assignment with an edge whose ends share a colour was refused at the second of those ends and is never recorded.

## Why there is only one route

An assignment is a colour for each vertex, and the walk decides one vertex per call, in the same order every time. Two different assignments differ at some vertex, so they take different choices there and are different paths. The tree of choices is in one to one correspondence with the assignments it records.

## What this does not cover

The argument says nothing about how many colourings a graph has, which depends on its shape and is hard to compute in general. It says nothing about the order the colourings arrive in, which follows the order of the colours. And it says nothing about the cost of a walk with the rule taken out, which would write every assignment of colours to vertices and keep the proper ones, which is what the reference class does.

The argument also depends on the rule reading only the neighbours of the vertex being decided. A rule that reads the whole assignment would still be correct here, and it would cost a pass over the edges at every call instead of a pass over one row.
