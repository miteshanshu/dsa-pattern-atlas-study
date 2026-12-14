[Linked List](../README.md) | [Repository root](../../README.md)

# Why the order of the writes matters

## The claim

An insertion into a chain is safe exactly when the new node is joined to its successor before anything is repointed at the new node. In this row's list that is one line of code, and every other promise of the row depends on it.

## What each call assumes

- Add first assumes the old head is still reachable when the new node's next reference is written. It is, because that write happens first.
- Add last assumes the tail reference is the last node. It writes that node's next reference once and the chain is longer by one.
- Insert at a position assumes the node before the place is reachable, which is why it walks first and writes second.
- Insert sorted assumes the same node, found by comparing values instead of counting positions.

## Why this is the invariant

Call the invariant this: every node that was in the list is still reachable from the head. A write to a next reference can only break it by overwriting the only reference to a suffix before that suffix has been copied somewhere. The new node's next reference is the copy. Writing it first makes the suffix reachable through the new node; writing it second loses it. Every insertion in this row is that argument in a different place.

## The mistake this row is about

The mistake is to repoint the node before the place and then set the new node's next reference. The list looks shorter rather than broken: the walk from the head stops early and nothing raises an error. On a small list the missing nodes are visible, which is why the tests use lists long enough for the loss to matter.

## What the invariant does not say

It does not say the order of the list is right, only that no node was lost. It does not cover the second write, which keeps the tail reference true, and it says nothing about a node that is removed, which is the next row. It also does not cover a node that is already in another list.

![Diagram: The invariant](../diagrams/insert-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The new node is not in the list yet"] --> B["Its next reference takes the successor"] --> C["The node before takes the new node"] --> D["Nothing is lost"] --> E["The reverse order loses the rest"]
```

</details>
## Where it is checked

The tests compare the list with an array reference after every call of a five family random run, so a lost suffix shows up as a shorter array. The ledger page walks the same order on one list by hand, and the comparison page puts the three places side by side.
