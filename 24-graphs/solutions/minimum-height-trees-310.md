# 310 Minimum Height Trees

## The problem

Given a tree of n nodes and n minus one edges, return every root that gives the smallest height. The official examples answer one node for a star, and two neighbours for a longer tree.

## The route

Peel the leaves. Every leaf is one step from being gone, and a tree's height is decided by its longest branch, so removing all leaves at once shortens every branch by one. Repeat until two nodes are left, or one.

The count per node is its degree rather than its incoming edges, which is the undirected reading of Kahn's peel.

## The peel

```java
                    if (--degree[next] == 1) {
                        leaves.addLast(next);
                    }
```

## Why the middle is the answer

A root at the middle has the longest branch pointing away from it at half the diameter. A root anywhere else is closer to one end, so one of its branches is longer. The peel finds the middle because it removes both ends of every branch at the same rate.

## The official examples

- Four nodes in a star at node one: the answer is node one.
- Six nodes with two centres: the answer is both centres, in increasing order.

## Costs

One pass over the edges to count degrees, then each node is removed once, so the time is the nodes plus the edges and the space is the degrees and the queue.

![Diagram: peeling the leaves to the middle](../diagrams/topo-solution-310.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Count degrees"] --> B["Queue every leaf"]
    B --> C["Peel a layer"]
    C --> D["Two left: the middle"]
```

</details>
