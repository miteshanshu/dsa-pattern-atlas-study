[Linked List](../README.md) | [Repository root](../../README.md)

# Five readings of one removal

## One question, five answers

The question is which node leaves and what it costs to take it out. Five shapes answer it, and each is a different amount of walking and a different number of writes.

## The first node

One write and no walk. The list's own head reference takes the second node, and when the list had one node the tail reference is cleared as well. On a five node list that is 0 steps and 1 write.

## The first match of a value

A walk that keeps previous beside current, then one write on previous. The walk visits one node per step and stops on the match, so a match at the second node costs 2 steps. The single removal needs no saved successor, because the walk ends there.

## Every match of a value

The same walk, but it keeps going. Each removal saves the successor first, writes one reference and moves the walk to the saved node. On three nodes with two matches that is 3 steps, 2 writes and 2 saves.

## The node at a position

A walk that counts instead of comparing. It stops on the node before the place, so the cost is the position plus one steps, and the write is the same one. Removing position zero is the head case with a count of one step rather than zero.

## Duplicates in a run

The walk compares each node with the node before it and removes the current node when they are equal, staying where it is so the next node is compared with the same predecessor. On one, one, two, three, three, three that is 5 steps and 3 writes for 3 removals.

![Diagram: The five readings](../diagrams/del-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Which node leaves"] --> B["First node: one write, no walk"] --> C["First match: walk then one write"] --> D["Every match: save, write, continue"] --> E["Position: count to the node before"] --> F["Duplicates: compare with the predecessor"]
```

</details>

## What the five share

All five end with every remaining node still reachable from the head, and all five move the tail reference when the last node leaves. Only the number of steps, the number of writes and the need for a saved successor change.

## When to reach for which

- The first node is for a stack pop and for dropping the front of a queue.
- The first match is for removing one value that appears once.
- Every match is for filtering a chain by value, which is the shape of the first practice problem.
- The node at a position is for a place that is already known by count, which is the shape of the third practice problem.
- Duplicates in a run is for a chain that arrives sorted, where equal values are neighbours.
