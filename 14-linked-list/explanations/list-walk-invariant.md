[Linked List](../README.md) | [Repository root](../../README.md)

# Why a walk needs a saved reference

## The claim

Every call of the lesson keeps the rest of the chain reachable. A traversal ends on the last node, a rewire keeps every node that was in the list, and a removal drops exactly the nodes whose value matches. Nothing is lost because nothing is overwritten before it has been read.

## What each call assumes

Prepend assumes nothing about the list: a new node pointed at the old head is a list whatever the old head was, including nothing.

Append assumes the walk stops on the last node, which it does because the last node's next reference is nothing. It writes that field once, and the node it writes is the only reference to the new tail.

Insert after assumes the saved next reference is read before the write. The new node takes the saved node, and only then does the given node take the new node. If the writes were swapped, the saved value would still be correct but the node holding it would be unreachable, and the rest of the list would be gone.

Remove assumes the walk holds the node before the match. The match is unlinked by pointing its predecessor past it, which needs no save, because the predecessor's next field is being read to find the match and is overwritten only after the match is known.

Reverse assumes each step saves the next reference before overwriting it, and keeps two references, the previous node and the current one. Each step turns one link around and moves both references forward by one.

## Why the order of writes is the invariant

At every moment, each node that was in the list is reachable from either the head or a reference held in a local variable. A write may only drop a reference that has already been copied into a local variable or into another node's field.

That is the whole argument, and it explains the counters: saves counts the reads that make a write safe, and writes counts the fields changed. On the reverse of the five node list there are five of each, because every node turns its own link once.

## What the invariant does not say

It does not say a walk is short. Size on n nodes costs n steps, and append on the same list costs n steps as well, because the tail is only found by walking to it.

It does not say the list is unchanged for a reader who holds another reference. A node that is removed is still a node, and a caller who kept a reference to it can still walk from it. The lesson does not clear removed nodes, and the page says so.

It does not say a rewire is free of mistakes. The insert after call refuses a null node, and that refusal is the one input the row checks, because a null node has no next field to write.

![Diagram: The invariant](../diagrams/list-walk-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A walk reads next"] --> B["A rewire saves next first"] --> C["Order of writes"] --> D["No node lost"]
```

</details>

## Where it is checked

The test class compares every changing call with an array reference on two hundred random lists, checks that a reverse of a reverse is the original list, and checks that a caller's array is not touched. The demo does the same on six lists before it prints the official examples.
