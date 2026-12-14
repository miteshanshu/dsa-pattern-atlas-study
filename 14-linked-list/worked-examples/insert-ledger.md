[Linked List](../README.md) | [Repository root](../../README.md)

# The ledger of one list

## The list

The list starts empty. Three values are added at the tail, in the order three, one, four, and the result is the chain three, one, four with its last next reference pointing at nothing. The list keeps a head, a tail and a count of three.

## Building it

Each value is joined at the tail. The first call finds an empty list, so it writes the list's head and tail and no node field: two writes for three nodes, because the two after it each write one next reference.

## The head insert

Five is joined at the head. The new node's next reference takes the old head, three, and the head takes the new node. One write, no step. The chain reads five, three, one, four.

## The tail insert

Six is joined at the tail through the tail reference. The last node, four, takes six as its next, and the tail becomes six. One write, no step.

## The tail insert by walking

Eight is joined after a walk from the head to the last node. The walk visits five nodes and the join writes one reference. The chain reads five, three, one, four, six, eight.

## The middle insert

Seven goes in at position two. The walk stops at the node before the place, which is the second node, so it costs 2 steps: the head and one move. The new node's next reference takes one, and three takes seven. Two writes, and the chain reads five, three, seven, one, four, six, eight.

## The insert after a value

Two goes after the four. The walk visits five nodes to reach the four, and the join writes the two references. The chain reads five, three, seven, one, four, two, six, eight, and the tail stays eight, because the four was not the last node.

## The sorted inserts

On the sorted list one, three, four, the value two is joined after one: 1 step and 2 writes. The value zero goes at the head: 0 steps and 1 write. The value nine walks to the last node, 5 steps on the list that has grown to five nodes, and writes 2 references.

![Diagram: The ledger](../diagrams/insert-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Build three, one, four"] --> B["Head insert five"] --> C["Tail insert six"] --> D["Walk and insert eight"] --> E["Middle insert seven"] --> F["Insert two after four"] --> G["Three sorted inserts"]
```

</details>
## What the ledger says

Every number in the demo is a count of nodes visited and fields written, and the shape of the cost is the place of the insert. The head is one write. The tail is one write if the list keeps the tail, and one write plus a walk if it does not. The middle is two writes and a walk that stops at the node before the place. A sorted insert is the middle insert with a comparison instead of a count.
