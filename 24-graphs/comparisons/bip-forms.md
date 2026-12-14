# Colouring, splitting, and the walk

[The row itself](../notes/13-bipartite-graph.md) · [Chapter 24](../README.md)

![Diagram: colouring, splitting, and the walk](../diagrams/bip-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Can it be two-coloured?"] --> B["Answer the colour array"]
    B --> C["Read the split off it"]
    C --> D["Or answer no at the first clash"]
```

</details>

## Three readings of one answer

The walk answers whether a two-colouring exists. The array it fills answers which side each vertex is on. The contradiction it may find answers why no split exists.

All three come from one pass. A statement that asks for a yes or no takes the first, a statement that asks for the two groups takes the second, and a statement that asks which pair makes it impossible takes the edge the walk refused.

## The yes or no

The cheapest form, because it can stop at the first contradiction and needs no array beyond the colour it is already keeping. A graph that fails early costs almost nothing, and a graph that passes costs its own size.

That is the form the first practice problem uses, and it is the form to write when the statement's answer is a boolean.

## The split

The array is the same walk with its result kept. Colours one and two become the two groups, and a caller reads them off rather than the walk deciding anything more.

The row's code answers an empty array when no colouring exists, which is the convention the chapter's other methods use for a question with no answer, and it is worth stating because an empty array and an array of zeros mean different things.

## The contradiction

A statement that asks which pair cannot be separated is asking for the edge the walk refused. The walk does not keep it, because the two practice problems do not ask, and a version that did would return the edge alongside the answer.

That is the same shape as the previous row's redundant edge, where the first refusal was the answer. Here the refusal is the proof rather than the answer.

## What to read off a statement

A statement that gives adjacency lists and asks whether the graph is bipartite is the yes or no. A statement that gives pairs and asks whether they can be split is the same question in another shape. A statement that asks for the two groups is the array.

The row's practice pair is the first two, and the difference between them is the numbering rather than the technique.
