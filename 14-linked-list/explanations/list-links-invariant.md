[Linked List](../README.md) | [Repository root](../../README.md)

# Why both directions have to agree

## The claim

After every call of the lesson the list is consistent in both directions: the head's previous reference is nothing, the tail's next reference is nothing, and for every node, the node after it points back at it and the node before it points forward at it. Nothing is reachable in one direction only, and no reference is left pointing at a node that has left the list.

## The four writes of an insertion

An insert after a node does four things, in this order. It saves the anchor's next reference into a local variable. It sets the new node's previous reference to the anchor. It sets the new node's next reference to the saved node. It sets the anchor's next reference to the new node. The fourth step finishes with one more write: the saved node's previous reference becomes the new node, or, when the anchor was the tail, the tail field becomes the new node.

The order is forced by what is readable at each moment. The first write goes into the new node, which no walk can reach yet, so it is safe whatever it holds. The last two writes touch the list, and each one overwrites a reference that has already been copied: the anchor's next field was saved in step one, and the saved node's previous field still points at the anchor, which is exactly what the new node now needs to replace.

## The two saves of a removal

A removal reads both neighbours into locals before it writes either of them. The first write makes the previous node point past the removed node, and the second makes the next node point back at the previous node. The second write needs the previous node, and after the first write the removed node's own previous field still holds it, so the save is not strictly needed there; it is needed at the head, where the previous node is nothing and the head field itself is the thing being written.

The lesson saves both because the two ends are the cases that break a removal, and a rule that holds at both ends is cheaper to remember than a rule with an exception. On the single node list the two writes are the head and the tail, and both become nothing.

## Why moving a node is not an insertion

Moving a node to the front is a removal followed by an attach, but it does not make a node. The node is detached by the same two writes as a removal, and attached by four more: its previous reference becomes nothing, its next reference becomes the old head, the old head's previous reference becomes the node, and the head becomes the node. Six writes in all, and no step, because the node was in hand.

The call that is already at the front returns before any of that. It is the one case where the honest count is zero, and the lesson prints that zero rather than hiding it.

## Why the ends are the whole difficulty

Every special case in this row is an end. An insertion after the tail writes the tail field instead of a neighbour's previous reference. A removal of the head writes the head field instead of a previous node's next reference. The three practice problems all avoid those cases with sentinels: a dummy node in front of the first real node and behind the last real one, so that the front and the back of the list are ordinary neighbours of an ordinary node.

Sentinels do not change the invariant. They add two nodes that are never values, and they make the four writes and the two writes of the row apply at every position.

![Diagram: The invariant](../diagrams/list-links-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Every node knows both neighbours"] --> B["Each neighbour points back"] --> C["Both ends point nowhere"] --> D["Every write keeps both directions true"]
```

</details>

## What the invariant does not say

It does not say the list is short, or that a change is cheap to find. An insertion at a value costs a walk of up to n steps before the four writes; only the writes are constant.

It does not say a removed node is empty. Its own references still point into the list, which is why a caller who kept it can walk from it, and why the lesson does not pretend otherwise.

It does not say two lists never share a node. Sharing is possible, and a write through one list is visible in the other, which is why the lesson builds fresh nodes for every call.

## Where it is checked

The list checks itself after every change in the tests: both ends closed, both directions agreeing, and the node count equal to the size field. The array reference compares values in both directions on six families of two hundred random lists, and the practice designs are checked against references that do not use the lesson code at all.
