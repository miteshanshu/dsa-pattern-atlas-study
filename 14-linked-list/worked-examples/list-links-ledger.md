[Linked List](../README.md) | [Repository root](../../README.md)

# The ledger of one chain

## The chain

The list is three, one, four: three nodes, head at three, tail at four, the head's previous reference nothing and the tail's next reference nothing.

## Building it

Each value is added at the tail. Three becomes both ends, then one is attached behind three with two writes plus the tail field, and four is attached behind one the same way. Every node ends up with both references set, and the two ends stay closed.

## The readings

- Size follows next from three: three steps, no save, no write, answer three.
- Forward sum visits three, one and four: three steps, answer eight.
- Backward sum visits four, one and three from the tail: three steps, answer eight.

## The add first of nine

One node is made. Its next reference becomes the old head, the old head's previous reference becomes the new node, and the head becomes the new node: three writes, no step. The list reads nine, three, one, four and both ends are still closed.

## The add last of six

The mirror image at the other end: the new node's previous reference becomes the old tail, the old tail's next reference becomes the new node, and the tail becomes the new node. Three writes, no step, and the list reads nine, three, one, four, six.

## The insert of eight after the head

- The anchor is nine, and its next reference is the node holding three.
- That reference is saved into a local variable. One save.
- The new node's previous reference becomes nine, and its next reference becomes the saved node. Two writes into a node no walk can reach yet.
- The anchor's next reference becomes the new node, and the saved node's previous reference becomes the new node. Two writes into the list.
- The list reads nine, eight, three, one, four, six, with one save and four writes.

If the anchor's next reference were written first, the node holding three would be lost: the only reference to it lived in that field, and the new node would have been given whatever the field held after the write.

## The removal of the tail

The tail is six. Its previous reference, the node holding four, is saved, and its next reference, nothing, is saved. The node holding four gets its next reference set to nothing, and the tail field becomes that node: two saves, two writes, and the list reads nine, eight, three, one, four.

## The move of four to the front

- Four is not the head, so the call saves its previous node, one, and its next node, nothing.
- One's next reference becomes nothing, and the tail becomes one. Two writes.
- Four's previous reference becomes nothing, its next reference becomes the old head nine, nine's previous reference becomes four, and the head becomes four. Four more writes.
- The list reads four, nine, eight, three, one, with two saves, six writes and no step.

## The move of the head

Four is already the head, so the call returns before it saves anything. The counters are zero in all three kinds, which is the honest count: nothing was read and nothing was written.

## The single node and the empty list

The list seven answers a removal with two writes, because the head field and the tail field both become nothing, and the list is empty. An empty list answers an add first with three writes, since the new node becomes both ends, and its readings answer zero in no steps.

## What the ledger says

Every count on this page is a count of nodes visited or fields written, and the extra reference doubles the second number: a singly linked insertion writes two fields, a doubly linked insertion writes four, and a singly linked removal writes one field where a doubly linked removal writes two. What the extra reference buys is on the same page: the removal of the tail and the move of a node cost no step at all, because both neighbours are reachable from the node itself.

![Diagram: The ledger](../diagrams/list-links-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Build three, one, four"] --> B["Insert eight after head"] --> C["Save one reference"] --> D["Write four fields"] --> E["Remove the tail"] --> F["Move four to the front"]
```

</details>
