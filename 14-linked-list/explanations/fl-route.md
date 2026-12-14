[Linked List](../README.md) | [Repository root](../../README.md)

# Splicing a Child Run In

## What the splice is for

A multilevel chain has a node that holds a whole chain on its child link. Flattening means that chain stops being separate: its nodes join the main chain at the node that held it, in the place the child link stood, and the walk carries on after the child run's last node.

One splice is five writes, and nothing else in the flatten has to change a link.

![Diagram: Flatten the child, then join both ends](../diagrams/fl-route.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Reach a node with a child"]
 A --> B["Flatten the child first"]
 B --> C["Join its tail to the next"]
 C --> D["Join the node to the child"]
 D --> E["Continue at the next"]
```

</details>

## The five writes, in order

1. Clear the node's child link, so the level stops being a level.
2. Flatten the child run by the same rule, which is where a deeper level is handled.
3. Find the child run's tail: walk it to the node whose next is empty.
4. Join the tail's next to the node's saved next, and that node's prev back to the tail.
5. Join the node's next to the child's head, and the child's head's prev back to the node.

The order matters in one place: the child run is flattened before its tail is used, because the tail of an unflattened run is not the last node of the answer.

## Why the next node is saved first

The node's next is overwritten in the last step, so it has to be read before that happens. The saved reference is also what the walk resumes at, after the child's tail, so one variable does both jobs.

## What it costs

Five writes per splice, plus one walk over the child run to find its tail. On a chain with one level of children and no deeper level, that is five writes per splice and one extra pass per child run.

## What to check

- The node's next after the splice is the child's head.
- The child's tail's next is the node's old next.
- The child link is empty.
- Every prev link still points back at the node before it.

The lesson chain has two splices and twelve nodes, and the whole flatten costs ten writes, which is five per splice and nothing for the nodes that had no child.
