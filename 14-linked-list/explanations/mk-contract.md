[Linked List](../README.md) | [Repository root](../../README.md)

# The k-way merge contract

## What the function promises

Given k chains that are each sorted in non-decreasing order, it returns one chain holding every node of all of them, sorted, by rewriting `next` references on the nodes it was given. Both routes promise the same values; they differ in what they cost and in what order equal values come out.

## What the caller must supply

- Chains that end. A route that walks a chain until it runs out never finishes on a loop.
- Chains that are each sorted. Neither route checks, and a check would cost a pass that the answer cannot use.
- Chains that do not share nodes. A node in two chains would be placed twice.

![Diagram: The k-way merge contract](../diagrams/mk-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["K sorted chains"]
 A --> B["Nodes are relinked, not copied"]
 B --> C["Every input head is rewritten"]
 C --> D["Heap route orders equals by the heap"]
 D --> E["Divide route keeps the left one first"]
```

</details>

## What the caller loses

Every input head. The nodes belong to the answer afterwards. A caller that needs a chain again must copy it first, and a caller that needs all k chains again must copy all k.

## What differs between the routes

- Stability. The divide route keeps the previous row's rule that a tie goes to the left chain, so equal values keep the order of the halves. The heap route promises nothing about equal values across chains.
- Streaming. The heap route can accept chains one at a time, because it only ever needs one node per chain. The divide route needs the whole set before it can split it.
- Extra memory. The heap holds at most k nodes. The divide route holds no heap but keeps a stack of log k frames.

## What it does not promise

- No new nodes. A copying merge is a different function with a different cost.
- Nothing about the empty set. No chains means no answer, and both routes return nothing rather than an empty node.
- No order beyond sortedness, except where stability is stated for the divide route.

## How the contract is checked

The tests check the values at every position for the lesson chains, the counts of polls, pushes and writes, that a single chain comes back as itself, that empty chains inside the set are skipped, that no chains returns nothing, that equal values come out in the heap's own order, and that all three routes agree with the sorted value reference on two hundred random sets.
