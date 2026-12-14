[Linked List](../README.md) | [Repository root](../../README.md)

# Five readings of one insertion

## One question, five answers

The question is where a new node goes and what it costs to put it there. Five shapes answer it, and each is a different amount of walking.

## The head insert

One write and no walk. The new node's next reference takes the old head and the list's head takes the new node. On the empty list the same call writes the head and the tail and no node field, which the counters report as zero writes.

## The tail insert with a tail reference

One write and no walk, because the last node is in hand. This is the whole value of the tail reference, and it is why the list keeps one.

## The tail insert by walking

One write and one step per node. On the list five, three, one, four, six that is 5 steps. This is the shape a list without a tail reference has to use, and the demo prints both so the difference is visible.

## The middle insert

A walk to the node before the place, then two writes. On a list of eight nodes, inserting at position two costs 2 steps, because the walk stops at the second node and does not go further.

## The sorted insert

The same two writes, but the walk stops on a comparison instead of a count. On one, three, four, inserting two costs 1 step because the head is compared and the node after it is already not smaller.

![Diagram: The five readings](../diagrams/insert-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Where the node goes"] --> B["Head: one write"] --> C["Tail with a tail reference: one write"] --> D["Tail by walking: one step per node"] --> E["Middle: walk then two writes"] --> F["Sorted: the same walk on values"]
```

</details>
## What the five share

All five join the new node before anything is repointed at it, and all five end with the list reachable from the head. Only the number of steps and the number of writes change.

## When to reach for which

- The head insert is for a stack and for a result list built backwards.
- The tail insert with a tail reference is for a queue.
- The tail insert by walking is what a list without a tail reference can do, and it is the honest cost of not keeping one.
- The middle insert is for a place that is already known by position.
- The sorted insert is for keeping a chain in order as values arrive, which is the shape of the bottom layer of the skiplist problem.
