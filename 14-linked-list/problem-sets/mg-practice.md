[Linked List](../README.md) | [Repository root](../../README.md)

# Practice for merging with a dummy node

## The picks

- 1019 Next Greater Node In Linked List, Medium, free. Walk the chain once, keep the positions that are still waiting in a stack, and answer them when a larger value arrives.
- 2326 Spiral Matrix IV, Medium, free. Walk the chain once, writing each value into the next cell of a clockwise spiral and padding the rest with minus one.

Both are new to this repository and to the handbook, and both were read from their official statements before anything was written.

## Why these two and not a merge

Every problem whose answer is a merge of two sorted chains is already used in one or both repositories: 21, 23, 88, 1669, 2181, 2570, 2 and 445. All of them were checked in both practice ledgers, and the free-and-unused list for the linked-list topic is short enough that no merge is left in it.

So the picks exercise the half of the row that is not a merge: a single cursor walking a chain while something else remembers what it has seen. That is the mechanism the merge leans on, and 1019 and 2326 both fail in the same way a merge fails when the pointer is advanced twice or not at all.

## What 1019 asks of the walker

The chain is read once. Each node's answer is the first later value that is strictly larger, and a value that never gets one answers zero. A stack of positions that are still waiting turns the walk into one pass: every new value answers every waiting position whose value is smaller, and then waits itself.

The chain is not rewritten and no node is reused, so this is the reading half of a walk without the writing half. That is the point of pairing it with the row: the merge's pointer discipline without the merge's risk.

## What 2326 asks of the walker

The chain is read once and the matrix is filled in a spiral. The boundaries of the unfilled rectangle shrink after each side is written, and the walk stops when the chain does, which leaves the rest of the matrix at minus one. The chain is again read and never rewritten.

The failure here is the one every walking problem has: moving the cursor when the boundary says there is nothing to write, or writing when the cursor has run out. Both show up as an out-of-range index or a value in the wrong cell, which is exactly how a merge shows a pointer advanced on the wrong chain.

## How to check yourself

For 1019, a chain in descending order must answer all zeros, and a single node must answer one zero. For 2326, a chain that fills the matrix exactly must leave no minus one, and a one-row matrix must fill left to right and pad at the end. Both are in the tests.

## What is not covered

Neither pick merges anything, so neither practices the survivor link. That link is covered by the row's own tests, which assert the full answer at every position for empty, single, tied and random chains.

![Diagram: The practice picks](../diagrams/mg-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1019 next greater node"]
 A --> B["Walk with a stack of indices"]
 B --> C["2326 spiral matrix"]
 C --> D["Walk the chain into a grid"]
```

</details>
