# Colour, peel, and order

[The row itself](../notes/12-cycle-detection-in-directed-graph.md) · [Chapter 24](../README.md)

![Diagram: colour, peel, and order](../diagrams/dircycle-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Does a directed cycle exist?"] --> B["Colour the walk"]
    B --> C["Peel the sources"]
    C --> D["Keep the peel's order"]
```

</details>

## Three questions on one graph

The colour walk answers whether a cycle exists. The peel answers the same and also produces an order. The order, read as a length, answers how much of the graph can be finished.

All three read the same edges. What differs is the state they keep: a colour per vertex, a count per vertex, or the counts plus the output array.

## The colour walk

Given adjacency, the walk answers yes or no in one pass, and its state is a colour per vertex plus the recursion's own stack. It is the shortest code of the three and the one to write when the graph is already adjacency lists.

Its weakness is depth: a path of a hundred thousand vertices is a hundred thousand frames, and a statement that allows one will break it.

## The peel

The peel keeps a count per vertex and a queue, and it needs no recursion. It answers the cycle question and writes the order at the same time, which makes it the better answer to a statement that asks for either.

Its weakness is that it needs the incoming count, so the edges must be read once before the peel starts. That is one extra pass and it is why the colour walk is still worth knowing.

## The order

The order is the peel's output, and it is useful in its own right: a build order, a course order, a sequence of dependencies. Read as a length it answers how many vertices can be finished before the graph stalls.

The row's second practice problem is the order itself, and its tests check that every edge points forward rather than comparing against a fixed array, because several orders are valid.

## What to read off a statement

A statement that gives edges and asks whether the courses can all be taken is the cycle question, and either form answers it. A statement that asks for an order is the peel. A statement whose graph may be deep and whose answer is yes or no is the peel as well, because it costs no stack.

The row's lesson is the colour walk and its practice pair is the other two, which is why the comparison page sits before them.
