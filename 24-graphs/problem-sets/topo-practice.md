# The row's practice pair

## 310 Minimum Height Trees

A tree of n nodes, edges given as pairs, and the roots that give the smallest height. The answer is the tree's middle, one node or two neighbours.

The route is the peel from the leaves: a leaf is as far from the middle as a tree gets, so removing all leaves at once and repeating leaves the middle standing.

## 851 Loud and Rich

n people, pairs saying who is richer than whom, and a quiet value per person. For each person, the quietest person among that person and everyone richer, directly or not.

The route is a topological order of the richer graph. Read the people forward and each person's answer is already final before it is passed to the people they are richer than.

## Why the pair is these two

One peels a graph with no direction, where the count is the degree; the other peels a directed graph, where the count is the incoming edges. Together they cover both halves of the row: an order read off the front, and a middle read off the outside.

## What to check before submitting

- The tree's middle can be two nodes, so the answer is a list.
- A person's answer may be the person themselves, so the identity is the starting value.
- The quiet values are unique, which the statement promises, so ties do not arise.
- A cycle in the richer pairs is impossible in the official input, and the row refuses it rather than looping.

![Diagram: the two problems](../diagrams/topo-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Tree: peel leaves"] --> B["Middle, one or two nodes"]
    C["Richer graph: peel counts"] --> D["Quietest richer person"]
```

</details>
