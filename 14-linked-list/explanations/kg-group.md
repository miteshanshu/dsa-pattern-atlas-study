[Linked List](../README.md) | [Repository root](../../README.md)

# Counting a group before reversing it

## The count is the whole boundary rule

A group reversal has one rule that a plain reversal does not: a group that is not full is not reversed. The chain gives no length, so the route cannot know whether the next k nodes exist until it has walked them, and the walk has to happen before the first write.

That single rule decides the shape of the route. Every group starts with a count and ends with a decision, and the decision can only be "rewire this group" or "stop and leave the rest alone". Nothing is written until the count has answered.

## Where the count starts

The count starts on the node before the group, not on the group's first node, and it takes k steps.

- Start with the reference held before the group.
- Take one step, and one more, until k steps have been taken or the reference becomes nothing.
- If the reference is nothing, the group is short and the route stops.
- If it is a node, that node is the group's last node, and the group is full.

Starting from the node before the group is what makes the arithmetic come out: k steps from the node before the group land on the group's k th node. Starting from the group's first node and counting to k lands one node past the group, which reverses one node too many.

![Diagram: Walk k nodes, then decide](../diagrams/kg-group.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Walk k nodes first"]
 A --> B["Ran out? stop there"]
 B --> C["Otherwise rewire it"]
 C --> D["Tail keeps its order"]
```

</details>

## What the count buys

The count buys three things, and each of them is a decision the route would otherwise have to make with a write.

- The tail keeps its order. A route that reverses whatever it finds has to undo the last group, which is another reversal of the same nodes and another set of writes.
- The near end join is safe. The route knows the group's last node before it starts, so it can point the node before the group at the group's new first node without looking for it afterwards.
- The loop has a single exit. Every group ends at the same test, so there is no separate handling for the first group, the last group or the empty chain.

## What it costs

On the eight node chain with k of three the counts cost nine moves: three for the first group, three for the second, and three for the check that fails on the two node tail.

The failing check is worth looking at, because it is where the loop and the recursion differ. The loop counts k steps whatever it finds, so the check on a two node tail steps onto the first node, onto the second, and then onto nothing, which is three moves. The recursion's count stops as soon as the reference becomes nothing, so the same check costs two moves. That one move is the whole difference between fourteen and fifteen on this chain.

## The count is not a length

Counting the whole chain once and then working in blocks of k is a different route, and it costs a full pass before any group is touched. This route counts each group as it reaches it, which is the same total number of steps for the full groups and one extra check for the tail. The count is local to the group on purpose: a chain is not an array, and the route never needs to know its length.
