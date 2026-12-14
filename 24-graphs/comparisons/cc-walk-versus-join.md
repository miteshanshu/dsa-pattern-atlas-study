# Walking against joining

[The row itself](../notes/06-connected-components.md) · [Chapter 24](../README.md)

![Diagram: walking against joining](../diagrams/cc-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Component question"] --> B{"Edges arrive at once?"}
    B -->|"yes"| C["Walk and label"]
    B -->|"no"| D["Join as they come"]
    C --> E["Members come free"]
    D --> F["Count, no split"]
```

</details>

## Two routes to one number

The walk route answers with a label per vertex, so the members of a component come out with the answer and a listing costs nothing extra. The join route answers with a count, and the members need one more pass over the parents.

| Question | Walk | Join |
| --- | --- | --- |
| Count the groups | vertex count plus entries | one union per edge |
| List each group | free with the label | a pass per root |
| Edges arriving late | walk again | join as they come |
| Remove an edge | walk again | not supported |

## Which one a problem wants

A problem that hands over the whole graph and asks how many groups it has is answered by either, and the walk is shorter to write. A problem whose edges arrive one at a time, or whose question is asked after every arrival, wants the join, because the walk would be repeated from the start each time.

A problem that asks for the members of each group wants the walk, unless the join is already there for another reason, in which case a map from root to members is a short second pass.

## What each one cannot do

The walk cannot answer a question about a graph that is still growing without being repeated. The join cannot answer a question that removes an edge, because a group once joined cannot be split, and it cannot say what a path between two vertices is, only whether one exists.

## Where the two meet

Both routes rest on the same fact: a component is the set of vertices joined by paths. A walk proves the fact by following the paths, and a join proves it by building them, so a row that teaches one is teaching the other's answer from a different side.

The two routes are taught in [the outer loop read closely](../explanations/cc-outer-loop.md) and [the disjoint set read closely](../explanations/cc-union-find.md).
