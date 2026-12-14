[Linked List](../README.md) | [Repository root](../../README.md)

# Why the node before the place is the whole safety

## The claim

A node leaves a singly linked list safely exactly when the walk holds the node before it, and when the successor is saved before the reference to the node is overwritten. Both halves are one line each in this row's list, and every other promise of the row depends on them.

## What each call assumes

- Remove first assumes the second node is reachable when the list's head is rewritten. It is, because the head reference is the only thing written.
- Remove a value assumes the walk stops on the node that holds the reference to the match, which is why the walk keeps previous beside current.
- Remove every value assumes the successor can be reached after the unlink, which is why it is saved first.
- Remove at a position assumes the node before the place is reachable by counting, and the count stops one node early.
- Remove duplicates assumes the same saved successor, because a run of equal values is removed one node at a time while the walk stays where it is.

## Why this is the invariant

Call the invariant this: every node that was in the list is still reachable from the head, and the count of nodes reachable is the list's own count. A write to a next reference can only break it by cutting a suffix off before that suffix has been copied somewhere. The saved successor is that copy. Writing the unlink first and reading current.next after it is the mistake this row is about: the successor is still in the chain through previous, but the local reference no longer reaches it, and the walk either stops early or loops.

## The mistake this row is about

The mistake looks like a shorter list rather than a broken one. A walk from the head simply ends sooner, nothing raises an error, and on a small list the missing nodes are easy to miss. That is why the tests use lists long enough for the loss to change the array, and why the array reference is compared after every single call of the random run rather than at the end.

## What the invariant does not say

It does not say the order of the remaining nodes is right, only that none of them was lost. It does not cover the tail reference, which the calls move when the last node leaves, and it says nothing about a node that is still pointed at from somewhere else. A removed node is not cleared, so a caller that kept a reference to it still holds the whole suffix.

![Diagram: The invariant](../diagrams/del-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["previous holds the node before"] --> B["Save the successor first"] --> C["previous skips current"] --> D["Nothing after it is lost"] --> E["The unsaved order cuts the rest off"]
```

</details>

## Where it is checked

The tests compare the list with an array reference after every call of a five family random run, so a lost suffix shows up as a shorter array, and they check that the tail reference is the last node and that no node after the tail still has a next reference. The ledger page walks the same order on one list by hand, and the comparison page puts the four shapes side by side.
