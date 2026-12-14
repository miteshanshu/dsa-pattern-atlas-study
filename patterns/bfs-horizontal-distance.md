[Patterns](../README.md) | [Repository root](../README.md)

# BFS With Horizontal Distance

## Central idea and why it works

A view of a tree from above or below keeps one node per horizontal distance: the root sits at distance zero, a left child moves one left and a right child one right. Carrying that number through a level walk gives the answer in one pass, because the walk reaches shallower nodes first.

The two views differ by a single rule. The top view records a value only the first time a distance is met, since the first node there is the shallowest and hides everything below it. The bottom view records every value and lets the last one win, since the last node at a distance is the deepest.

The rules:

- Carry the distance beside the node in the queue, never recompute it from the value.
- Keep one entry per distance in a map keyed by the distance, read in key order.
- Use the first-wins rule for the top view and the last-wins rule for the bottom view.
- Read the distances from the smallest to the largest, because the left side is negative.

## Complexity and when to choose it

Every node is visited once, so the cost is linear in the nodes, and the extra space is the widest level for the queue plus one entry per distance for the answer. Choose it when the question is about what is visible from a side, or about one node per column. Prefer a full column walk when every value per column is wanted, and a depth-first walk when only one path matters.

## Template implementation

The row's engine: the distance carried through a level walk, with the first-wins rule.

```java
            seen.putIfAbsent(place, node.value);
```

## Where it goes wrong

- Letting a later value replace the first, which turns the top view into the bottom view.
- Recording only at leaves, which loses every node on the way down.
- Reading the distances in the order the walk met them, which is not left to right.
- Recomputing a distance from the value, which mixes position with content.
- Forgetting that the leftmost distance is negative, so a map keyed by position misses it.

The two halves are taken apart on the [distance page](../18-trees/explanations/top-distance.md) and the [first value page](../18-trees/explanations/top-first.md), and the [first lesson](../18-trees/notes/18-top-view.md) walks one tree through both views.

![Diagram: the distance walk](diagrams/bfs-horizontal-distance.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Carry a distance with each node] --> B[Walk level by level]
  B --> C[Keep the first value at each distance]
  C --> D[Read the distances in order]
```

</details>
