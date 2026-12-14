[Linked List](../README.md) | [Repository root](../../README.md)

# The frontier invariant

## What stays true in the heap route

Before every turn of the loop, two things hold.

- The heap holds exactly one node per chain that still has nodes left, and that node is the chain's first untaken node.
- The tail pointer names the last node placed on the answer, and every value on the answer is at most every value still in the heap.

The second part is what makes the poll correct. The smallest untaken value in the whole set must be a chain's first untaken node, because each chain is sorted and everything behind a head is at least the head. Every such head is in the heap. So the heap's minimum is the set's minimum.

![Diagram: The frontier invariant](../diagrams/mk-heap.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Heap holds one head per chain"]
 A --> B["Poll the smallest"]
 B --> C["Attach it to the tail"]
 C --> D["Push its successor"]
 D --> E["Every value passes once"]
```

</details>

## Why it holds

It holds before the first turn because the heap is seeded with every chain's head and the answer is empty.

It holds after a turn because of what the turn does. The polled node is the smallest untaken value, so attaching it after the tail keeps the answer sorted. Its successor, if there is one, is that chain's new first untaken node and is pushed, so the heap again holds exactly one node per chain with nodes left. And the new tail's value is at most everything left, because it was the minimum.

## The exit

The heap empties when every chain is used up, and at that moment the answer holds every node exactly once. A chain that runs out stops contributing: its last node is polled and no successor is pushed, so the heap shrinks by one and the other chains carry on.

## What the invariant does not cover

It says nothing about equal values. When several chains hold the same value, the heap may return any of them first, so the answer is sorted but not stable across chains. It also says nothing about a chain that is not sorted: the argument that the minimum is a head depends on each chain being sorted, and without that the poll can return a value that belongs later.

## How it is checked

The suite merges two hundred random sets of up to five chains through all three routes and compares each answer with a reference that reads every value into one array and sorts it. The standalone natives check two hundred more sets, and every check compares the whole answer, not a prefix.
