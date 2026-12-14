[Linked List](../README.md) | [Repository root](../../README.md)

# Deletion

## The row and what it asks

This row is the fifth lesson of the chapter and the first about taking a node out of a chain. The source row is Deletion with one technique, Previous-Current Pointer Tracking. The name is the method: the walk keeps two references, one on the node being examined and one on the node before it, because the only way to take a node out of a singly linked list is to repoint the reference that points at it.

## The node, the previous and the current

A node holds a value and a next reference. No node in a singly linked list knows its predecessor, so a walk that arrives at a node has no way back to the node that holds the reference to it. Two references fix that: current is the node being examined, and previous is the node before it. Removing current is then one write, previous.next takes current.next, and the list is shorter by one.

The empty list answers every call in this lesson. There is no node to remove and no write: a removal from an empty list reports no step and no write, and the tests check that the counters stay at zero.

## The places a node can leave

There are four shapes, and the place decides the cost.

- At the head. There is no previous node, so the list's own head reference takes the second node. One write and no walk.
- In the middle or at the tail. The walk stops on the node before the place, and that node's next reference takes the removed node's successor. One write and one step per node up to the match.
- Every node with a value. The walk keeps going after a removal, so it needs the successor saved before the unlink, and it saves one reference for each removal.
- At a position counted from zero. The walk stops on the node before the place, which costs the position plus one steps.

The lesson list shows the four on two lists. On the list three, one, four, one, five, removing the first node costs 0 steps and 1 write, removing the value four costs 2 steps and 1 write, and removing every one costs 3 steps, 2 writes and 2 saved references. On a fresh copy of the same list, removing position zero costs 1 step and removing position three costs 4 steps.

![Diagram: The four shapes of a removal](../diagrams/05-deletion.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two references: previous and current"] --> B["At the head: the list head is rewritten"] --> C["In the middle: previous skips current"] --> D["Every match: save next, keep walking"] --> E["At a position: walk to the node before"] --> F["A dummy node makes the head ordinary"]
```

</details>

## The lesson runs

The list three, one, four, one, five is built with four writes, because the first node writes no field.

- Remove first: the list reads one, four, one, five in 0 steps and 1 write.
- Remove the value four: the walk visits one and then four, so 2 steps, and the list reads one, one, five with 1 write.
- Remove every one: 3 steps, 2 writes and 2 saves, and the list reads five.
- Remove position zero: 1 step and 1 write.
- Remove position three: 4 steps and 1 write, and the list reads one, four, one.
- Remove duplicates on one, one, two, three, three, three: 3 nodes removed, 5 steps and 3 writes, and the list reads one, two, three.

## The saved successor

A walk that removes a node and then moves on has a problem: current.next is the only way forward, and the write that removes the node changes exactly that reference on the node before it. The successor is still reachable through previous.next, which now points at it, but the local reference named current no longer reaches it. Saving the successor before the unlink is what makes remove every value and remove duplicates possible, and it is why the counters of this row count saves as well as writes. A removal that stops at the first match needs no save, which is why the single removal on the same list reports 1 write and 0 saves.

## Why the head case is separate

For the first node previous is nothing, and the reference to change is the list's own head rather than a node field. One branch in the code handles it, and the tests check the head, the tail and the count after every call. A dummy node in front of the head removes the branch: previous starts at the dummy, the write is always previous.next, and the head is treated like any other node. The three practice problems on the practice page all use one.

## What the row does not promise

It does not promise a constant time removal. Reaching a place still costs one step per node, and only the head is free. It does not cover removing a node that is given without its predecessor, which the chapter took in an earlier row, and it does not cover the two extra writes a doubly linked list needs or the wrap a circular list needs. It does not sort the list and does not check for duplicates beyond the one call that removes them.

## Where the numbers come from

The demo prints every number above and the official examples of the three practice problems. The tests check the same counters call by call, and an array reference agrees with the list on five families of two hundred random calls of add last, remove value, remove every value and remove at a position. A step is a node visited, a write is a next reference written, and a save is a next reference read and kept before an unlink.
