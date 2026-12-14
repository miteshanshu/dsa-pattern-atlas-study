[Linked List](../README.md) | [Repository root](../../README.md)

# The ledger of one chain

## The chain

The list is three, one, four, one, five: five nodes, head at three, last node at five, and the last node's next reference pointing at nothing.

## Building it

The build call takes the values from the right end, so five is made first with no next, then one points at five, then four points at one, then one points at four, then three points at one. Each step is one node made and one write inside that node, and no node is touched twice.

## The traversal

- Size visits three, one, four, one and five and stops when the next reference is nothing. Five steps, no save, no write, answer five.
- Sum visits the same five nodes in the same order and adds three, one, four, one and five. Five steps, answer fourteen.

## The prepend of nine

One node is made with the value nine, its next reference is set to the old head, and the new head is that node. One write, no step, and the list reads nine, three, one, four, one, five.

## The append of six

The walk starts at three and follows next four times, which is five steps, and stops on five, whose next reference is nothing. One write puts the new node there, and the list reads three, one, four, one, five, six.

## The insert of eight after the head

- The head is three, and its next reference is the node holding one.
- The save reads that reference and keeps it in a local variable. One save.
- The new node takes the saved node as its next reference. One write.
- The head takes the new node as its next reference. Two writes in all.
- The list reads three, eight, one, four, one, five, and no node was moved.

If the two writes were swapped, the head would point at the new node and the new node's next would be whatever the head held, which is the new node itself. The save is what makes the order safe.

## The removal of one

The walk starts at three, whose value is not one, so it moves to the next node. That node is eight, not one, so it moves again. The next node is one, so its predecessor's next reference is pointed past it: one write. The walk continues from eight, whose next is now four, and finds the second one the same way: a second write. The list reads three, four, five, after four steps and two writes.

## The reverse

- Previous is nothing and current is the head, three.
- The next reference of three is saved, then set to nothing. Previous becomes three, current becomes one.
- The next reference of one is saved, then set to three. Previous becomes one, current becomes four.
- The same two steps run for four, one and five, five times in all.
- The new head is the old last node, five, and the list reads five, one, four, one, three.

## What the ledger says

Every count on this page is a count of walks or of fields written, and the three kinds move together: a call that walks pays in steps, a call that changes a field pays in a write, and a call that overwrites a reference it still needs pays in a save first. The reverse is the only call that pays in all three once per node.

![Diagram: The ledger](../diagrams/list-walk-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Build the chain"] --> B["Walk to the node"] --> C["Save next"] --> D["Write the link"] --> E["Counters printed"]
```

</details>
