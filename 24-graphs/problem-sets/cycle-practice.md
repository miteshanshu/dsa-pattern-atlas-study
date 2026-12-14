# The row's practice pair

[The row itself](../notes/11-cycle-detection-in-undirected-graph.md) · [Chapter 24](../README.md)

![Diagram: the practice pair](../diagrams/cycle-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["A tree plus one edge"] --> B["Which edge is extra?"]
    A --> C["How many moves join all?"]
    B --> D["684: the edge"]
    C --> E["1319: the moves"]
```

</details>

## 684 Redundant Connection

A graph that is a tree plus one edge, given as a list of edges over vertices numbered from one, and the question of which edge can be removed to make it a tree again. The answer is one edge, and when several would work the last one in the list is asked for.

The route is the disjoint set reading the edges in order: the first edge whose ends are already in one group is the answer, and reading in order is what makes the last such edge the one reported. Its official examples answer the pair two and three, and the pair one and four.

## 1319 Number of Operations to Make Network Connected

A number of computers and a list of connections between them, and the question of how many connections have to be moved to join every computer into one network, or minus one when there are not enough connections to try.

The route is the same set counting the groups the connections leave. Moving one connection joins two groups, so the answer is one fewer than the number of groups, and the minus one case is decided first from the count of connections against the count of computers.

## Why the pair is these two

Both problems are the set, and they take its two answers. One names the edge that closes a cycle and the other counts the parts the edges leave, which is the distinction the row teaches between a cycle question and a connectivity question.

They also differ in what the statement asks about the input. The first is about a graph that is already connected and has one edge too many; the second is about a graph that may be in many parts and may have too few edges to join them.

## What to check before submitting

The reading order must be preserved for the first problem, because the statement asks for the last redundant edge and the set reports the first one it meets. Reading in the given order and returning at the first refusal is what makes those the same edge.

The count must be taken after every edge has been read, and the minus one case must be decided before the count, because a network with too few connections has no answer other than minus one whatever its groups are.

The vertices of the first problem are numbered from one and the computers of the second from zero, which is the kind of detail that costs a run on the tests and nothing in the explanation.
